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
public class Grafo {
    private ArrayList<Vertice> vertices;
    private ArrayList<Aresta> arestas;
    private boolean ponderado;
    private boolean direcionado;
    
    Grafo(boolean ponderado, boolean direcionado){
        this.vertices = new ArrayList<>();
        this.arestas = new ArrayList<>();
        this.ponderado = ponderado;
        this.direcionado = direcionado;
    }
    
    public void addVertice(String valor){
        if(validarVertice(valor)){
            vertices.add(new Vertice(valor));
        }    
    }
    
    private void mostrarVertices(){
        for(Vertice v : vertices){
            System.out.println(" * " + v.getValor());
        }
    }
    
    private boolean validarVertice(String valor){
        for(Vertice v : vertices){
            if(v.getValor().equals(valor)){
                System.out.println("O vertice ("+valor+") já existe no grafo");
                return false;
            }
        }
        return true;
    }
    
    public void removerVertice(String nome) {
        Vertice v = buscarVertice(nome);
        if (v == null) {
            System.out.println("Vértice não encontrado: " + nome);
            return;
        }

        ArrayList<Aresta> bloqueadoras = new ArrayList<>();
        for (Aresta a : arestas) {
            if (a.getOrigem().equals(v) || a.getDestino().equals(v)) {
                bloqueadoras.add(a);
            }
        }
        if (!bloqueadoras.isEmpty()) {
            System.out.println("Não é possível remover o vértice " + nome + " porque existem arestas incidentes:");
            for (Aresta a : bloqueadoras) {
                System.out.println("  " + a);
            }
            return;
        }
        vertices.remove(v);
        System.out.println("Vértice " + nome + " removido com sucesso.");
    }
    
    
    public void addAresta(String verticeInicial, String verticeFinal, 
            int peso){
        Vertice origem = buscarVertice(verticeInicial);
        Vertice destino = buscarVertice(verticeFinal);
        
        if(origem == null || destino == null){
            System.out.println("Vertices não encontrados: "
                    + origem + " - "
                    + destino
            );
            return;
        }
        
        for(Aresta a : arestas){
            if(a.getOrigem().equals(origem) && 
                    a.getDestino().equals(destino)){
                System.out.println("Já existe a aresta: " + a);
                return;
            }
        }
        
        if(!ponderado){
            peso = 0;
        }
        if(direcionado){
            arestas.add(new Aresta(origem, destino, peso));
        }else{
            arestas.add(new Aresta(origem, destino, peso));
            arestas.add(new Aresta(destino, origem, peso));
        }
    }
    
    
    public void removerAresta(String origem, String destino) {
        Vertice vOrigem = buscarVertice(origem);
        Vertice vDestino = buscarVertice(destino);
        if (vOrigem == null || vDestino == null) {
            System.out.println("Vértices não encontrados para remoção da aresta.");
            return;
        }
        
        for (int i = 0; i < arestas.size(); i++) {
            Aresta a = arestas.get(i);
            if (a.getOrigem().equals(vOrigem) && a.getDestino().equals(vDestino)) {
                arestas.remove(i);
                break;
            }
        }
        
        if (!direcionado) {
            for (int i = 0; i < arestas.size(); i++) {
                Aresta a = arestas.get(i);
                if (a.getOrigem().equals(vDestino) && a.getDestino().equals(vOrigem)) {
                    arestas.remove(i);
                    break;
                }
            }
        }
        System.out.println("Aresta removida: " + origem + " -> " + destino);
    }

    private Vertice buscarVertice(String valor) {
        for(Vertice v : vertices){
            if(v.getValor().equals(valor)){
                return v;
            }
        }
        return null;
    }
    private void mostrarAresta(){
        for(Aresta a : arestas){
           if(ponderado && a.getPeso() > 0){
                System.out.println(a.getOrigem().getValor() + " -> " + a.getDestino().getValor() + " (peso " + a.getPeso() + ")");
            } else {
                System.out.println(a.getOrigem().getValor() + " -> " + a.getDestino().getValor());
            }
        }
    }
    public void mostrarGrafo(){
        System.out.println("Grafo: " + 
                (ponderado ? "Ponderado" : "Não ponderado") + " - " +
                (direcionado ? "Direcionado" : "Não direcionado"));
        System.out.println("Quantidade de vértices do grafo: " +
                vertices.size());
        mostrarVertices();
        System.out.println("Quantidade de arestas do grafo: " +
                arestas.size());
        mostrarAresta();
    }
    
    public void mostrarMatrizAdjacente() {
        int n = vertices.size();
        int[][] matriz = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = 0;
            }
        }

        for (Aresta a : arestas) {
            int i = vertices.indexOf(a.getOrigem());
            int j = vertices.indexOf(a.getDestino());

            int valor = ponderado ? a.getPeso() : 1;

            matriz[i][j] = valor;
        }

        System.out.println("\nMatriz de Adjacência:");
        System.out.print("   ");
        for (Vertice v : vertices) {
            System.out.print(v + " ");
        }
        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.print(vertices.get(i) + " ");
            for (int j = 0; j < n; j++) {
                System.out.print(" " + matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void mostrarListaAdjacente() {
        System.out.println("\nLista de Adjacência:");

        for (Vertice v : vertices) {
            ArrayList<String> adj = new ArrayList<>();

            for (Aresta a : arestas) {
                if (a.getOrigem() == v) {
                    String destino = a.getDestino().getValor();
                    if (ponderado) {
                        destino += "(" + a.getPeso() + ")";
                    }
                    adj.add(destino);
                }
            }
            System.out.println(v + " -> " + adj);
        }
}
}
