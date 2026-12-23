package br.com.app_discolandia.acervo;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ModularityTests {
    @Test
    void verificaEstruturaModular() {
        ApplicationModules.of(AcervoApplication.class).verify();
    }
}