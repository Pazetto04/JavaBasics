import java.util.Scanner;

public class ExerciciosIf {
    //Exercício 1
    public static void exercicio1(){ //número positivo e negativo

        Scanner input = new Scanner(System.in);
        System.out.println("Insira um valor: ");
        int num = input.nextInt();

        if (num >= 0){
            System.out.println("O valor é positivo");
        } else {
            System.out.println("O valor é negativo");
        }

        input.close();

    }

    //Exercício 2
    public static void exercicio2(){ //número par

        Scanner input = new Scanner(System.in);
        System.out.println("Digite um valor inteiro");
        int num = input.nextInt();

        if (num % 2 == 0){
            System.out.println("O número é par");
        } else {
            System.out.println("O número é ímpar");
        }
        input.close();

    }


    //Exercício 3
    public static void exercicio3(){ //Comparação de número
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o primeiro número: ");
        int x = input.nextInt();

        input.nextLine(); //Limpa o buffer

        System.out.println("Digite o segundo número: ");
        int y = input.nextInt();

        if(x > y){

            System.out.println(x + " é maior que " + y);

        } else if (x == y) {

            System.out.println(x + " é igual à " + y);

        } else {

            System.out.println(x + " é menor que " + y);

        }
        input.close();
    }


    //Exercício 4
    public static void exercicio4(){ //Numero pertencente ao intervalo

        Scanner input = new Scanner(System.in);
        System.out.println("Informe um valor: ");
        int num = input.nextInt();

        input.nextLine();

        if (num >= 10 && num<=100){
            System.out.println(num + " pertence ao intervalo");
        } else {
            System.out.println(num + " não pertence ao intervalo");
        }

        input.close();
    }

    //Exercício 5
    public static void exercicio5() {

        Scanner input = new Scanner(System.in);
        System.out.println("Escolha um valor: ");
        int num = input.nextInt();

        input.nextLine();

        if(num % 5 == 0 && num % 3 == 0){

            System.out.println("O valor " + num + " é múltiplo de 3 e 5");

        } else {

            System.out.println("O valor " + num + " não atente a condição de ser múltiplo de 3 e de 5 simultaneamente");

        }

        input.close();
    }

    //Exercício 6
    public static void exercicio6(){
        Scanner input = new Scanner(System.in);
        System.out.println("Escolha um valor: ");
        int num = input.nextInt();

        input.nextLine();

        if(num > 0){

            System.out.println("O valor é positivo");

        }else if(num < 0 ){

            System.out.println("O valor é negativo");

        } else {

            System.out.println("O valor é nulo");

        }
        input.close();
    }

    //Exercício 7
    public static void exercicio7(){ //Ano bissexto

        Scanner input = new Scanner(System.in);
        System.out.println("Insira um ano: ");
        int year = input.nextInt();
        int x = 0;

        input.nextLine();

        if(year % 400 == 0 && year % 100 == 0){
            System.out.println("É bissexto");
        } else if (year % 4 == 0 && year % 100 != 0) {

            System.out.println("É bissexto");

        }else{
            System.out.println("Não é bissexto");
        }
        input.close();
    }

    //Exercício 8
    public static void exercicio8(){ //Media de duas notas

        Scanner input = new Scanner(System.in);
        System.out.println("Insira a primeira nota");
        double n1 = input.nextDouble();

        input.nextLine();
        System.out.println("Insira a segunda nota");
        double n2 = input.nextDouble();
        input.nextLine();

        double media = (n1 + n2) / 2;

        if (media >= 7){

            System.out.println("Aluno aprovado");
            System.out.println("Média: " + media);
        } else if (media >= 6) {

            System.out.println("Aluno em recuperação");
            System.out.println("Média: " + media);

        }else{
            System.out.println("Aluno reprovado");
            System.out.println("Média: " + media);
        }

        input.close();

    }

    //Exercício 9
    public static void exercicio9(){ //Consoante ou vogal

        Scanner input = new Scanner(System.in);
        System.out.println("Digite uma letra: ");
        String letter = input.nextLine().toUpperCase();

        if(letter.equals("A") || letter.equals("E") || letter.equals("I") || letter.equals("O") || letter.equals("U")){
            System.out.println("É vogal");
        } else {
            System.out.println("É consoante");
        }
        input.close();
    }
    public static void main(String[] args) {
        //Exercícios vão do 1 até 9
    exercicio9(); //<- troque o número para escolher qual exercício será executado :D
    }
}
