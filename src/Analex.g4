lexer grammar Analex;

// Lexer Rules
ONTOLOGY: 'Ontology';
CLASS_ASSERTION: 'ClassAssertion';
OBJECT_PROPERTY_ASSERTION: 'ObjectPropertyAssertion';
SUB_CLASS_OF: 'SubClassOf';
EQUIVALENT_CLASSES: 'EquivalentClasses';
OBJECT_SOME_VALUES_FROM: 'ObjectSomeValuesFrom';
OBJECT_ALL_VALUES_FROM: 'ObjectAllValuesFrom';
OBJECT_UNION_OF: 'ObjectUnionOf';
OBJECT_INTERSECTION_OF: 'ObjectIntersectionOf';
OBJECT_COMPLEMENT_OF: 'ObjectComplementOf';

IDENT: [a-zA-Z_][a-zA-Z_0-9]*;
OPENPARENTHESES: '(';
CLOSEDPARENTHESES: ')';

BT:('\t'|' ') ->skip;
FL:'\r'?'\n' ->skip;
COM: '//' (.)*? FL ->skip;