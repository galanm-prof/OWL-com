// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Compiler/Gemini-2.5-pro/OWL/src/Anasint3.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class Anasint3 extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		ONTOLOGY=1, CLASS_ASSERTION=2, OBJECT_PROPERTY_ASSERTION=3, SUB_CLASS_OF=4, 
		EQUIVALENT_CLASSES=5, OBJECT_SOME_VALUES_FROM=6, OBJECT_ALL_VALUES_FROM=7, 
		OBJECT_UNION_OF=8, OBJECT_INTERSECTION_OF=9, OBJECT_COMPLEMENT_OF=10, 
		IDENT=11, OPENPARENTHESES=12, CLOSEDPARENTHESES=13, BT=14, FL=15, COM=16;
	public static final int
		RULE_ontology = 0, RULE_declaration = 1, RULE_class_assertion = 2, RULE_property_assertion = 3, 
		RULE_subclass = 4, RULE_definition = 5, RULE_individual = 6, RULE_property = 7, 
		RULE_class = 8, RULE_primitive_class = 9, RULE_existential_restriction = 10, 
		RULE_universal_restriction = 11, RULE_union = 12, RULE_class_plus_union = 13, 
		RULE_intersection = 14, RULE_class_plus_intersection = 15, RULE_complement = 16;
	private static String[] makeRuleNames() {
		return new String[] {
			"ontology", "declaration", "class_assertion", "property_assertion", "subclass", 
			"definition", "individual", "property", "class", "primitive_class", "existential_restriction", 
			"universal_restriction", "union", "class_plus_union", "intersection", 
			"class_plus_intersection", "complement"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'Ontology'", "'ClassAssertion'", "'ObjectPropertyAssertion'", 
			"'SubClassOf'", "'EquivalentClasses'", "'ObjectSomeValuesFrom'", "'ObjectAllValuesFrom'", 
			"'ObjectUnionOf'", "'ObjectIntersectionOf'", "'ObjectComplementOf'", 
			null, "'('", "')'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "ONTOLOGY", "CLASS_ASSERTION", "OBJECT_PROPERTY_ASSERTION", "SUB_CLASS_OF", 
			"EQUIVALENT_CLASSES", "OBJECT_SOME_VALUES_FROM", "OBJECT_ALL_VALUES_FROM", 
			"OBJECT_UNION_OF", "OBJECT_INTERSECTION_OF", "OBJECT_COMPLEMENT_OF", 
			"IDENT", "OPENPARENTHESES", "CLOSEDPARENTHESES", "BT", "FL", "COM"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Anasint3.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public Anasint3(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OntologyContext extends ParserRuleContext {
		public TerminalNode ONTOLOGY() { return getToken(Anasint3.ONTOLOGY, 0); }
		public TerminalNode EOF() { return getToken(Anasint3.EOF, 0); }
		public List<DeclarationContext> declaration() {
			return getRuleContexts(DeclarationContext.class);
		}
		public DeclarationContext declaration(int i) {
			return getRuleContext(DeclarationContext.class,i);
		}
		public OntologyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ontology; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterOntology(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitOntology(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitOntology(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OntologyContext ontology() throws RecognitionException {
		OntologyContext _localctx = new OntologyContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_ontology);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(34);
			match(ONTOLOGY);
			setState(38);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 60L) != 0)) {
				{
				{
				setState(35);
				declaration();
				}
				}
				setState(40);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(41);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationContext extends ParserRuleContext {
		public Class_assertionContext class_assertion() {
			return getRuleContext(Class_assertionContext.class,0);
		}
		public Property_assertionContext property_assertion() {
			return getRuleContext(Property_assertionContext.class,0);
		}
		public SubclassContext subclass() {
			return getRuleContext(SubclassContext.class,0);
		}
		public DefinitionContext definition() {
			return getRuleContext(DefinitionContext.class,0);
		}
		public DeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationContext declaration() throws RecognitionException {
		DeclarationContext _localctx = new DeclarationContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_declaration);
		try {
			setState(47);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CLASS_ASSERTION:
				enterOuterAlt(_localctx, 1);
				{
				setState(43);
				class_assertion();
				}
				break;
			case OBJECT_PROPERTY_ASSERTION:
				enterOuterAlt(_localctx, 2);
				{
				setState(44);
				property_assertion();
				}
				break;
			case SUB_CLASS_OF:
				enterOuterAlt(_localctx, 3);
				{
				setState(45);
				subclass();
				}
				break;
			case EQUIVALENT_CLASSES:
				enterOuterAlt(_localctx, 4);
				{
				setState(46);
				definition();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Class_assertionContext extends ParserRuleContext {
		public TerminalNode CLASS_ASSERTION() { return getToken(Anasint3.CLASS_ASSERTION, 0); }
		public TerminalNode OPENPARENTHESES() { return getToken(Anasint3.OPENPARENTHESES, 0); }
		public ClassContext class_() {
			return getRuleContext(ClassContext.class,0);
		}
		public IndividualContext individual() {
			return getRuleContext(IndividualContext.class,0);
		}
		public TerminalNode CLOSEDPARENTHESES() { return getToken(Anasint3.CLOSEDPARENTHESES, 0); }
		public Class_assertionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_class_assertion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterClass_assertion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitClass_assertion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitClass_assertion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Class_assertionContext class_assertion() throws RecognitionException {
		Class_assertionContext _localctx = new Class_assertionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_class_assertion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(49);
			match(CLASS_ASSERTION);
			setState(50);
			match(OPENPARENTHESES);
			setState(51);
			class_();
			setState(52);
			individual();
			setState(53);
			match(CLOSEDPARENTHESES);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Property_assertionContext extends ParserRuleContext {
		public TerminalNode OBJECT_PROPERTY_ASSERTION() { return getToken(Anasint3.OBJECT_PROPERTY_ASSERTION, 0); }
		public TerminalNode OPENPARENTHESES() { return getToken(Anasint3.OPENPARENTHESES, 0); }
		public PropertyContext property() {
			return getRuleContext(PropertyContext.class,0);
		}
		public List<IndividualContext> individual() {
			return getRuleContexts(IndividualContext.class);
		}
		public IndividualContext individual(int i) {
			return getRuleContext(IndividualContext.class,i);
		}
		public TerminalNode CLOSEDPARENTHESES() { return getToken(Anasint3.CLOSEDPARENTHESES, 0); }
		public Property_assertionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_property_assertion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterProperty_assertion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitProperty_assertion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitProperty_assertion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Property_assertionContext property_assertion() throws RecognitionException {
		Property_assertionContext _localctx = new Property_assertionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_property_assertion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(55);
			match(OBJECT_PROPERTY_ASSERTION);
			setState(56);
			match(OPENPARENTHESES);
			setState(57);
			property();
			setState(58);
			individual();
			setState(59);
			individual();
			setState(60);
			match(CLOSEDPARENTHESES);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubclassContext extends ParserRuleContext {
		public TerminalNode SUB_CLASS_OF() { return getToken(Anasint3.SUB_CLASS_OF, 0); }
		public TerminalNode OPENPARENTHESES() { return getToken(Anasint3.OPENPARENTHESES, 0); }
		public List<ClassContext> class_() {
			return getRuleContexts(ClassContext.class);
		}
		public ClassContext class_(int i) {
			return getRuleContext(ClassContext.class,i);
		}
		public TerminalNode CLOSEDPARENTHESES() { return getToken(Anasint3.CLOSEDPARENTHESES, 0); }
		public SubclassContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subclass; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterSubclass(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitSubclass(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitSubclass(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubclassContext subclass() throws RecognitionException {
		SubclassContext _localctx = new SubclassContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_subclass);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(62);
			match(SUB_CLASS_OF);
			setState(63);
			match(OPENPARENTHESES);
			setState(64);
			class_();
			setState(65);
			class_();
			setState(66);
			match(CLOSEDPARENTHESES);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DefinitionContext extends ParserRuleContext {
		public TerminalNode EQUIVALENT_CLASSES() { return getToken(Anasint3.EQUIVALENT_CLASSES, 0); }
		public TerminalNode OPENPARENTHESES() { return getToken(Anasint3.OPENPARENTHESES, 0); }
		public Primitive_classContext primitive_class() {
			return getRuleContext(Primitive_classContext.class,0);
		}
		public ClassContext class_() {
			return getRuleContext(ClassContext.class,0);
		}
		public TerminalNode CLOSEDPARENTHESES() { return getToken(Anasint3.CLOSEDPARENTHESES, 0); }
		public DefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_definition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DefinitionContext definition() throws RecognitionException {
		DefinitionContext _localctx = new DefinitionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_definition);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(68);
			match(EQUIVALENT_CLASSES);
			setState(69);
			match(OPENPARENTHESES);
			setState(70);
			primitive_class();
			setState(71);
			class_();
			setState(72);
			match(CLOSEDPARENTHESES);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IndividualContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(Anasint3.IDENT, 0); }
		public IndividualContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_individual; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterIndividual(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitIndividual(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitIndividual(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IndividualContext individual() throws RecognitionException {
		IndividualContext _localctx = new IndividualContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_individual);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(74);
			match(IDENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(Anasint3.IDENT, 0); }
		public PropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_property; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyContext property() throws RecognitionException {
		PropertyContext _localctx = new PropertyContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_property);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(76);
			match(IDENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassContext extends ParserRuleContext {
		public Primitive_classContext primitive_class() {
			return getRuleContext(Primitive_classContext.class,0);
		}
		public Existential_restrictionContext existential_restriction() {
			return getRuleContext(Existential_restrictionContext.class,0);
		}
		public Universal_restrictionContext universal_restriction() {
			return getRuleContext(Universal_restrictionContext.class,0);
		}
		public UnionContext union() {
			return getRuleContext(UnionContext.class,0);
		}
		public IntersectionContext intersection() {
			return getRuleContext(IntersectionContext.class,0);
		}
		public ComplementContext complement() {
			return getRuleContext(ComplementContext.class,0);
		}
		public ClassContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_class; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterClass(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitClass(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitClass(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassContext class_() throws RecognitionException {
		ClassContext _localctx = new ClassContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_class);
		try {
			setState(84);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENT:
				enterOuterAlt(_localctx, 1);
				{
				setState(78);
				primitive_class();
				}
				break;
			case OBJECT_SOME_VALUES_FROM:
				enterOuterAlt(_localctx, 2);
				{
				setState(79);
				existential_restriction();
				}
				break;
			case OBJECT_ALL_VALUES_FROM:
				enterOuterAlt(_localctx, 3);
				{
				setState(80);
				universal_restriction();
				}
				break;
			case OBJECT_UNION_OF:
				enterOuterAlt(_localctx, 4);
				{
				setState(81);
				union();
				}
				break;
			case OBJECT_INTERSECTION_OF:
				enterOuterAlt(_localctx, 5);
				{
				setState(82);
				intersection();
				}
				break;
			case OBJECT_COMPLEMENT_OF:
				enterOuterAlt(_localctx, 6);
				{
				setState(83);
				complement();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Primitive_classContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(Anasint3.IDENT, 0); }
		public Primitive_classContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primitive_class; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterPrimitive_class(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitPrimitive_class(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitPrimitive_class(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Primitive_classContext primitive_class() throws RecognitionException {
		Primitive_classContext _localctx = new Primitive_classContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_primitive_class);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(86);
			match(IDENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Existential_restrictionContext extends ParserRuleContext {
		public TerminalNode OBJECT_SOME_VALUES_FROM() { return getToken(Anasint3.OBJECT_SOME_VALUES_FROM, 0); }
		public TerminalNode OPENPARENTHESES() { return getToken(Anasint3.OPENPARENTHESES, 0); }
		public PropertyContext property() {
			return getRuleContext(PropertyContext.class,0);
		}
		public ClassContext class_() {
			return getRuleContext(ClassContext.class,0);
		}
		public TerminalNode CLOSEDPARENTHESES() { return getToken(Anasint3.CLOSEDPARENTHESES, 0); }
		public Existential_restrictionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_existential_restriction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterExistential_restriction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitExistential_restriction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitExistential_restriction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Existential_restrictionContext existential_restriction() throws RecognitionException {
		Existential_restrictionContext _localctx = new Existential_restrictionContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_existential_restriction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(88);
			match(OBJECT_SOME_VALUES_FROM);
			setState(89);
			match(OPENPARENTHESES);
			setState(90);
			property();
			setState(91);
			class_();
			setState(92);
			match(CLOSEDPARENTHESES);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Universal_restrictionContext extends ParserRuleContext {
		public TerminalNode OBJECT_ALL_VALUES_FROM() { return getToken(Anasint3.OBJECT_ALL_VALUES_FROM, 0); }
		public TerminalNode OPENPARENTHESES() { return getToken(Anasint3.OPENPARENTHESES, 0); }
		public PropertyContext property() {
			return getRuleContext(PropertyContext.class,0);
		}
		public ClassContext class_() {
			return getRuleContext(ClassContext.class,0);
		}
		public TerminalNode CLOSEDPARENTHESES() { return getToken(Anasint3.CLOSEDPARENTHESES, 0); }
		public Universal_restrictionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_universal_restriction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterUniversal_restriction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitUniversal_restriction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitUniversal_restriction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Universal_restrictionContext universal_restriction() throws RecognitionException {
		Universal_restrictionContext _localctx = new Universal_restrictionContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_universal_restriction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(94);
			match(OBJECT_ALL_VALUES_FROM);
			setState(95);
			match(OPENPARENTHESES);
			setState(96);
			property();
			setState(97);
			class_();
			setState(98);
			match(CLOSEDPARENTHESES);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UnionContext extends ParserRuleContext {
		public TerminalNode OBJECT_UNION_OF() { return getToken(Anasint3.OBJECT_UNION_OF, 0); }
		public TerminalNode OPENPARENTHESES() { return getToken(Anasint3.OPENPARENTHESES, 0); }
		public ClassContext class_() {
			return getRuleContext(ClassContext.class,0);
		}
		public Class_plus_unionContext class_plus_union() {
			return getRuleContext(Class_plus_unionContext.class,0);
		}
		public TerminalNode CLOSEDPARENTHESES() { return getToken(Anasint3.CLOSEDPARENTHESES, 0); }
		public UnionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_union; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterUnion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitUnion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitUnion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UnionContext union() throws RecognitionException {
		UnionContext _localctx = new UnionContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_union);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(100);
			match(OBJECT_UNION_OF);
			setState(101);
			match(OPENPARENTHESES);
			setState(102);
			class_();
			setState(103);
			class_plus_union();
			setState(104);
			match(CLOSEDPARENTHESES);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Class_plus_unionContext extends ParserRuleContext {
		public ClassContext class_() {
			return getRuleContext(ClassContext.class,0);
		}
		public Class_plus_unionContext class_plus_union() {
			return getRuleContext(Class_plus_unionContext.class,0);
		}
		public Class_plus_unionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_class_plus_union; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterClass_plus_union(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitClass_plus_union(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitClass_plus_union(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Class_plus_unionContext class_plus_union() throws RecognitionException {
		Class_plus_unionContext _localctx = new Class_plus_unionContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_class_plus_union);
		try {
			setState(110);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(106);
				class_();
				setState(107);
				class_plus_union();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(109);
				class_();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IntersectionContext extends ParserRuleContext {
		public TerminalNode OBJECT_INTERSECTION_OF() { return getToken(Anasint3.OBJECT_INTERSECTION_OF, 0); }
		public TerminalNode OPENPARENTHESES() { return getToken(Anasint3.OPENPARENTHESES, 0); }
		public ClassContext class_() {
			return getRuleContext(ClassContext.class,0);
		}
		public Class_plus_intersectionContext class_plus_intersection() {
			return getRuleContext(Class_plus_intersectionContext.class,0);
		}
		public TerminalNode CLOSEDPARENTHESES() { return getToken(Anasint3.CLOSEDPARENTHESES, 0); }
		public IntersectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_intersection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterIntersection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitIntersection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitIntersection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IntersectionContext intersection() throws RecognitionException {
		IntersectionContext _localctx = new IntersectionContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_intersection);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(112);
			match(OBJECT_INTERSECTION_OF);
			setState(113);
			match(OPENPARENTHESES);
			setState(114);
			class_();
			setState(115);
			class_plus_intersection();
			setState(116);
			match(CLOSEDPARENTHESES);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Class_plus_intersectionContext extends ParserRuleContext {
		public ClassContext class_() {
			return getRuleContext(ClassContext.class,0);
		}
		public Class_plus_intersectionContext class_plus_intersection() {
			return getRuleContext(Class_plus_intersectionContext.class,0);
		}
		public Class_plus_intersectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_class_plus_intersection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterClass_plus_intersection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitClass_plus_intersection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitClass_plus_intersection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Class_plus_intersectionContext class_plus_intersection() throws RecognitionException {
		Class_plus_intersectionContext _localctx = new Class_plus_intersectionContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_class_plus_intersection);
		try {
			setState(122);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(118);
				class_();
				setState(119);
				class_plus_intersection();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(121);
				class_();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComplementContext extends ParserRuleContext {
		public TerminalNode OBJECT_COMPLEMENT_OF() { return getToken(Anasint3.OBJECT_COMPLEMENT_OF, 0); }
		public TerminalNode OPENPARENTHESES() { return getToken(Anasint3.OPENPARENTHESES, 0); }
		public ClassContext class_() {
			return getRuleContext(ClassContext.class,0);
		}
		public TerminalNode CLOSEDPARENTHESES() { return getToken(Anasint3.CLOSEDPARENTHESES, 0); }
		public ComplementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_complement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).enterComplement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint3Listener ) ((Anasint3Listener)listener).exitComplement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint3Visitor ) return ((Anasint3Visitor<? extends T>)visitor).visitComplement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComplementContext complement() throws RecognitionException {
		ComplementContext _localctx = new ComplementContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_complement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(124);
			match(OBJECT_COMPLEMENT_OF);
			setState(125);
			match(OPENPARENTHESES);
			setState(126);
			class_();
			setState(127);
			match(CLOSEDPARENTHESES);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0010\u0082\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007"+
		"\u000f\u0002\u0010\u0007\u0010\u0001\u0000\u0001\u0000\u0005\u0000%\b"+
		"\u0000\n\u0000\f\u0000(\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0003\u00010\b\u0001\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0003\bU\b\b\u0001\t\u0001\t\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\r\u0001\r\u0001\r\u0001\r\u0003\ro\b\r\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0003\u000f{\b\u000f\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0000\u0000\u0011\u0000"+
		"\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c"+
		"\u001e \u0000\u0000{\u0000\"\u0001\u0000\u0000\u0000\u0002/\u0001\u0000"+
		"\u0000\u0000\u00041\u0001\u0000\u0000\u0000\u00067\u0001\u0000\u0000\u0000"+
		"\b>\u0001\u0000\u0000\u0000\nD\u0001\u0000\u0000\u0000\fJ\u0001\u0000"+
		"\u0000\u0000\u000eL\u0001\u0000\u0000\u0000\u0010T\u0001\u0000\u0000\u0000"+
		"\u0012V\u0001\u0000\u0000\u0000\u0014X\u0001\u0000\u0000\u0000\u0016^"+
		"\u0001\u0000\u0000\u0000\u0018d\u0001\u0000\u0000\u0000\u001an\u0001\u0000"+
		"\u0000\u0000\u001cp\u0001\u0000\u0000\u0000\u001ez\u0001\u0000\u0000\u0000"+
		" |\u0001\u0000\u0000\u0000\"&\u0005\u0001\u0000\u0000#%\u0003\u0002\u0001"+
		"\u0000$#\u0001\u0000\u0000\u0000%(\u0001\u0000\u0000\u0000&$\u0001\u0000"+
		"\u0000\u0000&\'\u0001\u0000\u0000\u0000\')\u0001\u0000\u0000\u0000(&\u0001"+
		"\u0000\u0000\u0000)*\u0005\u0000\u0000\u0001*\u0001\u0001\u0000\u0000"+
		"\u0000+0\u0003\u0004\u0002\u0000,0\u0003\u0006\u0003\u0000-0\u0003\b\u0004"+
		"\u0000.0\u0003\n\u0005\u0000/+\u0001\u0000\u0000\u0000/,\u0001\u0000\u0000"+
		"\u0000/-\u0001\u0000\u0000\u0000/.\u0001\u0000\u0000\u00000\u0003\u0001"+
		"\u0000\u0000\u000012\u0005\u0002\u0000\u000023\u0005\f\u0000\u000034\u0003"+
		"\u0010\b\u000045\u0003\f\u0006\u000056\u0005\r\u0000\u00006\u0005\u0001"+
		"\u0000\u0000\u000078\u0005\u0003\u0000\u000089\u0005\f\u0000\u00009:\u0003"+
		"\u000e\u0007\u0000:;\u0003\f\u0006\u0000;<\u0003\f\u0006\u0000<=\u0005"+
		"\r\u0000\u0000=\u0007\u0001\u0000\u0000\u0000>?\u0005\u0004\u0000\u0000"+
		"?@\u0005\f\u0000\u0000@A\u0003\u0010\b\u0000AB\u0003\u0010\b\u0000BC\u0005"+
		"\r\u0000\u0000C\t\u0001\u0000\u0000\u0000DE\u0005\u0005\u0000\u0000EF"+
		"\u0005\f\u0000\u0000FG\u0003\u0012\t\u0000GH\u0003\u0010\b\u0000HI\u0005"+
		"\r\u0000\u0000I\u000b\u0001\u0000\u0000\u0000JK\u0005\u000b\u0000\u0000"+
		"K\r\u0001\u0000\u0000\u0000LM\u0005\u000b\u0000\u0000M\u000f\u0001\u0000"+
		"\u0000\u0000NU\u0003\u0012\t\u0000OU\u0003\u0014\n\u0000PU\u0003\u0016"+
		"\u000b\u0000QU\u0003\u0018\f\u0000RU\u0003\u001c\u000e\u0000SU\u0003 "+
		"\u0010\u0000TN\u0001\u0000\u0000\u0000TO\u0001\u0000\u0000\u0000TP\u0001"+
		"\u0000\u0000\u0000TQ\u0001\u0000\u0000\u0000TR\u0001\u0000\u0000\u0000"+
		"TS\u0001\u0000\u0000\u0000U\u0011\u0001\u0000\u0000\u0000VW\u0005\u000b"+
		"\u0000\u0000W\u0013\u0001\u0000\u0000\u0000XY\u0005\u0006\u0000\u0000"+
		"YZ\u0005\f\u0000\u0000Z[\u0003\u000e\u0007\u0000[\\\u0003\u0010\b\u0000"+
		"\\]\u0005\r\u0000\u0000]\u0015\u0001\u0000\u0000\u0000^_\u0005\u0007\u0000"+
		"\u0000_`\u0005\f\u0000\u0000`a\u0003\u000e\u0007\u0000ab\u0003\u0010\b"+
		"\u0000bc\u0005\r\u0000\u0000c\u0017\u0001\u0000\u0000\u0000de\u0005\b"+
		"\u0000\u0000ef\u0005\f\u0000\u0000fg\u0003\u0010\b\u0000gh\u0003\u001a"+
		"\r\u0000hi\u0005\r\u0000\u0000i\u0019\u0001\u0000\u0000\u0000jk\u0003"+
		"\u0010\b\u0000kl\u0003\u001a\r\u0000lo\u0001\u0000\u0000\u0000mo\u0003"+
		"\u0010\b\u0000nj\u0001\u0000\u0000\u0000nm\u0001\u0000\u0000\u0000o\u001b"+
		"\u0001\u0000\u0000\u0000pq\u0005\t\u0000\u0000qr\u0005\f\u0000\u0000r"+
		"s\u0003\u0010\b\u0000st\u0003\u001e\u000f\u0000tu\u0005\r\u0000\u0000"+
		"u\u001d\u0001\u0000\u0000\u0000vw\u0003\u0010\b\u0000wx\u0003\u001e\u000f"+
		"\u0000x{\u0001\u0000\u0000\u0000y{\u0003\u0010\b\u0000zv\u0001\u0000\u0000"+
		"\u0000zy\u0001\u0000\u0000\u0000{\u001f\u0001\u0000\u0000\u0000|}\u0005"+
		"\n\u0000\u0000}~\u0005\f\u0000\u0000~\u007f\u0003\u0010\b\u0000\u007f"+
		"\u0080\u0005\r\u0000\u0000\u0080!\u0001\u0000\u0000\u0000\u0005&/Tnz";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}