package app;

import java.util.Scanner;

import model.Pessoa;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a quantidade de pessoas:");
        int qtdPessoas = sc.nextInt();

        Pessoa[] p1 = new Pessoa[qtdPessoas];

        // Entrada de dados
        for (int i = 0; i < p1.length; i++) {
            sc.nextLine();
            System.out.println("Digite o nome da pessoa " + (i+1));
            String nome = sc.nextLine();

            System.out.println("Digite a idade da pessoa " + (i+1));
            int idade = sc.nextInt();

            System.out.println("Digite a altura da pessoa " + (i+1));
            double altura = sc.nextDouble();

            p1[i] = new Pessoa(nome, idade, altura);
        }

        double soma = 0;

        //Capturar todas as alturas
        for (Pessoa pessoa : p1) {
            soma += pessoa.getAltura();
        }

        System.out.println("Altura media: " + soma / p1.length);

        //Informar todas as pessoas abaixo de 16 anos
        for (Pessoa pessoa : p1) {
            if(pessoa.getIdade() < 16){
                System.out.println(pessoa.getNome());
            }
        }

    }
}
