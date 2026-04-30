import org.antlr.v4.runtime.tree.TerminalNode;
import java.util.stream.Collectors;

/**
 * A visitor that translates an OWL ontology parse tree into a first-order logic theory.
 * It extends the ANTLR-generated BaseVisitor and returns a String for each visited node.
 * Assumes ANTLR has generated parser classes (e.g., Anasint. from the grammar.
 */
public class Compiler extends AnasintBaseVisitor<String> {

    private int varCounter = 0;

    /**
     * Generates a new, unique variable name for quantifiers (e.g., x0, x1, ...).
     * @return A new variable as a String.
     */
    private String newVar() {
        return "x" + (varCounter++);
    }

    /**
     * Entry point for the translation. Visits the root of the parse tree.
     */
    @Override
    public String visitOntology(Anasint.OntologyContext ctx) {
        StringBuilder theory = new StringBuilder("Theory\n");
        for (Anasint.DeclarationContext decl : ctx.declaration()) {
            // Each declaration is visited and appended to the theory.
            theory.append("     ").append(visit(decl)).append("\n");
        }
        return theory.toString();
    }

    // --- Declaration Visitors ---

    @Override
    public String visitClass_assertion(Anasint.Class_assertionContext ctx) {
        String individualName = visit(ctx.individual());
        // Translate the class expression with the specific individual as the argument.
        // e.g., ClassAssertion(ObjectIntersectionOf(A B) I) -> (A(I) and B(I))
        return translateClass(ctx.class_(), individualName);
    }

    @Override
    public String visitProperty_assertion(Anasint.Property_assertionContext ctx) {
        String prop = visit(ctx.property());
        String ind1 = visit(ctx.individual(0));
        String ind2 = visit(ctx.individual(1));
        return String.format("%s(%s, %s)", prop, ind1, ind2);
    }

    @Override
    public String visitSubclass(Anasint.SubclassContext ctx) {
        String var = newVar();
        String subClassStr = translateClass(ctx.class_(0), var);
        String superClassStr = translateClass(ctx.class_(1), var);
        return String.format("forall %s (%s implies %s)", var, subClassStr, superClassStr);
    }

    @Override
    public String visitDefinition(Anasint.DefinitionContext ctx) {
        String var = newVar();
        // A definition's left side is always a primitive class.
        String definedClassStr = translateClass(ctx.primitive_class(), var);
        String definitionStr = translateClass(ctx.class_(), var);
        return String.format("forall %s (%s equiv %s)", var, definedClassStr, definitionStr);
    }

    // --- Helper for Class Expression Translation ---

    /**
     * Central hub for translating a class expression. It creates a specialized
     * inner visitor (ClassTranslator) that holds the context (the variable or individual)
     * for the translation.
     */
    private String translateClass(Anasint.ClassContext ctx, String var) {
        ClassTranslator translator = new ClassTranslator(var, this);
        return translator.visit(ctx);
    }

    // Overloaded helper for primitive classes.
    private String translateClass(Anasint.Primitive_classContext ctx, String var) {
        return String.format("%s(%s)", ctx.IDENT().getText(), var);
    }

    // --- Terminal Visitors ---

    @Override
    public String visitIndividual(Anasint.IndividualContext ctx) {
        return ctx.IDENT().getText();
    }

    @Override
    public String visitProperty(Anasint.PropertyContext ctx) {
        return ctx.IDENT().getText();
    }

    /**
     * An inner visitor class designed specifically to translate class expressions.
     * It holds the state (the current variable) needed for the translation of a
     * class expression subtree. This isolates the context and makes the translation
     * of nested expressions clean and robust.
     */
    private static class ClassTranslator extends AnasintBaseVisitor<String> {
        private final String currentVar;
        private final Compiler parentVisitor; // Used to access the main variable counter.

        ClassTranslator(String var, Compiler parent) {
            this.currentVar = var;
            this.parentVisitor = parent;
        }

        @Override
        public String visitPrimitive_class(Anasint.Primitive_classContext ctx) {
            return String.format("%s(%s)", ctx.IDENT().getText(), currentVar);
        }

        @Override
        public String visitExistential_restriction(Anasint.Existential_restrictionContext ctx) {
            String newVar = parentVisitor.newVar();
            String prop = ctx.property().getText();
            // Recursively translate the nested class expression with the new variable.
            String classExpr = new ClassTranslator(newVar, parentVisitor).visit(ctx.class_());
            return String.format("exists %s (%s(%s, %s) and %s)", newVar, prop, currentVar, newVar, classExpr);
        }

        @Override
        public String visitUniversal_restriction(Anasint.Universal_restrictionContext ctx) {
            String newVar = parentVisitor.newVar();
            String prop = ctx.property().getText();
            // Recursively translate the nested class expression with the new variable.
            String classExpr = new ClassTranslator(newVar, parentVisitor).visit(ctx.class_());
            return String.format("forall %s (%s(%s, %s) implies %s)", newVar, prop, currentVar, newVar, classExpr);
        }

        @Override
        public String visitUnion(Anasint.UnionContext ctx) {
            return ctx.class_().stream()
                    .map(c -> new ClassTranslator(currentVar, parentVisitor).visit(c))
                    .collect(Collectors.joining(" or ", "(", ")"));
        }

        @Override
        public String visitIntersection(Anasint.IntersectionContext ctx) {
            return ctx.class_().stream()
                    .map(c -> new ClassTranslator(currentVar, parentVisitor).visit(c))
                    .collect(Collectors.joining(" and ", "(", ")"));
        }

        @Override
        public String visitComplement(Anasint.ComplementContext ctx) {
            String classExpr = new ClassTranslator(currentVar, parentVisitor).visit(ctx.class_());
            return String.format("not (%s)", classExpr);
        }
    }
}