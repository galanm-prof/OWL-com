// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Compiler/Gemini-2.5-pro/OWL/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface AnasintVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint#ontology}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOntology(Anasint.OntologyContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(Anasint.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#class_assertion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClass_assertion(Anasint.Class_assertionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#property_assertion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProperty_assertion(Anasint.Property_assertionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#subclass}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubclass(Anasint.SubclassContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#definition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinition(Anasint.DefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#individual}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIndividual(Anasint.IndividualContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#property}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProperty(Anasint.PropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#class}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClass(Anasint.ClassContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#primitive_class}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimitive_class(Anasint.Primitive_classContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#existential_restriction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExistential_restriction(Anasint.Existential_restrictionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#universal_restriction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUniversal_restriction(Anasint.Universal_restrictionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#union}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnion(Anasint.UnionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#intersection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntersection(Anasint.IntersectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#complement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComplement(Anasint.ComplementContext ctx);
}