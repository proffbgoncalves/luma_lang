/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.iff.luma.analise.semantica.simbolo;

import br.edu.iff.luma.analise.semantica.tipo.TipoSemantico;
import br.edu.iff.luma.analise.sintatica.ast.AST;
import java.util.List;

/**
 *
 * @author fbarr
 */
public record Simbolo (
    String nome,
    Categoria categoria,
    TipoSemantico tipo,
    List<TipoSemantico> parametros,
    AST.No declaracao
) {
    public enum Categoria {
        VARIAVEL,
        CONSTANTE,
        PARAMETRO,
        FUNCAO,
        PROCEDIMENTO,
        TIPO,
        CAMPO
    }

    public Simbolo {
        parametros = List.copyOf(parametros);
    }
    
    public boolean gravavel() {
        return categoria == Categoria.VARIAVEL || categoria == Categoria.PARAMETRO;
    }
    
    public boolean chamavel() {
        return categoria == Categoria.FUNCAO || categoria == Categoria.PROCEDIMENTO;
    }
    
    public boolean valor() {
        return gravavel() || categoria == Categoria.CONSTANTE;
    }
}
