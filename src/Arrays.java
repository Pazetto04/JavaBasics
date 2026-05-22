import java.util.Scanner;

public class Arrays {

    public static void Example01(){

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Imprimindo o Array: "); //Imprimindo Arrays

        for (int x = 0; x < numbers.length; x++){
            System.out.println("Valor da posição: " + x);
            System.out.println("Valor dentro do Array: " + numbers[x]);
            System.out.println("-------------------------------------");
        }

    }
    public static void Example02(){

        int[] age = new int[3]; //Define o tamanho do array

        age[0] = 20; //Array definido manualmente no código

        age[1] = 18;

        age[2] = 23;

        System.out.println("Aqui os valores do vetor foram preenchidos manualmente no código: ");

        for(int x = 0; x < age.length; x++){
            System.out.println("Valor da posição: " + x);
            System.out.println("valor da idade contida no array: " + age[x]);
            System.out.println("--------------------------------------------");
        }
    }
    public static void Example03(){ //Soma dos valores em um vetor
        int [] values = {10, 20, 30};
        int total = 0;

        for (int x = 0; x < values.length; x++) {
            total = total + values[x];
        }

        System.out.println("A soma dos valores do vetor são: " + total);
    }

    public static void Example04(){

        int[] values = {50, 20, 10, 51, 80, 79, 10, 90, 80, 70};
        int check = values[0]; // Check é o primeiro valor para que ele seja comparado com o segundo valor em diante.

        for (int x = 1; x < values.length; x++){
            if (values[x] > check){ //Verifica se o valor da posição do array é maior que o último maior valor registrado em "Check"
                check = values[x]; //Caso sim, muda o valor de "Check" para o valor da posição do Array verificada.
            }
        }
        System.out.println("O maior valor do vetor é: " + check);
    }

    public static void Example05(){

        int[] original = {10, 100, 20, 121, 500, 87, 141};

        int[] copy = new int [7]; //Vetor vazio

        for(int x = 0; x < original.length; x++){

            copy[x] = original[x];
        }

        System.out.println("Imprimindo Array copy");
        for(int x = 0; x < original.length; x++){

            System.out.println(copy[x]);
        }
    }

    public static void Example06(){

        int[] array = {1, 7, 4, 5, 4, 3, 2, 5, 7, 3, 80, 7, 77, 700, 230};

        int counter = 0;

        for (int valor : array){ //Percorre o array
            if (valor == 7){ //Se valor assumir o valor 7, o contador soma 1
                counter ++;
            }
        }
        System.out.println("O número 7 aparece " + counter + " vezes no array"); //Resultado
    }

    public static void Example07(){
        int[] array1 = {1, 3, 5, 7, 9};

        int[] array2 = {2, 4, 6, 8, 10};

        int[] add = new int [5];

        for (int i = 0; i < 5; i++){

            add[i] = array1[i] + array2[i];

        }

        for (int valor : add){

            System.out.println(valor);

        }
    }

    public static void exercise01(){

        int[] array = {20, 10, 12, 18, 21};

        for (int i = 0; i < array.length; i ++){

            System.out.println("Valor da posição " + i + " do array: " + array[i]);

        }
    }

    public static void exercise02(){

        Scanner input = new Scanner(System.in);

        int[] array = new int [5];

        for (int i = 0; i<array.length; i ++){
            System.out.println("Insira o valor da posição " +  i + " do Array: ");
            array[i] = input.nextInt();
            input.nextLine();

        }
        System.out.println("Array do usuário: ");
        for (int x : array){
            System.out.print(x + ", ");
        }
    }

    public static void exercise03(){
        int[] array = {3 ,50 ,88 , 20, 21, 90};

        int[] arrayReverse = new int[6];

        int register = 5;

        for (int x = 0; x <  array.length; x ++ ){

            arrayReverse[register] = array[x];

            register --;

        }
        System.out.println("Array invertido: ");
        for (int y : arrayReverse) {
            System.out.print(y + " ");
        }
        //Fazendo sem criar um vetor, usando apenas a ordem inversa:

        System.out.println("Imprimindo em ordem inversa apenas, sem vetor novo");
        for (int x = array.length -1; x >=0; x--){
            System.out.print(x + " ");
        }
    }
    public static void exercise04(){
        int[] array = new int[5];
        int result = 0;
        int finalresult = 0;
        Scanner input = new Scanner(System.in);
        for (int x = 0; x < array.length; x ++){

            System.out.println("Insira o valor da posição " + x );
            array[x] = input.nextInt();
            input.nextLine();
            result = result + array[x];
        }

        System.out.println("Valores do Array: ");
        for (int x: array){
            System.out.print(x + " ");
        }
        System.out.println();
        System.out.println("Média dos valores: ");
        finalresult = result / array.length;
        System.out.println(finalresult);

    }
    public static void exercise05(){
        int[] array = new int[5];

        Scanner input = new Scanner(System.in);
        System.out.println("Insira um valor para multiplicar seu futuro Array: ");
        int multiplier = input.nextInt();
        input.nextLine();

        for (int x = 0; x < array.length; x ++){
            System.out.println("Insira o valor da posição " + x + ": ");
            array[x] = input.nextInt();
            input.nextLine();
            array[x] = array[x] * multiplier;
        }
        System.out.println("Vetor multiplicado por " + multiplier);
        for (int x : array){
            System.out.print(x + " ");
        }
    }
    public static void main(String[] args) {
        exercise05();
    }
}
