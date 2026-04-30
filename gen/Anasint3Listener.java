// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Compiler/Gemini-2.5-pro/OWL/src/Anasint3.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint3}.
 */
public interface Anasint3Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint3#ontology}.
	 * @param ctx the parse tree
	 */
	void enterOntology(Anasint3.OntologyContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#ontology}.
	 * @param ctx the parse tree
	 */
	void exitOntology(Anasint3.OntologyContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(Anasint3.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(Anasint3.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#class_assertion}.
	 * @param ctx the parse tree
	 */
	void enterClass_assertion(Anasint3.Class_assertionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#class_assertion}.
	 * @param ctx the parse tree
	 */
	void exitClass_assertion(Anasint3.Class_assertionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#property_assertion}.
	 * @param ctx the parse tree
	 */
	void enterProperty_assertion(Anasint3.Property_assertionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#property_assertion}.
	 * @param ctx the parse tree
	 */
	void exitProperty_assertion(Anasint3.Property_assertionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#subclass}.
	 * @param ctx the parse tree
	 */
	void enterSubclass(Anasint3.SubclassContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#subclass}.
	 * @param ctx the parse tree
	 */
	void exitSubclass(Anasint3.SubclassContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#definition}.
	 * @param ctx the parse tree
	 */
	void enterDefinition(Anasint3.DefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#definition}.
	 * @param ctx the parse tree
	 */
	void exitDefinition(Anasint3.DefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#individual}.
	 * @param ctx the parse tree
	 */
	void enterIndividual(Anasint3.IndividualContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#individual}.
	 * @param ctx the parse tree
	 */
	void exitIndividual(Anasint3.IndividualContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#property}.
	 * @param ctx the parse tree
	 */
	void enterProperty(Anasint3.PropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#property}.
	 * @param ctx the parse tree
	 */
	void exitProperty(Anasint3.PropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#class}.
	 * @param ctx the parse tree
	 */
	void enterClass(Anasint3.ClassContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#class}.
	 * @param ctx the parse tree
	 */
	void exitClass(Anasint3.ClassContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#primitive_class}.
	 * @param ctx the parse tree
	 */
	void enterPrimitive_class(Anasint3.Primitive_classContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#primitive_class}.
	 * @param ctx the parse tree
	 */
	void exitPrimitive_class(Anasint3.Primitive_classContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#existential_restriction}.
	 * @param ctx the parse tree
	 */
	void enterExistential_restriction(Anasint3.Existential_restrictionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#existential_restriction}.
	 * @param ctx the parse tree
	 */
	void exitExistential_restriction(Anasint3.Existential_restrictionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#universal_restriction}.
	 * @param ctx the parse tree
	 */
	void enterUniversal_restriction(Anasint3.Universal_restrictionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#universal_restriction}.
	 * @param ctx the parse tree
	 */
	void exitUniversal_restriction(Anasint3.Universal_restrictionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#union}.
	 * @param ctx the parse tree
	 */
	void enterUnion(Anasint3.UnionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#union}.
	 * @param ctx the parse tree
	 */
	void exitUnion(Anasint3.UnionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#class_plus_union}.
	 * @param ctx the parse tree
	 */
	void enterClass_plus_union(Anasint3.Class_plus_unionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#class_plus_union}.
	 * @param ctx the parse tree
	 */
	void exitClass_plus_union(Anasint3.Class_plus_unionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#intersection}.
	 * @param ctx the parse tree
	 */
	void enterIntersection(Anasint3.IntersectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#intersection}.
	 * @param ctx the parse tree
	 */
	void exitIntersection(Anasint3.IntersectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#class_plus_intersection}.
	 * @param ctx the parse tree
	 */
	void enterClass_plus_intersection(Anasint3.Class_plus_intersectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#class_plus_intersection}.
	 * @param ctx the parse tree
	 */
	void exitClass_plus_intersection(Anasint3.Class_plus_intersectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#complement}.
	 * @param ctx the parse tree
	 */
	void enterComplement(Anasint3.ComplementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#complement}.
	 * @param ctx the parse tree
	 */
	void exitComplement(Anasint3.ComplementContext ctx);
}