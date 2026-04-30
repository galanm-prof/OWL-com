parser grammar Anasint;
options{
   tokenVocab=Analex;
   }

// Parser Rules
ontology: ONTOLOGY (declaration)* EOF;
declaration: class_assertion
  | property_assertion
  | subclass
  | definition
  ;

class_assertion:
   CLASS_ASSERTION OPENPARENTHESES class individual CLOSEDPARENTHESES;
property_assertion:
   OBJECT_PROPERTY_ASSERTION OPENPARENTHESES property individual individual CLOSEDPARENTHESES;
subclass: SUB_CLASS_OF OPENPARENTHESES class class CLOSEDPARENTHESES;
definition: EQUIVALENT_CLASSES OPENPARENTHESES primitive_class class CLOSEDPARENTHESES;
individual: IDENT;
property: IDENT;
class: primitive_class
| existential_restriction
| universal_restriction
| union
| intersection
| complement
;
primitive_class: IDENT;
existential_restriction:
   OBJECT_SOME_VALUES_FROM OPENPARENTHESES  property class CLOSEDPARENTHESES;
universal_restriction:
   OBJECT_ALL_VALUES_FROM OPENPARENTHESES property class CLOSEDPARENTHESES;
union: OBJECT_UNION_OF OPENPARENTHESES class (class)+ CLOSEDPARENTHESES;
intersection:
   OBJECT_INTERSECTION_OF OPENPARENTHESES class (class)+ CLOSEDPARENTHESES;
complement: OBJECT_COMPLEMENT_OF OPENPARENTHESES class CLOSEDPARENTHESES;
