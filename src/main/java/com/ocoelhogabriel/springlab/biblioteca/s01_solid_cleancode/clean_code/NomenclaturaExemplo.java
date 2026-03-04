package com.ocoelhogabriel.springlab.biblioteca.s01_solid_cleancode.clean_code;

import java.util.List;
import java.util.stream.Collectors;

public class NomenclaturaExemplo {
    // Ruim (Anti-pattern)
    public List<int[]> getThem(List<int[]> list1) {
        return list1.stream().filter(x -> x[0] == 4).collect(Collectors.toList());
    }

    // Bom (Clean Code)
    private static final int STATUS_ATIVO = 4;
    
    public List<int[]> buscarContasAtivas(List<int[]> contas) {
        return contas.stream()
            .filter(conta -> conta[0] == STATUS_ATIVO)
            .collect(Collectors.toList());
    }
}
