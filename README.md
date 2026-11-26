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
