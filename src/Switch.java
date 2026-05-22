import java.util.Locale;
import java.util.Scanner;



public class Switch {

    public static void switchRifles(){
    Scanner input = new Scanner(System.in);
        System.out.println("Opções de rifle:");
        System.out.println("1 - AR-15");
        System.out.println("2 - SCAR-L");
        System.out.println("3 - MCX Spear");
        System.out.println("Escolha o número do seu equipamento:");
        int option = input.nextInt();

        switch (option){

            case 1 :
                System.out.println("Seu equipamento escolhido é o AR-15");

                break;

            case 2 :
                System.out.println("Seu equipamento escolhido é o SCAR-H");

                break;

            case 3 :
                System.out.println("Seu equipamento escolhido é o MCX Spear");

                break;

            default:
                System.out.println("Opção inválida");
        }
        input.close();
    }
    public static void switchWeekDays(){
        Scanner input = new Scanner(System.in);
        System.out.println("Escolha o dia da semana");
        System.out.println("1 - Domingo");
        System.out.println("2 - Segunda-Feira");
        System.out.println("3 - Terça-Feira");
        System.out.println("4 - Quarta-Feira");
        System.out.println("5 - Quinta-Feira");
        System.out.println("6 - Sexta-Feira");
        System.out.println("7 - Sábado");
        System.out.println("---------------------------------------------");
        System.out.println("Digite o número inerente ao dia da semana:");
        int option = input.nextInt();

        switch (option){

            case 1 :
                System.out.println("Dia escolhido: Domingo");

                break;
            case 2 :
                System.out.println("Dia escolhido: Segunda-Feira");
                break;
            case 3 :
                System.out.println("Dia escolhido: Terça-Feira");
                break;
            case 4 :
                System.out.println("Dia escolhido: Quarta-Feira");
                break;
            case 5 :
                System.out.println("Dia escolhido: Quinta-Feira");
                break;
            case 6 :
                System.out.println("Dia escolhido: Sexta-Feira");
                break;
            case 7 :
                System.out.println("Dia escolhido: Sábado");
                break;

            default:
                System.out.println("Opção inválida cabeça de porongo  >:(");
        }
        input.close();
    }
    public static void switchCalculator(){
        System.out.println("Sistema de calculadora");
        Scanner input = new Scanner(System.in);
        System.out.println("Insira o primeiro valor X: ");
        int x = input.nextInt();

        input.nextLine();

        System.out.println("Insira o segundo valor Y: ");
        int y = input.nextInt();

        input.nextLine();

        System.out.println("Escolha a operação desejada: ");
        System.out.println("1 - Soma (x + y)");
        System.out.println("2 - Subtração (x - y)");
        System.out.println("3 - Multiplicação (x . y)");
        System.out.println("4 - Divisão (x / y)");
        System.out.println("Insira a operação desejada: ");
        int option = input.nextInt();
        int result = 0;

        switch (option){

            case 1:
                System.out.println("Operação escolhida: Soma ");
                result = x + y;
                System.out.println(x + " + " + y +" = " + result);
                break;

            case 2:
                System.out.println("Operação escolhida: Subtração");
                result = x - y;
                System.out.println(x + " - " +  y + " = " + result);
                break;

            case 3:
                System.out.println("Operação escolhida: Multiplicação");
                result = x * y;
                System.out.println(x + " . " +  y + " = " + result);
                break;

            case 4:
                System.out.println("Operação escolhida");
                result = x / y;
                System.out.println(x + " / " +  y + " = " + result);
                break;

            default:
                System.out.println("Insira um valor válido, cabeça de porongo >:(");

        }
        input.close();
    }
    public static void switchVogal(){
        Scanner input = new Scanner(System.in);
        System.out.println("Identificador de vogal ou consoante");
        System.out.println("Digite sua letra: ");
        String option = String.valueOf(input.nextLine().toLowerCase().replaceAll("\\s+","").charAt(0));

        switch (option){

            case "a":
                System.out.println("Vogal: " + option);
                break;

            case "e":
                System.out.println("Vogal: " + option);
                break;

            case "i":
                System.out.println("Vogal: " + option);
                break;

            case "o":
                System.out.println("Vogal: " + option);
                break;

            case "u":
                System.out.println("Vogal: " + option);
                break;

            default:
                System.out.println("Consoante: " + option);
        }
        input.close();
    }
    public static void main(String[] args) {

        switchVogal();
    }
}
