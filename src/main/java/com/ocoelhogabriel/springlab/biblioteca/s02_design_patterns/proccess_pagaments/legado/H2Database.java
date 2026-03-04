package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.legado;


import java.sql.*;

public class H2Database {

  private Connection connection;

  public void conectar() {
    try {
      // Conecta ao H2 em memória e mantém o banco vivo enquanto a JVM rodar
      connection = DriverManager.getConnection("jdbc:h2:mem:pagamentos;DB_CLOSE_DELAY=-1", "sa", "");

      // Criação da tabela (débito técnico intencional misturado na conexão)
      Statement stmt = connection.createStatement();
      stmt.execute(
          "CREATE TABLE IF NOT EXISTS transacoes (id VARCHAR(36), metodo VARCHAR(20), valor DECIMAL(10,2), status VARCHAR(20))");
      stmt.close();

      System.out.println("Conexão com H2 in-memory estabelecida.");
    } catch (Exception e) {
      throw new RuntimeException("Falha ao conectar no H2", e);
    }
  }

  public void executarQuery(String query) {
    try {
      Statement stmt = connection.createStatement();
      stmt.executeUpdate(query);
      stmt.close();
      System.out.println("Query executada: " + query);
    } catch (Exception e) {
      throw new RuntimeException("Falha ao executar query no H2", e);
    }
  }

  public void desconectar() {
    try {
      if (connection != null && !connection.isClosed()) {
        connection.close();
        System.out.println("Conexão com H2 encerrada.");
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}