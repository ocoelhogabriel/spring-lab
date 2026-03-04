package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.refactory;

import java.sql.*;

/**
 * Implementação concreta de persistência utilizando um banco H2 em memória.
 * <p>
 * Padrões/Conceitos: - <b>Adapter Pattern (Driven Adapter)</b>: Adapta a
 * interface {@link TransacaoRepository} para
 * falar com o banco H2 via JDBC. - <b>Infrastructure Code</b>: Isola todo o
 * detalhe de tecnologia do banco de dados
 * longe das regras de negócio.
 */
public class H2TransacaoRepository implements TransacaoRepository {

  private final String jdbcUrl = "jdbc:h2:mem:pagamentos;DB_CLOSE_DELAY=-1";

  public H2TransacaoRepository() {
    try (Connection conn = DriverManager.getConnection(jdbcUrl, "sa", ""); Statement stmt = conn.createStatement()) {
      stmt.execute(
          "CREATE TABLE IF NOT EXISTS transacoes (id VARCHAR(36), metodo VARCHAR(20), valor DECIMAL(10,2), status VARCHAR(20))");
    } catch (Exception e) {
      throw new RuntimeException("Falha ao inicializar H2", e);
    }
  }

  @Override
  public void salvar(Transacao transacao) {
    String sql = "INSERT INTO transacoes (id, metodo, valor, status) VALUES (?, ?, ?, ?)";

    try (Connection conn = DriverManager.getConnection(jdbcUrl, "sa",
        ""); PreparedStatement stmt = conn.prepareStatement(sql)) {

      stmt.setString(1, transacao.id());
      stmt.setString(2, transacao.metodo());
      stmt.setBigDecimal(3, transacao.valor());
      stmt.setString(4, transacao.status().name());
      stmt.executeUpdate();

      System.out.println("[DB] Transação persistida: " + transacao.id() + " com status: " + transacao.status().name());
    } catch (Exception e) {
      throw new RuntimeException("Falha ao salvar transação no banco", e);
    }
  }
}
