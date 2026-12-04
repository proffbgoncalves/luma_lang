/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.iff.luma.analise.sintatica.ast;

import br.edu.iff.luma.LumaLexer;
import br.edu.iff.luma.LumaParser;
import br.edu.iff.luma.LumaParserBaseVisitor;
import br.edu.iff.luma.analise.sintatica.ast.AST.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.antlr.v4.runtime.tree.ParseTree;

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
    public No visitDeclaracaoProcedimento(LumaParser.DeclaracaoProcedimentoContext ctx) {
        System.out.println("Procedimento");
        
        List parametros = new ArrayList();
        
        for(LumaParser.ParametroContext parametroCtx: ctx.listaParametros().parametro()) {
            parametros.add(visit(parametroCtx));
        }
        
        return new Procedimento(ctx.ID().getText(), parametros, (Bloco) visit(ctx.bloco()));
    }

    @Override
    public No visitDeclaracaoFuncao(LumaParser.DeclaracaoFuncaoContext ctx) {
        System.out.println("Funcao");
        
        List parametros = new ArrayList();
        
        for(LumaParser.ParametroContext parametroCtx: ctx.listaParametros().parametro()) {
            parametros.add(visit(parametroCtx));
        }
        
        return new Funcao(ctx.ID().getText(), parametros, (Tipo) visit(ctx.tipo()), (Bloco) visit(ctx.bloco()));
    }

    @Override
    public No visitParametro(LumaParser.ParametroContext ctx) {
        return new Parametro(ctx.ID().getText(), (Tipo) visit(ctx.tipo()));
    }

    @Override
    public No visitBloco(LumaParser.BlocoContext ctx) {
        List comandos = new ArrayList();

        for (LumaParser.ComandoContext comandoCtx: ctx.comando()) {
            
            comandos.add(visit(comandoCtx));
            
        }
        
        return new Bloco(comandos);
    }

    @Override
    public No visitComandoReturn(LumaParser.ComandoReturnContext ctx) {
        return new Retorno((Expressao) visit(ctx.expressao()));
    }

    @Override
    public No visitExpressaoPrimaria(LumaParser.ExpressaoPrimariaContext ctx) {
        if (ctx.literal() != null)
            return visit(ctx.literal());
        
        if (ctx.chamada()!= null)
            return visit(ctx.chamada());
        
        if (ctx.referencia()!= null)
            return visit(ctx.referencia());
                
        return visit(ctx.expressao());
    }

    @Override
    public No visitExpressaoUnaria(LumaParser.ExpressaoUnariaContext ctx) {
        return super.visitExpressaoUnaria(ctx); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public No visitExpressaoMultiplicativa(LumaParser.ExpressaoMultiplicativaContext ctx) {
        
        Expressao acumulada = (Expressao) visit(ctx.expressaoUnaria(0));
        
        for (int i = 1; i < ctx.expressaoUnaria().size(); i++) {
            String operador = ctx.getChild(2 * i - 1).getText();
            
            Expressao direita = (Expressao) visit(ctx.expressaoUnaria(i));
            
            acumulada = new Binaria(operador, acumulada, direita);
        }
        
        return acumulada;
    }

    @Override
    public No visitExpressaoAditiva(LumaParser.ExpressaoAditivaContext ctx) {
        
        Expressao acumulada = (Expressao) visit(ctx.expressaoMultiplicativa(0));
        
        for (int i = 1; i < ctx.expressaoMultiplicativa().size(); i++) {
            String operador = ctx.getChild(2 * i - 1).getText();
            
            Expressao direita = (Expressao) visit(ctx.expressaoMultiplicativa(i));
            
            acumulada = new Binaria(operador, acumulada, direita);
        }
        
        return acumulada;
    }

    @Override
    public No visitReferencia(LumaParser.ReferenciaContext ctx) {
        Referencia atual = new Nome(ctx.ID(0).getText());
        
        for (int i = 1; i < ctx.getChildCount(); ) {
            if (ctx.getChild(i).getText().equals("[")) {
                atual = new Indice(atual, (Expressao) visit(ctx.getChild(i + 1)));
                i += 3;
            } else {
                atual = new Campo(atual, ctx.getChild(i + 1).getText());
                i += 2;
            }
        }
        
        return atual;
    }

    @Override
    public No visitComandoPrint(LumaParser.ComandoPrintContext ctx) {
        
        List valores = new ArrayList();
        
        for (LumaParser.ExpressaoContext expressaoCtx: ctx.listaExpressoes().expressao()) {
            valores.add(visit(expressaoCtx));
        }
        
        return new Impressao(valores);
    }

    @Override
    public No visitComandoRead(LumaParser.ComandoReadContext ctx) {
        return new Leitura((Referencia) visit(ctx.referencia()));
    }

    @Override
    public No visitChamada(LumaParser.ChamadaContext ctx) {
        
        List argumentos = new ArrayList();
        
        for (LumaParser.ExpressaoContext expressaoCtx: ctx.argumentos().expressao()) {
            argumentos.add(visit(expressaoCtx));
        }
                
        return new Chamada(ctx.ID().getText(), argumentos);
    }

    @Override
    public No visitComandoChamada(LumaParser.ComandoChamadaContext ctx) {
        return new ChamadaComando((Chamada) visit(ctx.chamada()));
    }

    @Override
    public No visitComandoAtribuicao(LumaParser.ComandoAtribuicaoContext ctx) {
        return new Atribuicao((Referencia) visit(ctx.referencia()), (Expressao) visit(ctx.expressao()));
    }

    @Override
    public No visitExpressaoRelacional(LumaParser.ExpressaoRelacionalContext ctx) {
        System.out.println("br.edu.iff.luma.ast.ASTBuilder.visitExpressaoRelacional()");
        
        if (ctx.getChildCount() == 1) {
            return visit(ctx.expressaoAditiva(0));
        }
        
        return new Binaria(ctx.getChild(1).getText(), (Expressao) visit(ctx.expressaoAditiva(0)), (Expressao) visit(ctx.expressaoAditiva(1)));
    }

    @Override
    public No visitExpressaoIgualdade(LumaParser.ExpressaoIgualdadeContext ctx) {
        System.out.println("br.edu.iff.luma.ast.ASTBuilder.visitExpressaoIgualdade()");
        
        if (ctx.getChildCount() == 1) {
            return visit(ctx.expressaoRelacional(0));
        }
        
        return new Binaria(ctx.getChild(1).getText(), (Expressao) visit(ctx.expressaoRelacional(0)), (Expressao) visit(ctx.expressaoRelacional(1)));
    }

    @Override
    public No visitExpressaoE(LumaParser.ExpressaoEContext ctx) {
        System.out.println("br.edu.iff.luma.ast.ASTBuilder.visitExpressaoE()");
        
        Expressao acumulada = (Expressao) visit(ctx.expressaoIgualdade(0));
        
        for (int i = 1; i < ctx.expressaoIgualdade().size(); i++) {
            String operador = ctx.getChild(2 * i - 1).getText();
            
            Expressao direita = (Expressao) visit(ctx.expressaoIgualdade(i));
            
            acumulada = new Binaria(operador, acumulada, direita);
        }
        
        return acumulada;
    }

    @Override
    public No visitExpressaoOu(LumaParser.ExpressaoOuContext ctx) {
        System.out.println("br.edu.iff.luma.ast.ASTBuilder.visitExpressaoOu()");
        
        Expressao acumulada = (Expressao) visit(ctx.expressaoE(0));
        
        for (int i = 1; i < ctx.expressaoE().size(); i++) {
            String operador = ctx.getChild(2 * i - 1).getText();
            
            Expressao direita = (Expressao) visit(ctx.expressaoE(i));
            
            acumulada = new Binaria(operador, acumulada, direita);
        }
        
        return acumulada;
    }

    @Override
    public No visitComandoIf(LumaParser.ComandoIfContext ctx) {
        
        Optional<Comando> senao = Optional.<Comando>empty();
        
        if (ctx.comandoIf() != null) {
            senao = Optional.<Comando>of((Comando) visit(ctx.comandoIf()));
        } else if (ctx.bloco().size() == 2) {
            senao = Optional.<Comando>of((Comando) visit(ctx.bloco(1)));
        }
        
        return new Se((Expressao) visit(ctx.expressao()), (Bloco) visit(ctx.bloco(0)), senao);

    }

    @Override
    public No visitComandoFor(LumaParser.ComandoForContext ctx) {
        return new Para(
                    ctx.ID().getText(), 
                    (Expressao) visit(ctx.expressao(0)), 
                    (Expressao) visit(ctx.expressao(1)), 
                    (Expressao) visit(ctx.expressao(2)), 
                    (Bloco) visit(ctx.bloco())
        );
    }

    @Override
    public No visitComandoRepeat(LumaParser.ComandoRepeatContext ctx) {
        return new Repita((Bloco) visit(ctx.bloco()), (Expressao) visit(ctx.expressao()));
    }

    @Override
    public No visitComandoWhile(LumaParser.ComandoWhileContext ctx) {
        return new Enquanto((Expressao) visit(ctx.expressao()), (Bloco) visit(ctx.bloco()));
    }

    @Override
    public No visitComandoContinue(LumaParser.ComandoContinueContext ctx) {
        return new Continue();
    }

    @Override
    public No visitComandoBreak(LumaParser.ComandoBreakContext ctx) {
        return new Pare();
    }

    @Override
    public No visitComandoSwitch(LumaParser.ComandoSwitchContext ctx) {
        
        List casos = new ArrayList();
        
        for (LumaParser.CasoSwitchContext casoSwitchCtx: ctx.casoSwitch()) {
            casos.add(visit(casoSwitchCtx));
        }
        
        Optional<Bloco> padrao;
        
        if (ctx.defaultSwitch() == null) {
            padrao = Optional.<Bloco>empty();
        } else {
            padrao = Optional.<Bloco>of((Bloco) visit(ctx.defaultSwitch()));
        }
        
        return new Escolha((Expressao) visit(ctx.expressao()), casos, padrao);
    }

    @Override
    public No visitDefaultSwitch(LumaParser.DefaultSwitchContext ctx) {
        return visit(ctx.bloco());
    }

    @Override
    public No visitLiteralCase(LumaParser.LiteralCaseContext ctx) {
        String categoria = LumaLexer.VOCABULARY.getSymbolicName(ctx.getStart().getType());
        return new Literal(categoria, ctx.getText());
    }

    @Override
    public No visitCasoSwitch(LumaParser.CasoSwitchContext ctx) {
        return new Caso((Literal) visit(ctx.literalCase()), (Bloco) visit(ctx.bloco()));
    }
    
    
    
    
    
    
    
    
    
    
    
    

        
}
