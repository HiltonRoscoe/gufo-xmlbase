package com.hiltonroscoe.gufo.xmlbase;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Phase 2. The base URI is a quality. Its value is the URI individual
 * owned by https://hiltonroscoe.com/ns/gufo/uri#.
 * That import is only in ontology/base-uri-abox.ttl, which is loaded first
 * so the reasoner follows it. The spine does not import gufo-citation.
 * XML and Namespaces stay citations. Alignment uses markup:alignsWith.
 */
class BaseUriGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xmlbase#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String URI = "https://hiltonroscoe.com/ns/gufo/uri#";
    private static final String URI_IMPORT = "owl:imports <" + URI + ">";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    @Test
    void baseUriPassesTheGlobalGate() throws Exception {
        var reasoned = List.of(
                "ontology/foundational.ttl",
                "ontology/base-uri.ttl",
                "ontology/alignment.ttl");
        for (String relative : reasoned) {
            String text = Files.readString(ROOT.resolve(relative), StandardCharsets.UTF_8);
            assertFalse(text.contains(URI_IMPORT), relative);
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xml#>"), relative);
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xmlns#>"), relative);
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/citation#>"), relative);
        }
        String abox = Files.readString(ROOT.resolve("ontology/base-uri-abox.ttl"), StandardCharsets.UTF_8);
        assertTrue(abox.contains(URI_IMPORT), "the value module imports the URI ontology");
        assertFalse(abox.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/citation#>"));
        String alignment = Files.readString(ROOT.resolve("ontology/alignment.ttl"), StandardCharsets.UTF_8);
        assertTrue(alignment.contains("markup:alignsWith"));

        var importers = new ArrayList<String>();
        try (var walk = Files.walk(ROOT.resolve("ontology"))) {
            for (Path file : walk.filter(Files::isRegularFile).toList()) {
                String text = Files.readString(file, StandardCharsets.UTF_8);
                if (text.contains(URI_IMPORT)) {
                    importers.add(ROOT.relativize(file).toString().replace('\\', '/'));
                }
            }
        }
        assertEquals(List.of("ontology/base-uri-abox.ttl"), importers);

        var cqs = CqCatalog.read(ROOT.resolve("cq/base-uri-cq.ttl"));
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        Path markup = ROOT.resolve("..").resolve("gufo-markup").resolve("ontology").resolve("foundational.ttl")
                .normalize();
        Path uri = ROOT.resolve("..").resolve("gufo-rfc3986-uri").resolve("ontology").resolve("foundational.ttl")
                .normalize();
        Path spine = ROOT.resolve("ontology/foundational.ttl");
        assertTrue(Files.isRegularFile(markup), "sibling ontology is required and was not found: " + markup);
        assertTrue(Files.isRegularFile(uri), "sibling ontology is required and was not found: " + uri);

        // The value module is loaded first. Its import of the spine is mapped
        // here, so the gate does not treat the value module as the spine document.
        var files = List.of(
                ROOT.resolve("ontology/base-uri-abox.ttl"),
                ROOT.resolve("ontology/base-uri.ttl"),
                ROOT.resolve("ontology/alignment.ttl"));
        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup),
                new SupportOntology(NS, spine),
                new SupportOntology(URI, uri)),
                List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }
}
