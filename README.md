# gUFO-XML Base

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/xmlbase#`. Turtle prefix `xmlbase`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary. Glossary generation, content-model automata, and infoset lowering are not part of the harness. Add them here only when this specification needs them.


The pinned edition is XML Base (Second Edition), W3C Recommendation, 28 January 2009, in `references/REC-xmlbase-20090128.html`. It supersedes the Recommendation of 27 June 2001 and incorporates the errata. The first edition is a citation, not a second ontology. The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file under `references/` and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`. `gufo-harness-html` is a test dependency. A PDF edition adds `com.hiltonroscoe.gufo:gufo-harness-pdf` and is not part of that comparison.


```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import. `../gufo-rfc3986-uri` supplies the URI individual. The spine does not import `gufo-citation`. `ci/upstream.lock` pins `gufo-harness` at `5dcc208cdd1a5a9a20d4139408342d7806c3acdc` on master, not tag `v0.1.0`.

Definitions in the Turtle are original wording. `xmlbase:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.

## Event-B

Read with `skills/eventb-spec-reading/SKILL.md` against XML Base (Second Edition), 28 January 2009, in `references/REC-xmlbase-20090128.html`. `gufo-markup` has no Event-B model; its README on `main` records that it stays unrefined. This ontology imports markup and does not import a markup theory. `gufo-rfc3986-uri` on `main` at `36948bb879b1` stays unrefined. The reasoned module does not import `https://hiltonroscoe.com/ns/gufo/uri#`, so that refinement is not restated. `gufo-xml1.0` on `main` is not imported: `ontology/alignment.ttl` uses `markup:alignsWith`, and an alignment is not an import. Its machines are not restated. `gufo-xmlns` on `main` at `99cafa6f9882303ca8b7ffde4c960d61aa04e51f` has no Event-B model. Namespaces is a citation, not an import.

The closure document is the ontology that declares the `cov:addressedBy` term. For clauses 1, 2, 3, 4.2, and 5 that document is `https://hiltonroscoe.com/ns/gufo/xmlbase#base-uri`. It imports the spine, which imports gUFO and markup. It does not import the URI ontology, XML, or Namespaces. `ontology/base-uri-abox.ttl` imports the URI ontology and is not a closure document. Clauses 3.1, 4.1, 4.3, 4.4, A, B, C, and D declare no class, so they have no closure document.

No sentence is a transition. The edition says which base information applies among an element, a document entity, and an external entity that are already present together. It does not distinguish the state before an event from the state after it, and it does not enable an event only in some states. There is no `eventb/` directory, no Camille text, and no coverage registry. The OWL modules are the whole formalization, so this repository generates no proof obligations.

| Clause | Reading |
|---|---|
| 1 | `xmlbase:XmlBaseLanguage` is the rule-set, an abstract individual. The question the introduction poses is the question the later clauses answer, and it adds no after-state. Where a specification does not reference XML Base, behavior of `xml:base` is undefined, so that sentence has no after-state. Which strings count as URIs is left to each vocabulary. A future media-type document is an expectation, not a processor change. |
| 2 | The RFC 2119 words are the cited requirement keywords. Base URI and relative URI are used as RFC 3986 defines them. `xmlbase:hasBaseUriValue` stays the reified link from the quality to its value. The value's class is `https://hiltonroscoe.com/ns/gufo/uri#URI`, and this closure does not import that ontology. |
| 3 | `xmlbase:XmlBaseAttribute` is an intrinsic mode of one element. `xmlbase:indicatesBaseUri` is the functional link to `xmlbase:BaseUri`, and the attribute is not the quality. The attribute value is a legacy extended IRI. That note is a citation, and no LEIRI ontology is imported. The `xml` prefix binding is the Namespaces fact, which this closure does not import and which has no Event-B model to restate. A processor that is not namespace-aware can still carry the attribute. The worked resolutions illustrate the later clauses. Declaring the attribute for validity is XML's rule: this closure does not import `https://hiltonroscoe.com/ns/gufo/xml#`, and those machines are not restated. |
| 3.1 | No class declares this clause, so there is no closure document. The value may contain characters a URI excludes, except characters that XML excludes and so cannot appear. An application that returns an element's base URI should return that value without percent-escaping. The returned value is not a class this repository declares. That sentence stays recorded. It is not weakened to a flag that the value is unescaped, because the edition states the characters of the returned value and this closure has neither a character class nor a URI class. |
| 4 | Not a leaf. The opening states no separate rule. The four children are the sentences. |
| 4.1 | No class declares this clause, so there is no closure document. The four-level priority is the RFC 3986 retrieval order, left unrefined in `gufo-rfc3986-uri`. This recommendation specifies the embedded-content rule for XML, which is clauses 4.2 through 4.4. The application default varies by application and has no single after-state. |
| 4.2 | A relative URI is resolved relative to an element, a document entity, or an external entity. `xmlbase:BaseUri` inheres in exactly one of `xmlbase:XmlElement`, `xmlbase:XmlDocument`, and `xmlbase:ExternalEntity`. An attribute, a character, an internal entity, and freestanding text are not bearers. The reference and the base in scope are present together. The document or external entity's base is the URI used to retrieve it. That value is `https://hiltonroscoe.com/ns/gufo/uri#URI`, which this closure does not import, and the RFC 3986 rule is not restated. An element's base is the `xml:base` on that element, otherwise its parent's base within the same entity, otherwise the containing entity's base. The element, the attribute, the parent, and the entity are present together. The shape is not a phase. Descendants keep that base until another `xml:base` in the same entity. An `xml:base` value that is not a valid legacy extended IRI leaves the base application-dependent, so that sentence has no after-state. |
| 4.3 | No class declares this clause, so there is no closure document. Text, an `xml:base` value, any other attribute, and a processing instruction are four positions of one relative URI. The relative URI is an individual of the URI ontology, which this closure does not import. The positions are XML constructs, and this closure does not import `https://hiltonroscoe.com/ns/gufo/xml#`. A defaulted `xml:base` can diverge from the infoset base URI when a non-validating processor skips an external default. That is XML attribute defaulting, already discharged and not restated, and the edition does not pick one after-state for it. |
| 4.4 | No class declares this clause, so there is no closure document. Same-document references, and the special retrieval of an empty reference or a fragment, are RFC 3986 and are not restated. Used as `xml:base`, those references are not dereferenced. The processor resolves them in the usual way, and `xml:base=""` does not reset the base to the document's. Usual resolution is the RFC 3986 algorithm, which this closure does not import. That sentence stays recorded. It is not weakened to a flag that the base was not reset. Some existing processors do reset, and the edition discourages the values. It does not offer that reset as a second result. |
| 5 | `xmlbase:BaseUriCalculation` is the constraint an application meets when the base URIs it calculates follow this recommendation. The steps are the clauses above. They are not a cardinality on this class and not an event. |
| A | No class declares this clause. The entries are the citation individuals. Naming a document does not import its classes. |
| B | Non-normative. No construct is taken from it. |
| C | Non-normative, and the section was deleted. No construct. |
| D | Non-normative. Each item points at a change already read in the normative text. The first edition stays a citation. |

```
references/                    XML Base (Second Edition), 28 January 2009
ontology/foundational.ttl      Phase 1 spine. Imports gUFO and markup. No domain class
ontology/foundational-abox.ttl Phase 1 examples. Empty
ontology/base-uri.ttl          Phase 2. Base URI quality, bearers, and the xml:base attribute
ontology/base-uri-abox.ttl     The value module. Imports the URI ontology and states uri:sampleUri
ontology/alignment.ttl         alignsWith for the document, the element, and the attribute
ontology/citations.ttl         Edition record. Not imported by the spine
ontology/clauses.ttl           Leaf manifest
ontology/coverage.ttl          One Coverage- entry per leaf
ontology/extracted-manifest.txt  re-extraction of references/
ontology/provisions.tsv        requirement rows from that extraction
cq/                            competency-question catalogs the gate executes
docs/clause-map.md             clause to phase map
tests are under src/test/java
skills/ontology-inconsistency-triage/
ci/gate.ps1
```

Write the clause map before adding a class. Generation declares no domain class. Do not fill the empty spine with a `gufo:Kind` of `gufo:Object`. For each construct that also exists in another ontology, record import, subclass, alignment, citation, or a shared third ontology in the module comment before the axiom. Modules of this specification import one another. Do not add classes to another specification's namespace.

Each later phase is one module, one A-box, one catalog, and one gate test. A normative production is encoded, or recorded with a rationale that names an expressivity limit.
