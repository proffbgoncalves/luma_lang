/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.iff.luma.analise.semantica.escopo;

import br.edu.iff.luma.analise.semantica.simbolo.Simbolo;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 *
 * @author fbarr
 */
public final class Escopo {
    
    private final Escopo pai;
    
    private final Map<String, Simbolo> locais = new LinkedHashMap<String, Simbolo>();
    
    public Escopo(Escopo pai) {
        this.pai = pai;
    }
    
    public boolean declarar (Simbolo simbolo) {
        if (this.locais.containsKey(simbolo.nome())) {
            return false;
        }
        
        this.locais.put(simbolo.nome(), simbolo);
        
        return true;
    }
    
    public Simbolo local (String nome) {
        return this.locais.get(nome);
    }
    
    public Simbolo resolver (String nome) {
        
        Simbolo encontrado = this.local(nome);
        
        if (encontrado != null) {
            return encontrado;
        }
        
        if (this.pai != null) {
            return this.pai.resolver(nome);
        }
        
        return null;
        
    }
    
    public Map<String, Simbolo> simbolos() {
        return Collections.unmodifiableMap(locais);
    }
    
}
