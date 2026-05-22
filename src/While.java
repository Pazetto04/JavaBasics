import java.util.Scanner;

public class While {

    public static void counter1to5(){
        System.out.println("Contador de 1 até 5");
        int counter = 0;

        while(counter <= 5){

            System.out.println("Contador: " + counter);
            counter ++;

        }
    }

    public static void valor1to50(){
        int sum = 0;
        int counter = 0;

        System.out.println("------------------------------");

        System.out.println("Soma dos valores de 0 a 10");
        while(counter <= 10){

            sum = counter + sum;
            counter ++;
        }
        System.out.println(sum);
    }

    public static void countTo100(){
        int counter = 0;
        System.out.println("------------------------------");

        System.out.println("Valores de 1 a 100");

        while(counter <= 100){
            System.out.print(counter + ", ");
            counter ++;
        }
    }
    public static void pair0to50(){
        int counter = 0;
        System.out.println("-------------------------------");
        System.out.println("Par de 0 a 50");

        while(counter <= 50){

            if (counter % 2 == 0){

                System.out.print(counter + ", ");
            }
            counter++;

        }
    }
    public static void exitOnZero(){
        Scanner input = new Scanner(System.in); //Inicialização de Scanner
        System.out.println("Insira um valor diferente de Zero");
        int option = input.nextInt();
        input.nextLine(); //Limpa buffer do Scanner

        while (option != 0){ //Enquanto o input for diferente de 0, o código funciona normalmente.
            System.out.println("Opção: " + option);
            System.out.println("Próximo valor: ");
            option = input.nextInt();//Atualiza 'option' usando 'input'
        }if (option < 0){
            System.out.println("Finalizando programa");
        }
    }
    public static void exitOnNegative(){
        Scanner input = new Scanner(System.in);
        System.out.println("Insira um valor maior ou igual à zero");
        int option = input.nextInt();
        input.nextLine(); //Limpa buffer

        while (option >= 0){
            System.out.println("Opção: " + option);
            System.out.println("Próximo valor: ");
            option = input.nextInt();//Aguarda a entrada e atualiza 'option' usando 'input'
        } if (option < 0){
            System.out.println("Finalizando programa");
        }
    input.close();
    }
    public static void averageUntilNegative(){
        double media = 0;
        int divCount = 0;
        double soma = 0;
        Scanner input = new Scanner(System.in);
        System.out.println("Digite 1 para iniciar o programa e -1 para finalizar");
        int option = input.nextInt();
        input.nextLine();//Limpa buffer

        while (option != -1){
            System.out.println("Insira um valor: ");
            double x = input.nextDouble();
            divCount ++;
            soma = soma + x;
            input.nextLine();
            System.out.println("Deseja prosseguir? (1 - Sim | -1 - Não");
            option = input.nextInt();
            input.nextLine();//limpa buffer
        } if (option == -1){
            media = soma / divCount;
            System.out.println("Soma dos valores inseridos: " + soma);
            System.out.println("Média Aritmética dos valores inseridos: " + media);
        }
    }
    public static void posCount(){
        int posCounter = 0;
        Scanner input = new Scanner(System.in);
        System.out.println("Digite 1 para iniciar o programa e -1 para encerrar");
        int option = input.nextInt();
        input.nextLine(); //Limpa Buffer Input

        while (option != -1){
            System.out.println("Insira um valor: ");
            double x = input.nextInt();
            if (x > 1) {
                posCounter ++;
            }
            input.nextLine(); //Limpa Buffer Value
            System.out.println("Deseja continuar? (1 - sim | -1 - Não");
            option = input.nextInt();
            input.nextLine();
        } if (option == -1){
            System.out.println("Valores positivos contados: " + posCounter);
            System.out.println("Encerrando Programa");
        }
    }

    public static void correctPassword(){
        Scanner password = new Scanner(System.in);
        String passwordUser = "Hunterzin1919";
        System.out.println("Insira sua Senha: ");
        String passwordInput = password.nextLine();
        while(!passwordInput.equals(passwordUser)){
            System.out.println("Senha Incorreta! Tente novamente");
            System.out.println("Insira a senha: ");
            passwordInput = password.nextLine();
        } if (passwordInput.equals(passwordUser)){
            System.out.println("Você está logado!");
        }
    }

    public static void multiplicationTable(){

        Scanner input = new Scanner(System.in);
        int y = 0;
        int option = 1;
        while (option == 1) {
            System.out.println("Insira um valor para gerar a tabuada: ");
            int x = input.nextInt();
            while (y <= 10) {
                int result = x * y;
                System.out.println(x + " x " + y + " = " + result);
                y ++;
            }
            y = 0;
            input.nextLine();
            System.out.println("Deseja mais alguma tabuada? 1 - Sim | -1 - Não");
            option = input.nextInt();

        }if (option != 1){
            System.out.println("Encerrando Sistema");
        }

    }

    public static void fatorial(){
        Scanner input = new Scanner(System.in);
        int option = 1;

        while (option == 1) {
            System.out.println("Qual fatorial de qual número deseja ver? ");
            int y = input.nextInt();
            int csnValor = y;
            int ftr = y - 1;
            int result = 0;
            while (ftr >= 1) {
                result = y * ftr;
                y = result;
                ftr--;
            }
            if (ftr < 1) {
                input.nextLine();
                System.out.println(csnValor + "! = " + result);
                System.out.println("Deseja mais algum fatorial? 1 - Sim | -1 - Não");
                option = input.nextInt();
                input.nextLine();
            }
        } if (option == -1){
            System.out.println("Encerrando sistema");
        }else {
            System.out.println("Insira um valor válido, encerrando sistema. ");
        }
    }
    public static void compareNmbr(){
        Scanner input = new Scanner(System.in);
        System.out.println("Deseja iniciar o sistema?  1 - Sim | -1 - Não");
        int option = input.nextInt();
        input.nextLine();
        while (option == 1){
            System.out.println("Insira o primeiro valor: ");
            int x = input.nextInt();
            input.nextLine();
            System.out.println("Insira o segundo valor: ");
            int y = input.nextInt();
            input.nextLine();
            if(x > y){
                System.out.println( x + " é maior que " + y );
                System.out.println("Deseja continuar o programa? 1 - Sim | -1 - Não ");
                option = input.nextInt();
                input.nextLine();
            } else if ( x < y ) {
                System.out.println( x + " é menor que " + y );
                System.out.println("Deseja continuar o programa? 1 - Sim | -1 - Não ");
                option = input.nextInt();
                input.nextLine();
            } else {
                System.out.println("Os valores são iguais.");
                System.out.println("Deseja continuar o programa? 1 - Sim | -1 - Não ");
                option = input.nextInt();
                input.nextLine();
            }
        } if( option !=1 ) {
            System.out.println("Encerrando programa");
        }
    }
    public static void main(String[] args) {

        compareNmbr();

    }
}
