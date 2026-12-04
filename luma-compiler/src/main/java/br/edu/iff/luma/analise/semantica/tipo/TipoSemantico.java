/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.edu.iff.luma.analise.semantica.tipo;

/**
 *
 * @author fbarr
 */
public interface TipoSemantico {
    
    enum Basico implements TipoSemantico {
        INT, 
        FLOAT,
        BOOL,
        CHAR,
        STRING,
        VOID,
        ERRO
    }
    
    record Vetor (TipoSemantico elemento, int tamanho) implements TipoSemantico {}
    
    record Estrutura (String nome) implements TipoSemantico {}
    
}
