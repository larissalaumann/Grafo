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
        Grafo grafoA = new Grafo(true, true);
        grafoA.addVertice("A");
        grafoA.addVertice("B");
        grafoA.addVertice("C");
        grafoA.addVertice("D");

        grafoA.addAresta("A", "B", 5);
        grafoA.addAresta("B", "C", 2);
        grafoA.addAresta("A", "D", 7);

        grafoA.mostrarGrafo();

        grafoA.removerVertice("B"); 

        grafoA.removerAresta("A", "B");
        grafoA.removerVertice("B"); 

        grafoA.removerAresta("B", "C");
        grafoA.removerVertice("B"); 

        grafoA.mostrarGrafo();System.out.println("\nGrafo (B) Não Direcionado e Não Ponderado");
        
        Grafo grafoB = new Grafo(false, false);
        grafoB.addVertice("Carlos");
        grafoB.addVertice("Beto");
        grafoB.addVertice("Daniel");
        grafoB.addVertice("Ana");
        grafoB.addVertice("Eduardo");
        grafoB.addVertice("Felipe");

        grafoB.addAresta("Carlos", "Daniel", 0);
        grafoB.addAresta("Carlos", "Eduardo", 0);
        grafoB.addAresta("Beto", "Ana", 0);
        grafoB.addAresta("Beto", "Eduardo", 0);
        grafoB.addAresta("Daniel", "Felipe", 0);
        grafoB.addAresta("Ana", "Felipe", 0);
        grafoB.addAresta("Eduardo", "Felipe", 0);

        grafoB.mostrarGrafo();

        grafoB.removerAresta("Carlos", "Daniel");
        grafoB.mostrarGrafo();

        grafoB.removerVertice("Eduardo"); 

        grafoB.removerAresta("Carlos", "Eduardo");
        grafoB.removerAresta("Beto", "Eduardo");
        grafoB.removerAresta("Eduardo", "Felipe");
        grafoB.removerVertice("Eduardo");

        grafoB.mostrarGrafo();
            
        grafoA.mostrarMatrizAdjacente();
        grafoA.mostrarListaAdjacente();
    }
        
}    

