package br.edu.iff.luma.analise.sintatica.ast;

import java.util.List;
import java.util.Optional;

/**
 *
 * @author fbarr
 */
public abstract class AST {
    
    public interface No {}
    
    public interface Expressao extends No {}
    
    public interface Comando extends No {}
    
    public interface Declaracao extends No {}
    
    public interface Referencia extends Expressao {}
    
    
    public record Literal (String categoria, String lexema) implements Expressao {}
    public record Nome(String texto) implements Referencia {}
    public record Indice (Referencia base, Expressao indice) implements Referencia {}
    public record Campo (Referencia base, String nome) implements Referencia {}
    public record Unaria (String operador, Expressao operando) implements Expressao {}
    public record Binaria (String operador, Expressao esquerda, Expressao direita) implements Expressao {}
    
    public record Chamada (String nome, List<Expressao> argumentos) implements Expressao {
        public Chamada { argumentos = List.copyOf(argumentos); }
    }
    
    public record Bloco(List<Comando> comandos) implements Comando {
        public Bloco {comandos = List.copyOf(comandos); }
    }
    
    public record Atribuicao (Referencia alvo, Expressao valor) implements Comando {}
    public record Leitura (Referencia alvo) implements Comando {}
    
    public record Impressao(List<Expressao> valores) implements Comando {
        public Impressao {valores = List.copyOf(valores); }
    }
    
    public record Se (Expressao condicao, Bloco entao, Optional<Comando> senao) implements Comando {}
    public record Enquanto(Expressao condicao, Bloco bloco) implements Comando {}
    public record Para(String variavel, Expressao inicio, Expressao fim, Expressao passo, Bloco corpo) implements Comando {}
    public record Repita (Bloco corpo, Expressao condicao) implements Comando {}
    public record Pare() implements Comando {}
    public record Continue() implements Comando {}
    public record Retorno(Expressao valor) implements Comando {}
    public record ChamadaComando(Chamada chamada) implements Comando {}
    public record Caso(Literal valor, Bloco corpo) implements Comando {}
    
    public record Escolha(Expressao seletor, List<Caso> casos, Optional<Bloco> padrao) implements Comando {
        public Escolha {casos = List.copyOf(casos); }
    }
    
    public record Tipo (String nome, Optional<String> tamanho) implements No {}
    public record Parametro(String nome, Tipo tipo) implements No {}
    public record CampoStruct(String nome, Tipo tipo) implements No {}
    public record Variavel(String nome, Tipo tipo, Optional<Expressao> inicializador) implements Declaracao {}
    public record Constante(String nome, Tipo tipo, Expressao valor) implements Declaracao {}
    
    public record Estrutura (String nome, List<CampoStruct> campos) implements Declaracao {
        public Estrutura {campos = List.copyOf(campos); }
    }
    
    public record Funcao (String nome, List<Parametro> parametros, Tipo retorno, Bloco corpo) implements Declaracao {
        public Funcao {parametros = List.copyOf(parametros); }
    }
    
    public record Procedimento (String nome, List<Parametro> parametros, Bloco corpo) implements Declaracao {
        public Procedimento {parametros = List.copyOf(parametros);}
    }
    
    public record Programa (String modulo, List<Declaracao> declaracoes, Bloco principal) implements No{
        public Programa {declaracoes = List.copyOf(declaracoes); }
    }
    
}
