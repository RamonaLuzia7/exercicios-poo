package br.com.senai.backend.primeiro_projeto.models;

import java.util.Scanner;

public class Exercicios2 {
    private int idade;
    private int idade1;
    private int idade2;
    private int idade3;
    private int idade4;
    private int idade5;
    private int soma;
   
    Scanner sc = new Scanner(System.in);

    public void somaidades(){
    System.out.println("Digite a idade do colega 1: ");
    idade1 = sc.nextInt();
    System.out.println("Digite a idade do colega 2 :");
    idade2 = sc.nextInt();
    
    System.out.println("Digite a idade do colega 3 :");
    idade3 = sc.nextInt();  
    System.out.println("Digite a idade do colega 4 :");
    idade4 = sc.nextInt();
    System.out.println("Digite a idade do colega 5 :");
    idade5 = sc.nextInt();
    sc.close();

    soma = idade + idade1 + idade2 + idade3 + idade4 + idade5;

    System.out.println("O tempo de vida seu e dos seus colega é  "+soma);
    }
}
