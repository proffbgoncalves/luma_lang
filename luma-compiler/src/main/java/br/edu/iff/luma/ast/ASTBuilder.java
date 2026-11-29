/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.iff.luma.ast;

import br.edu.iff.luma.LumaParser;
import br.edu.iff.luma.LumaParserBaseVisitor;
import br.edu.iff.luma.ast.AST.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author fbarr
 */
public class ASTBuilder extends LumaParserBaseVisitor<No>{

    @Override
    public No visitPrograma(LumaParser.ProgramaContext ctx) {
        
        System.out.println("Programa");
        
        List declaracoes = new ArrayList();
        
        for (LumaParser.DeclaracaoContext declaracao : ctx.declaracao()) {
            
            declaracoes.add(visit(declaracao)); 
        }
        
        Programa programa = new Programa(ctx.declaracaoModulo().ID().getText(), declaracoes, (Bloco) visit(ctx.blocoMain()));
        
        return programa;
    }

    @Override
    public No visitDeclaracaoConstante(LumaParser.DeclaracaoConstanteContext ctx) {
        System.out.println("Constante");
        
        return new Constante(ctx.ID().getText(), (Tipo) visit(ctx.tipo()), (Expressao) visit(ctx.expressao()));
    }

    @Override
    public No visitDeclaracaoVariavel(LumaParser.DeclaracaoVariavelContext ctx) {
        System.out.println("Variavel");
        
        Variavel variavel = null;
        
        if (ctx.ASSIGN() == null) {
            variavel = new Variavel(ctx.ID().getText(), (Tipo) visit(ctx.tipo()), Optional.<Expressao>empty());
        } else {
            variavel = new Variavel(ctx.ID().getText(), (Tipo) visit(ctx.tipo()), Optional.<Expressao>of((Expressao) visit(ctx.expressao())));
        }
        
        return variavel; 
    }

    @Override
    public No visitLiteral(LumaParser.LiteralContext ctx) {
        String categoria = "";
        
        if (ctx.INT_LITERAL() != null) {
            categoria = "INT_LITERAL";
        }
        
        if (ctx.FLOAT_LITERAL()!= null) {
            categoria = "FLOAT_LITERAL";
        }
        
        if (ctx.TRUE() != null) {
            categoria = "TRUE";
        }
        
        if (ctx.FALSE() != null) {
            categoria = "FALSE";
        }
        
        if (ctx.CHAR_LITERAL()!= null) {
            categoria = "CHAR_LITERAL";
        }
        
        if (ctx.STRING_LITERAL() != null) {
            categoria = "STRING_LITERAL";
        }
        
        System.out.println(categoria + ", " + ctx.getText());
        return new Literal(categoria, ctx.getText());
    }

    @Override
    public No visitDeclaracaoStruct(LumaParser.DeclaracaoStructContext ctx) {
        
        System.out.println("Estrutura");
        
        List campos = new ArrayList();
        
        for (LumaParser.CampoStructContext campoCtx: ctx.campoStruct()) {
            campos.add(visit(campoCtx));
        }
        
        return new Estrutura(ctx.ID().getText(), campos);
    }

    @Override
    public No visitCampoStruct(LumaParser.CampoStructContext ctx) {
        System.out.println("Campo Estrutura");
        return new CampoStruct(ctx.ID().getText(), (Tipo) visit(ctx.tipo()));
    }

    @Override
    public No visitTipo(LumaParser.TipoContext ctx) {
        Tipo tipo = null;
        
        System.out.println(ctx.tipoBase().getText());
        
        if (ctx.LBRACK() == null) {
            tipo = new Tipo(ctx.tipoBase().getText(), Optional.<String>empty());
        } else {
            String tamanho = ctx.INT_LITERAL().getText();
            System.out.println(tamanho);
            tipo = new Tipo(ctx.tipoBase().getText(), Optional.<String>of(tamanho));
        }
        
        return tipo;
    }

    @Override
    public No visitDeclaracaoFuncao(LumaParser.DeclaracaoFuncaoContext ctx) {
        List parametros = new ArrayList();
        
        for (LumaParser.ParametroContext parametroCtx: ctx.listaParametros().parametro()) {
            
            parametros.add(new Parametro(parametroCtx.ID().getText(), (Tipo) visit(parametroCtx.tipo())));
            
        }
        
        return new Funcao(ctx.ID().getText(), parametros, (Tipo) visit(ctx.tipo()), (Bloco) visit(ctx.bloco()));
    }

    @Override
    public No visitDeclaracaoProcedimento(LumaParser.DeclaracaoProcedimentoContext ctx) {
        
        List parametros = new ArrayList();
        
        for (LumaParser.ParametroContext parametroCtx: ctx.listaParametros().parametro()) {
            
            parametros.add(new Parametro(parametroCtx.ID().getText(), (Tipo) visit(parametroCtx.tipo())));
            
        }
        
        return new Procedimento(ctx.ID().getText(), parametros, (Bloco) visit(ctx.bloco()));
    }
    
    
    
    
    
    
       
}
