public class Methods {

        public static void welcomePrint(){
            System.out.println("Esta é uma função em java!");
        }
        public static void mathOperations(int x, int y){
            System.out.println("Valores variáveis: X = 6 | Y = 3");
            int result = x + y;
            System.out.println("Soma de x com y: " + result);
            result = x - y;
            System.out.println("Subtração de x por y: " + result);
            result = x / y;
            System.out.println("Divisão de x por y: " + result);
            result = x * y;
            System.out.println("Multiplicação de x por y: " + result);
        }
        public static void sayHelloToUsername(String username){
            System.out.println("Bem-vindo(a) à comunidade " + username + "! É um prazer te ver por aqui!");
        }
        public static boolean isEven(int number){
            return number % 2 == 0;
        }
        public static void numberSquare(int number){
            int result = number * number;
            System.out.println("O quadrado de " + number + " é: " + result);
        }
        public static void divideLine(){
            System.out.println("======== // =======");
        }
        public static void repeatMessage(String mensagem, int repeat) {
            for (int x = 0; x < repeat; x++){
                System.out.println(mensagem);
            }
        }
        public static int absoluteValue(int number){
            if (number < 0){
                return -number;
            }
            return number;
        }
        public static void isMultiple(int x, int y) {
            if (y % x == 0) {
                System.out.println(y + " é múltiplo de " + x);
            }else{
                System.out.println(y + " não é múltiplo de " + x);
            }
        }
        public static char firstLetterofName(String name){
            return name.charAt(0);
        }
        public static void hellowWorldExercise01(){
            System.out.println("Hello World!");
        }
        public static void factorialNumber(int value){
            int result = 1;
            for (int x = 0; x < value; x++){
                result = result * (value - x);
            }
            System.out.println("Fatorial de " + value + " : " + result);
        }
        public static void averageValues(double x, double y){
            System.out.println("Primeiro Valor: " + x);
            System.out.println("Segundo Valor: " + y);
            double averageResult = (x + y) / 2;
            System.out.println("Média: " + averageResult);
        }
        public static boolean ageAbove18(int myAge){

            return myAge >= 18;

        }
        public static void biggerValue(int x, int y){
            if (x > y){
                System.out.println(x + " é maior que " + y);
            }else if (x == y){
                System.out.println(y + " é igual à " + x);
            }else{
                System.out.println(y + " é maior que " + x);
            }
        }
        public static int stringSize(String string){
            int stringSize = string.length();
            return stringSize;
        }
        public static String reversedString(String originalString){
            String reversedString = "";
            for (int x = originalString.length() - 1; x >= 0 ; x--){
                reversedString += originalString.charAt(x);
            }
            return reversedString;
        }
        public static int vogalsCounter(String word){
            int counter = 0;
            word = word.toLowerCase();
            for (char x : word.toCharArray()){
                if ("aeiou".indexOf(x) != -1){
                    counter ++;
                }
            }
            return counter;
        }
        public static void numbers1toN(int input){
            for(int x = 1; x <= input; x++){
                System.out.print(x + " ");
            }

        }


        public static void main(String[] args) {
            welcomePrint();
            divideLine();
            mathOperations(6,3);
            divideLine();
            sayHelloToUsername("Hunter");
            divideLine();
            int numberTest = 15;
            boolean resutEven = isEven(numberTest);
            System.out.println("O número " + numberTest + " é par? " + resutEven);
            divideLine();
            numberSquare(5);
            divideLine();
            repeatMessage("Don't you like the taste of FREEDOM!!!",4);
            divideLine();
            int negativeNumber = -20;
            System.out.println("O valor absolute de " + negativeNumber + " é: " + absoluteValue(negativeNumber));
            divideLine();
            isMultiple(5, 15);
            divideLine();
            String Username = "Hunter";
            System.out.println("A primeira letra do nome " + Username + " é " + firstLetterofName(Username));
            //================================// EXERCÍCIOS //================================//
            divideLine();
            hellowWorldExercise01();
            divideLine();
            factorialNumber(5);
            divideLine();
            averageValues(5,6);
            divideLine();
            System.out.println(ageAbove18(20));
            divideLine();
            biggerValue(5,6);
            System.out.println("O tamanho da string é: " + stringSize("O carro foi comprado"));
            System.out.println("A palavra 'Viatura' invertida é: " + reversedString("Viatura"));
            System.out.println("Vogais na palavra 'Carro': " + vogalsCounter("Carro"));
            numbers1toN(10);
        }
    }

