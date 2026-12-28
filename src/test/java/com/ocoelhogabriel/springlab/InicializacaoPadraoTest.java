package com.ocoelhogabriel.springlab;

import static org.assertj.core.api.Assertions.assertThat;

import java.sql.Connection;
import javax.sql.DataSource;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/** Usa a configuração principal, que o application.yaml de teste normalmente encobre. */
@SpringBootTest(properties = "spring.config.location=file:src/main/resources/application.yaml")
class InicializacaoPadraoTest {

    @Autowired
    private DataSource dataSource;

    @Test
    @DisplayName("A aplicação sobe com a configuração principal, sem serviço externo")
    void sobeComAConfiguracaoPrincipal() throws Exception {
        try (Connection conexao = dataSource.getConnection()) {
            assertThat(conexao.getMetaData().getDatabaseProductName()).isEqualTo("H2");
        }
    }
}
