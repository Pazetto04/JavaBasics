
import java.util.Scanner;

import java.util.Arrays;

import java.util.List;

public class For {


    public static void countTo10(){

        for(int i = 0; i <= 10; i++){
            System.out.print(i + " ");
        }
    }

    public static void count10to1(){

        for (int i = 10; i>=0; i--){
            System.out.print(i + " ");
        }
         
    }

    public static void arrayLetters(){
        List<String> list = Arrays.asList("A", "B", "C", "D", "E");

        for (String item : list){
            System.out.print(item + " ");

            if (item.matches("D")){

                break;
            }
        }
    }

    public static void userNumberCount(){

        Scanner input = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int userChoice = input.nextInt();

        for (int i = 0; i <= userChoice; i++){
            if (i % 2 ==0){
                System.out.print(i + " é par | ");
            }else {
                System.out.print(i + " é ímpar | ");
            }
        }
    }

    public static void Oneto99() {

        for (int x = 1; x <= 99; x +=2) {

        System.out.print(x + ", ");

        }
    }

    public static void multiplesOf3(){

        for (int x = 1; x <= 100; x++){
            if (x % 3 == 0){
                System.out.print(x + ", ");
            }
        }
    }

    public static void oneTo20andSquare(){

        for (int x = 1; x<= 20; x++){

            int square = x * x;
            System.out.println("Valor: 1 | Quadrado de " + x + " = " + square);
        }
    }

    public static void add10Numbers(){
        Scanner input = new Scanner(System.in);
        int soma = 0;
        for (int counter = 1; counter <= 10; counter ++){
            System.out.println("Insira um valor: ");
            int userChoice = input.nextInt();
            soma = userChoice + soma;
            if (counter == 10){
                int average = soma / counter;
                System.out.println("A soma dos valores é: " + soma);
                System.out.println("A média dos valores é: " + average);
            }
            input.nextLine();
        }
    }

    public static void fourLetterWords(){

        Scanner input = new Scanner(System.in);
        System.out.println("Digite palavras separadas por vírgula: ");

        String writtenLine = input.nextLine();
        List<String> words = Arrays.asList(writtenLine.split(","));

        for (String word : words){ //O loop FOR percorre o array e atribuindo o valor 'word' ao valor de cada posição do Array

            word = word.trim(); //Trim remove espaços que possam haver na palavra e afetem a contagem de letras

            if (word.length() > 4){
                System.out.println(word);
            }
        }
    }
    public static void main(String[] args) {

        fourLetterWords();

    }
}
