import java.util.Scanner;

public class DoWhile {


    public static void countToOneHundred(){
        int counter = 0;

        do {
            System.out.println("Contador: " + counter);
            counter ++;

        } while(counter <= 100);
    }
    public static void pairUntill50(){
        int counter = 0;
        do {
            if(counter % 2 == 0) {
                System.out.println("Valor par: " + counter);
                counter ++;
            }else{
                counter ++;
            }
        }while(counter <=50);
    }

    public static void numberInputUntill0(){
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um valor qualquer. O programa encerra ao digitar '0': ");
        int x = input.nextInt();
        do {
            System.out.println(x);
            input.nextLine();
            System.out.println("Insira um novo valor: ");
            x = input.nextInt();
        }while (x != 0);
        if (x == 0){
            System.out.println("Encerrando programa");
        }
    }
    public static void numberInputUntillNegative(){
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um valor qualquer. O programa encerra ao digitar um valor negativo: ");
        int x = input.nextInt();
        do {
            System.out.println(x);
            input.nextLine();
            System.out.println("Insira um novo valor: ");
            x = input.nextInt();
        }while (x >= 0);
        if (x < 0){
            System.out.println("Encerrando programa");
        }
    }
    public static void averageUntilLNegative(){
        Scanner input = new Scanner(System.in);
        int control = 0;
        int x = 0;
        int count = 0;
        int valor = x;
        int restult = 0;
        do {
            System.out.println("Insira um valor: ");
            x = input.nextInt();
            valor = valor + x;
            count ++;
            System.out.println("Deseja prosseguir? 1 Sim | -1 Não ");
            input.nextLine();
            control = input.nextInt();
            input.nextLine();
        }while (control != -1);
        if (control == -1){
            restult = valor / count;
            System.out.println(count);
            System.out.println(valor);
            System.out.println("Média: " + restult);
            System.out.println("Encerrando programa");
        }
    }
    public static void countPositiveUntill0(){
        Scanner input = new Scanner(System.in);
        int counterPos = 0;
        int userChoice = -1;
        System.out.println("Insira o primeiro valor: ");
        do {
            userChoice = input.nextInt();
            if (userChoice > 0){
                counterPos ++;
                System.out.println("Valor positivo, contabilizando...");
                input.nextLine();
            } else if (userChoice < 0) {
                System.out.println("Valor negativo, não contabilizado");
                input.nextLine();
            }
        }while(userChoice != 0);
        if (userChoice == 0){
            System.out.println("Encenrrando programa");
            System.out.println("Números positivos contabilizados: " + counterPos);
        }

    }
    public static void passwordSystem(){
        Scanner input = new Scanner(System.in);
        String correctPassword = "HydeLinda2024";
        String userInput = "";

        do {
            System.out.println("Insira a senha: ");
            userInput = input.nextLine();
            if (userInput.equals(correctPassword)){
                System.out.println("Senha correta, logando ao sistema");
            }else {
                System.out.println("Senha incorreta, tente novamente");
            }
        }while(!userInput.equals(correctPassword));
    }

    public static void multiTable(){
        Scanner input = new Scanner(System.in);
        System.out.println("Insira um valor para visualizar sua tabuada: ");
        int userChoice = input.nextInt();
        int counter = 0;
        do {
            int result = userChoice * counter;
            System.out.println(counter + " x " + userChoice + " = " + result);
            counter ++;
        } while(counter <= 10);
    }
    public static void main(String[] args) {

        multiTable();

    }
}
