// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Compiler/Gemini-2.5-pro/OWL/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint}.
 */
public interface AnasintListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint#ontology}.
	 * @param ctx the parse tree
	 */
	void enterOntology(Anasint.OntologyContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#ontology}.
	 * @param ctx the parse tree
	 */
	void exitOntology(Anasint.OntologyContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(Anasint.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(Anasint.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#class_assertion}.
	 * @param ctx the parse tree
	 */
	void enterClass_assertion(Anasint.Class_assertionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#class_assertion}.
	 * @param ctx the parse tree
	 */
	void exitClass_assertion(Anasint.Class_assertionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#property_assertion}.
	 * @param ctx the parse tree
	 */
	void enterProperty_assertion(Anasint.Property_assertionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#property_assertion}.
	 * @param ctx the parse tree
	 */
	void exitProperty_assertion(Anasint.Property_assertionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#subclass}.
	 * @param ctx the parse tree
	 */
	void enterSubclass(Anasint.SubclassContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#subclass}.
	 * @param ctx the parse tree
	 */
	void exitSubclass(Anasint.SubclassContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#definition}.
	 * @param ctx the parse tree
	 */
	void enterDefinition(Anasint.DefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#definition}.
	 * @param ctx the parse tree
	 */
	void exitDefinition(Anasint.DefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#individual}.
	 * @param ctx the parse tree
	 */
	void enterIndividual(Anasint.IndividualContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#individual}.
	 * @param ctx the parse tree
	 */
	void exitIndividual(Anasint.IndividualContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#property}.
	 * @param ctx the parse tree
	 */
	void enterProperty(Anasint.PropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#property}.
	 * @param ctx the parse tree
	 */
	void exitProperty(Anasint.PropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#class}.
	 * @param ctx the parse tree
	 */
	void enterClass(Anasint.ClassContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#class}.
	 * @param ctx the parse tree
	 */
	void exitClass(Anasint.ClassContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#primitive_class}.
	 * @param ctx the parse tree
	 */
	void enterPrimitive_class(Anasint.Primitive_classContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#primitive_class}.
	 * @param ctx the parse tree
	 */
	void exitPrimitive_class(Anasint.Primitive_classContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#existential_restriction}.
	 * @param ctx the parse tree
	 */
	void enterExistential_restriction(Anasint.Existential_restrictionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#existential_restriction}.
	 * @param ctx the parse tree
	 */
	void exitExistential_restriction(Anasint.Existential_restrictionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#universal_restriction}.
	 * @param ctx the parse tree
	 */
	void enterUniversal_restriction(Anasint.Universal_restrictionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#universal_restriction}.
	 * @param ctx the parse tree
	 */
	void exitUniversal_restriction(Anasint.Universal_restrictionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#union}.
	 * @param ctx the parse tree
	 */
	void enterUnion(Anasint.UnionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#union}.
	 * @param ctx the parse tree
	 */
	void exitUnion(Anasint.UnionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#intersection}.
	 * @param ctx the parse tree
	 */
	void enterIntersection(Anasint.IntersectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#intersection}.
	 * @param ctx the parse tree
	 */
	void exitIntersection(Anasint.IntersectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#complement}.
	 * @param ctx the parse tree
	 */
	void enterComplement(Anasint.ComplementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#complement}.
	 * @param ctx the parse tree
	 */
	void exitComplement(Anasint.ComplementContext ctx);
}