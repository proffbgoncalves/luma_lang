/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package br.edu.iff.luma;

import br.edu.iff.luma.analise.sintatica.ast.AST;
import br.edu.iff.luma.analise.sintatica.ast.ASTBuilder;
import br.edu.iff.luma.inspecao.InspecaoVisitor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ParseTree;

/**
 *
 * @author fbarr
 */
public class Main {

    public static void main(String[] args) throws IOException {
        InputStream stream = Main.class.getResourceAsStream(
                "/avaliacao_aluno.luma");
        if (stream == null) {
            throw new IllegalStateException("Arquivo .luma nao encontrado.");
        }

        CharStream input = CharStreams.fromStream(stream, StandardCharsets.UTF_8);
        LumaLexer lexer = new LumaLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        tokens.fill();
        for (Token token : tokens.getTokens()) {
            String name = LumaLexer.VOCABULARY
                    .getSymbolicName(token.getType());
            System.out.printf("%-18s %s%n", name, token.getText());
        }
        
        LumaParser parser = new LumaParser(tokens);
        
        ParseTree tree = parser.programa();
        
//        InspecaoVisitor inspecaoVisitor = new InspecaoVisitor();
//        
//        System.out.println("\n");
//        
//        inspecaoVisitor.visit(tree);
        
        ASTBuilder builder = new ASTBuilder();
        
        AST.Programa programa = (AST.Programa) builder.visit(tree);
        
        System.out.println("br.edu.iff.luma.Main.main()");
    }
}
