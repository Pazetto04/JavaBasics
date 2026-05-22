import java.util.Scanner;

public class Revisao {

    public static void untillSeven(){
        int counter = 0;
        for(int x = 1; x <= 100; x++){
           if (x % 7 == 0){
               counter ++;
           }
            if(counter == 3){
                System.out.println("O valor é: " + x);
                break;
            }
        }
    }

    public static void notPrintOdd(){
        for (int x = 1; x <=20; x ++){

            if(x % 2 != 0) {

                continue;
            }

            System.out.println(x);
        }
    }

    public static void printUntilLess1(){
        Scanner input = new Scanner(System.in);
        int userChoice = 0;
        do {
            System.out.println("Insira um valor. O programa encerra ao digitar -1");
            userChoice = input.nextInt();
            System.out.println("Entrada detectada");
            if (userChoice != -1){
                System.out.println(userChoice);
                input.nextLine();
            }else{
                System.out.println("Encerrando programa");
            }


        }while(userChoice != -1);
    }
    public static void plusUntillNegative(){
        int userChoice = 0;
        int add = 0;
        Scanner input = new Scanner(System.in);
        while (userChoice >= 0){
            System.out.println("Adicione um valor para ser somado: ");
            System.out.println("(O programa encerra ao digitar -1)");
            userChoice = input.nextInt();
            if (userChoice >=0){
                add = add + userChoice;
                System.out.println("A soma até o momento é: " + add);
                input.nextLine();
            }else{
                System.out.println("A soma total dos valores é: " + add);
                System.out.println("Encerrando o programa");
            }
        }
    }

    public static void ignoreUserInformedNumber(){
        Scanner input = new Scanner(System.in);
        int userChoice = 0;
        System.out.println("Digite um valor de 1 a 10");
        userChoice = input.nextInt();
        input.nextLine();
        int counter = 1;
        if (userChoice < 1 || userChoice > 10){
            System.out.println("Insira um valor válido");
            System.exit(0);
        }
       while (counter <= 10){
           if (userChoice == counter){

               System.out.print("[Ignoring this value], ");

           }else {
               System.out.print(counter + ", ");
           }
           counter ++;
       }
    }

    public static void main(String[] args) {
        ignoreUserInformedNumber();
    }
}
