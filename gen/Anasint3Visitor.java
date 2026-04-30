// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Compiler/Gemini-2.5-pro/OWL/src/Anasint3.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint3}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface Anasint3Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint3#ontology}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOntology(Anasint3.OntologyContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(Anasint3.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#class_assertion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClass_assertion(Anasint3.Class_assertionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#property_assertion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProperty_assertion(Anasint3.Property_assertionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#subclass}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubclass(Anasint3.SubclassContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#definition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinition(Anasint3.DefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#individual}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIndividual(Anasint3.IndividualContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#property}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProperty(Anasint3.PropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#class}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClass(Anasint3.ClassContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#primitive_class}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimitive_class(Anasint3.Primitive_classContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#existential_restriction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExistential_restriction(Anasint3.Existential_restrictionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#universal_restriction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUniversal_restriction(Anasint3.Universal_restrictionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#union}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnion(Anasint3.UnionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#class_plus_union}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClass_plus_union(Anasint3.Class_plus_unionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#intersection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntersection(Anasint3.IntersectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#class_plus_intersection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClass_plus_intersection(Anasint3.Class_plus_intersectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#complement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComplement(Anasint3.ComplementContext ctx);
}