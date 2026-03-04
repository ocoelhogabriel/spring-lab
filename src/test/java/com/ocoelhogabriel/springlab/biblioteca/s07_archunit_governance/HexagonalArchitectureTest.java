package com.ocoelhogabriel.springlab.biblioteca.s07_archunit_governance;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

/**
 * Enciclopédia Executável - Governança Arquitetural com ArchUnit
 * Regras aplicáveis ao Pilar s05_hexagonal_architecture.
 */
class HexagonalArchitectureTest {

    private JavaClasses importedClasses;

    @BeforeEach
    void setUp() {
        // Analisa o bytecode evitando classes de teste
        importedClasses = new ClassFileImporter()
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
                .importPackages("com.ocoelhogabriel.springlab.biblioteca");
    }

    @Test
    @DisplayName("O pacote Domain nunca pode importar nada do pacote Infra")
    void dominioNaoPodeDependerDeInfra() {
        ArchRule regra = noClasses()
                .that().resideInAPackage("..s05_hexagonal_architecture.domain..")
                .should().dependOnClassesThat().resideInAPackage("..s05_hexagonal_architecture.infra..");

        regra.check(importedClasses);
    }

    @Test
    @DisplayName("O Domínio deve ser 'Puro': Proibido dependência do Spring Framework")
    void dominioNaoDeveDependerDoSpring() {
        ArchRule regra = noClasses()
                .that().resideInAPackage("..s05_hexagonal_architecture.domain..")
                .should().dependOnClassesThat().resideInAPackage("org.springframework..");

        regra.check(importedClasses);
    }

    @Test
    @DisplayName("O Domínio deve ser 'Puro': Proibido dependência de java.sql (BD acoplado)")
    void dominioNaoDeveDependerDeBibliotecasSql() {
        ArchRule regra = noClasses()
                .that().resideInAPackage("..s05_hexagonal_architecture.domain..")
                .should().dependOnClassesThat().resideInAPackage("java.sql..");

        regra.check(importedClasses);
    }

    @Test
    @DisplayName("Garante a Arquitetura de Camadas Clássica para o Domínio Hexagonal")
    void garanteArquiteturaHexagonal() {
        ArchRule regra = layeredArchitecture()
                .consideringAllDependencies()
                .layer("Domain").definedBy("..s05_hexagonal_architecture.domain..")
                .layer("Application").definedBy("..s05_hexagonal_architecture.application..")
                .layer("Infra").definedBy("..s05_hexagonal_architecture.infra..")

                // Infra pode acessar Application e Domain
                // Application pode acessar Domain
                // Domain não pode acessar NINGUÉM dos acima
                .whereLayer("Domain").mayOnlyBeAccessedByLayers("Application", "Infra")
                .whereLayer("Application").mayOnlyBeAccessedByLayers("Infra");

        regra.check(importedClasses);
    }
}
