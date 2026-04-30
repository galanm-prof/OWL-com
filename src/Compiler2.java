import org.antlr.v4.runtime.tree.ParseTree;
import java.util.stream.Collectors;

public class Compiler2 extends AnasintBaseVisitor<String> {

    private int varCounter = 0;

    /**
     * Generates a new, unique variable name (e.g., x0, x1, ...).
     */
    private String newVar() {
        return "x" + (varCounter++);
    }

    /**
     * The main entry point for the visitor. It translates the entire ontology.
     */
    @Override
    public String visitOntology(Anasint.OntologyContext ctx) {
        StringBuilder theory = new StringBuilder("Theory\n");
        for (Anasint.DeclarationContext declCtx : ctx.declaration()) {
            theory.append("     ").append(visit(declCtx)).append("\n");
        }
        return theory.toString();
    }

    /**
     * Translates a class assertion: ClassAssertion(C I) -> F(C, I)
     */
    @Override
    public String visitClass_assertion(Anasint.Class_assertionContext ctx) {
        String individualName = ctx.individual().getText();
        // The translation F(C, I) is handled by passing the individual's name as the variable.
        return translateClass(ctx.class_(), individualName);
    }

    /**
     * Translates a property assertion: ObjectPropertyAssertion(P I1 I2) -> P(I1, I2)
     */
    @Override
    public String visitProperty_assertion(Anasint.Property_assertionContext ctx) {
        String prop = ctx.property().getText();
        String ind1 = ctx.individual(0).getText();
        String ind2 = ctx.individual(1).getText();
        return String.format("%s(%s, %s)", prop, ind1, ind2);
    }

    /**
     * Translates a subclass axiom: SubClassOf(C1 C2) -> forall x (F(C1, x) implies F(C2, x))
     */
    @Override
    public String visitSubclass(Anasint.SubclassContext ctx) {
        String var = newVar();
        String c1Formula = translateClass(ctx.class_(0), var);
        String c2Formula = translateClass(ctx.class_(1), var);
        return String.format("forall %s (%s implies %s)", var, c1Formula, c2Formula);
    }

    /**
     * Translates a class definition: EquivalentClasses(C1 C2) -> forall x (F(C1, x) equiv F(C2, x))
     */
    @Override
    public String visitDefinition(Anasint.DefinitionContext ctx) {
        String var = newVar();
        // Note: The grammar specifies the first class in a definition must be primitive.
        String c1Formula = translateClass(ctx.primitive_class(), var);
        String c2Formula = translateClass(ctx.class_(), var);
        return String.format("forall %s (%s equiv %s)", var, c1Formula, c2Formula);
    }

    /**
     * Helper function to translate any class expression C into its formula F(C, var).
     * This is the core of the recursive translation.
     * @param ctx The parse tree context for the class.
     * @param var The variable (or individual) to apply the class predicate to.
     * @return The translated first-order logic string.
     */
    private String translateClass(ParseTree ctx, String var) {
        if (ctx instanceof Anasint.Primitive_classContext) {
            return String.format("%s(%s)", ctx.getText(), var);
        }
        if (ctx instanceof Anasint.Existential_restrictionContext) {
            Anasint.Existential_restrictionContext exCtx = (Anasint.Existential_restrictionContext) ctx;
            String y = newVar();
            String prop = exCtx.property().getText();
            String formula = translateClass(exCtx.class_(), y);
            return String.format("exists %s (%s(%s, %s) and %s)", y, prop, var, y, formula);
        }
        if (ctx instanceof Anasint.Universal_restrictionContext) {
            Anasint.Universal_restrictionContext allCtx = (Anasint.Universal_restrictionContext) ctx;
            String y = newVar();
            String prop = allCtx.property().getText();
            String formula = translateClass(allCtx.class_(), y);
            return String.format("forall %s (%s(%s, %s) implies %s)", y, prop, var, y, formula);
        }
        if (ctx instanceof Anasint.IntersectionContext) {
            Anasint.IntersectionContext interCtx = (Anasint.IntersectionContext) ctx;
            return interCtx.class_().stream()
                    .map(c -> translateClass(c, var))
                    .collect(Collectors.joining(" and ", "(", ")"));
        }
        if (ctx instanceof Anasint.UnionContext) {
            Anasint.UnionContext unionCtx = (Anasint.UnionContext) ctx;
            return unionCtx.class_().stream()
                    .map(c -> translateClass(c, var))
                    .collect(Collectors.joining(" or ", "(", ")"));
        }
        if (ctx instanceof Anasint.ComplementContext) {
            Anasint.ComplementContext compCtx = (Anasint.ComplementContext) ctx;
            return String.format("not %s", translateClass(compCtx.class_(), var));
        }
        // This case handles when a 'class' rule directly wraps a primitive class
        if (ctx instanceof Anasint.ClassContext) {
            return translateClass(((Anasint.ClassContext)ctx).getChild(0), var);
        }
        throw new IllegalArgumentException("Unknown class context type: " + ctx.getClass().getName());
    }
}
