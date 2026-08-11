package com.example.rag_system;


import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

class ModularityTests {

    static final ApplicationModules modules =
        ApplicationModules.of(RagSystemApplication.class);

    @Test
    void verify() {
        modules.verify();
    }

    @Test
    void writeDocs() {
        new Documenter(modules).writeDocumentation();
    }
}