# Clause-to-phase map

XML Base (Second Edition), W3C Recommendation, 28 January 2009. The pinned copy is `references/REC-xmlbase-20090128.html` (`https://www.w3.org/TR/2009/REC-xmlbase-20090128/`).

This edition supersedes the W3C Recommendation of 27 June 2001 and is not a new version of XML Base. It incorporates the errata at `https://www.w3.org/2001/06/xmlbase-errata`. The first edition and that errata list are citations in `ontology/citations.ttl`. They are not a second ontology.

The extractor's section ids are not the clause numbers. Anchors inside headings steal three ids: section 3 is extracted as `dt-must`, appendix B as `RFC2119`, and appendix C as `XSLT`. The manifest in `ontology/extracted-manifest.txt` keeps those extractor ids. Clause numbers below are the recommendation's own numbers.

| Construct | Relation | Where it is written |
|---|---|---|
| gUFO | Import | The spine, and every module that imports the spine |
| markup | Import | The spine. Publication, formal language, constraint, violation, amends, and alignsWith |
| XML 1.0 | T2 citation and `markup:alignsWith` | Appendix A cites the undated latest version at `https://www.w3.org/TR/xml/`. gUFO-XML models XML 1.0 Fifth Edition, 26 November 2008. The strings differ, so this ontology does not import `https://hiltonroscoe.com/ns/gufo/xml#` and does not subclass it. `ontology/alignment.ttl` aligns the document, the element, and the attribute |
| Namespaces in XML 1.0 | T2 citation | Appendix A cites the undated latest version at `https://www.w3.org/TR/xml-names/`. gUFO-XMLNS models the Third Edition of 8 December 2009, which is later than this recommendation. Not an import and not a subclass. `xml:base` is defined for a processor that is not namespace-aware, so nothing here aligns with a namespace-well-formed class |
| RFC 3986 | T5, same construct for the value | Appendix A cites RFC 3986, 2005. `https://hiltonroscoe.com/ns/gufo/uri#` models that same RFC, January 2005. The value is `https://hiltonroscoe.com/ns/gufo/uri#sampleUri`. `ontology/base-uri-abox.ttl` is the only module that imports that ontology, and it states the value on `xmlbase:hasBaseUriValue`. The spine does not import it. This ontology does not declare a URI class and does not subclass `uri:URI`. `xmlbase:BaseUri` stays a quality |
| LEIRI | Citation | Undated W3C Note in Appendix A. No LEIRI class |
| RFC 2119 | Citation | Requirement-keyword specification. The recommendation uses lowercase must, may, and should. The extractor records no MUST or SHALL row |

| Phase | Module | Leaves |
|---|---|---|
| P1 | `ontology/foundational.ttl` | None. The spine declares no domain class |
| P2 | `ontology/base-uri.ttl` | 1, 2, 3, 3.1, 4.1, 4.2, 4.3, 4.4, 5, A, B, C, D |

Section 4 is not a leaf. Its opening states no separate normative definition. The four children are the leaves.

| Clause | Status | Term |
|---|---|---|
| 1 Introduction | encoded | `xmlbase:XmlBaseLanguage`. Particular: abstract individual. Stereotype: `gufo:AbstractIndividualType`. The recommendation is the object. This class is the rule-set |
| 2 Terminology | encoded | `xmlbase:hasBaseUriValue` relates `xmlbase:BaseUri` to `https://hiltonroscoe.com/ns/gufo/uri#sampleUri`. Base URI and relative URI are that ontology's URI individuals. This ontology does not declare a URI class |
| 3 xml:base Attribute | encoded | `xmlbase:XmlBaseAttribute`. Particular: intrinsic mode. Stereotype: `gufo:Kind`. The attribute indicates `xmlbase:BaseUri` and is not that quality |
| 3.1 URI Reference Encoding and Escaping | recorded | Percent-encoding of a legacy extended IRI is a character procedure. OWL 2 DL does not state it. LEIRI stays a citation |
| 4.1 Relation to RFC 3986 | recorded | The four-level priority is the RFC 3986 retrieval algorithm. OWL 2 DL does not state that ordered retrieval, so the priority is not a class |
| 4.2 Granularity of base URI information | encoded | `xmlbase:BaseUri` inheres in one `xmlbase:XmlDocument`, one `xmlbase:XmlElement`, or one `xmlbase:ExternalEntity`. Particular of the quality: quality, then `gufo:Kind`. Particular of each bearer: object, then `gufo:Kind`, under `gufo:FunctionalComplex`. The ancestor walk that chooses which base URI is in scope is outside OWL 2 DL and stays on 4.1, 4.3, and 4.4 |
| 4.3 Matching URIs with base URIs | recorded | Which base URI applies depends on the syntactic position of a relative URI. That walk is outside OWL 2 DL. The relative URI is an individual of `https://hiltonroscoe.com/ns/gufo/uri#URI` |
| 4.4 Interpretation of same-document references | recorded | Same-document comparison is RFC 3986. An empty `xml:base` value does not reset the base URI. OWL 2 DL does not state that character comparison |
| 5 Conformance | encoded | `xmlbase:BaseUriCalculation`. Particular: abstract individual. Stereotype: `gufo:AbstractIndividualType`. The calculation steps are the recorded walk, not a cardinality |
| A References | recorded | The bibliographic entries are the citation individuals. The appendix adds no construct |
| B References (Non-Normative) | recorded | Non-normative. No construct is taken from it |
| C Impacts on Other Standards (Non-Normative) | recorded | Non-normative. Impacts on other standards are not classes of this recommendation |
| D Changes since the first edition (Non-Normative) | recorded | Non-normative. The tracked text is the Second Edition of 28 January 2009 |

`ontology/base-uri-abox.ttl` holds one recommendation, one language, one element, one base URI quality of that element, the attribute that indicates the quality, and the value `https://hiltonroscoe.com/ns/gufo/uri#sampleUri`. It is the only module that imports `https://hiltonroscoe.com/ns/gufo/uri#`.

`cq/base-uri-cq.ttl` is the phase 2 catalog. `cq/citations-cq.ttl` checks that the cited and modeled edition strings differ. A negative question is an inconsistency probe or an asserted `owl:disjointWith`.
