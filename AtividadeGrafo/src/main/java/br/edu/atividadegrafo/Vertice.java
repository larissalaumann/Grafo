/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.atividadegrafo;

import java.util.ArrayList;

/**
 *
 * @author User
 */
public class Vertice {
    private String valor;

    public Vertice(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Vertice (" + valor + ')';
    }
    
    
    
    
}
