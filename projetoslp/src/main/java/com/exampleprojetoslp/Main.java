package com.exampleprojetoslp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Informe o número");
            int num1= ler.nextInt();
            System.out.println("Informe o número");
            int num2= ler.nextInt();
    
            System.out.println("1=adição");
            System.out.println("2=multiplicação");
            System.out.println("3=subtração");
            System.out.println("4=divisão");
            System.out.println("5=Sair");
            int op= ler.nextInt();
    
            if (op==1){
                System.out.println("O resultado é: "+soma(num1, num2));
            }else if(op==2) {
                System.out.println("O resultado é: "+multiplicacao(num1, num2));
            }else if(op==3) {
                System.out.println("O resultado é: "+subtracao(num1, num2));
            }else if(op==4) {
                System.out.println("O resultado é: "+divisao(num1, num2));
            }else if(op==5) {
                System.out.println("Saindo da Calculadora");
            }



        }
            public static int soma(int num1, int num2) {
                return num1+num2;
        }
            public static int multiplicacao(int num1, int num2){
                return num1*num2;
        }   
            public static int subtracao(int num1, int num2){
            return num1-num2;
        }
            public static int divisao(int num1, int num2){
            return num1/num2;
        }

    }