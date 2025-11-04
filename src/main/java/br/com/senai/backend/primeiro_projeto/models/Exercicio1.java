package br.com.senai.backend.primeiro_projeto.models;

import java.util.Scanner;

public class Exercicio1 {
  //Definiçaõ de atributos
  private String nome;
  private String sobrenome;

  //criaçao da instancia/objeto do scanner
  Scanner sc = new Scanner(System.in);
  
  //criaçao de metodo mensagem sem retorno
public void mensagem(){
    System.out.println("Digite seu nome");
    nome = sc.next();
    System.out.println("Digite seu sobrenome");
    sobrenome = sc.next();
    sc.close();
    System.out.println("Ola,"+nome+" "+sobrenome+", bem vindo(a) ao mundo da programacão");
}
}
