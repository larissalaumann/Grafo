/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.edu.atividadegrafo;

/**
 *
 * @author User
 */
public class AtividadeGrafo {

    public static void main(String[] args) {
        
        System.out.println("Grafo (A) Direcionado e Ponderado");
        Grafo gA = new Grafo(true, true);
        gA.addVertice("A");
        gA.addVertice("B");
        gA.addVertice("C");
        gA.addVertice("D");

        gA.addAresta("A", "B", 5);
        gA.addAresta("B", "C", 2);
        gA.addAresta("A", "D", 7);

        gA.mostrarGrafo();

        gA.removerVertice("B"); 

        gA.removerAresta("A", "B");
        gA.removerVertice("B"); 

        gA.removerAresta("B", "C");
        gA.removerVertice("B"); 

        gA.mostrarGrafo();System.out.println("\nGrafo (B) Não Direcionado e Não Ponderado");
        Grafo gB = new Grafo(false, false);
        gB.addVertice("Carlos");
        gB.addVertice("Beto");
        gB.addVertice("Daniel");
        gB.addVertice("Ana");
        gB.addVertice("Eduardo");
        gB.addVertice("Felipe");

        gB.addAresta("Carlos", "Daniel", 0);
        gB.addAresta("Carlos", "Eduardo", 0);
        gB.addAresta("Beto", "Ana", 0);
        gB.addAresta("Beto", "Eduardo", 0);
        gB.addAresta("Daniel", "Felipe", 0);
        gB.addAresta("Ana", "Felipe", 0);
        gB.addAresta("Eduardo", "Felipe", 0);

        gB.mostrarGrafo();

        gB.removerAresta("Carlos", "Daniel");
        gB.mostrarGrafo();

        gB.removerVertice("Eduardo"); 

        gB.removerAresta("Carlos", "Eduardo");
        gB.removerAresta("Beto", "Eduardo");
        gB.removerAresta("Eduardo", "Felipe");
        gB.removerVertice("Eduardo");

        gB.mostrarGrafo();
            
    }
}
