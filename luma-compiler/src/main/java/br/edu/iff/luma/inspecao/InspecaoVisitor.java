/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.iff.luma.inspecao;

import br.edu.iff.luma.LumaParser;
import br.edu.iff.luma.LumaParserBaseVisitor;

/**
 *
 * @author fbarr
 */
public class InspecaoVisitor extends LumaParserBaseVisitor<Void>{

    @Override
    public Void visitLiteral(LumaParser.LiteralContext ctx) {
        System.out.println("literal: " + ctx.getText());
        
        return super.visitLiteral(ctx); 
    }

    @Override
    public Void visitComandoAtribuicao(LumaParser.ComandoAtribuicaoContext ctx) {
        System.out.println("atribuicao: " + ctx.referencia().getText());
        return super.visitComandoAtribuicao(ctx); 
    }

    @Override
    public Void visitPrograma(LumaParser.ProgramaContext ctx) {
        System.out.println("modulo: " + ctx.declaracaoModulo().ID().getText());
        return super.visitPrograma(ctx); 
    }
    
    
    
}
