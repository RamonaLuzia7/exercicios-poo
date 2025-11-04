package br.com.senai.backend.primeiro_projeto.models;
import java.util.Scanner;


public class Exercicio3 { 
     
     private double num1;
     private double num2;
     private double soma; 
     private double sub; 
     private double mult;
     private double div;
        
        Scanner sc = new Scanner(System.in);  //metodo de leitura                
        public void soma(){
            System.out.println("Digite primeiro número :"); //método de escanear
            num1 = sc.nextDouble();
            System.out.println("Digite segundo número :");
            num2 = sc.nextDouble();
            soma = num1 + num2;
            sub = num1 - num2;
            mult = num1 * num2;
            div = num1 / num2;
            System.out.println("O resultado é: ");
            System.out.println("\n= resultado");
            System.out.println("Soma: " + soma);
            System.out.println("Subtração: " + sub);
            System.out.println("Multiplicação: " + mult);
            System.out.println("Divisão: " + div);
          }
        }