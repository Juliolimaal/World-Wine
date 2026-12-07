package com.worldwine.api.vinho;

/**
 * Marcadores usados com @JsonView para escolher quais campos serializar
 * na listagem resumida (GET /wines) e nos detalhes (GET /wines/{id}).
 */
public class Views {
    public interface Resumo {}
    public interface Detalhe extends Resumo {}
}
