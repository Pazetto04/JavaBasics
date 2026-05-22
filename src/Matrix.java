import java.util.Scanner;

public class Matrix {

    public static void Example01(){
        int [][] matrix ={
                {1, 2, 3},
                {4, 5 , 6},
                {7, 8, 9}
        };

        System.out.println("Imprimindo matriz 3x3: ");

        for (int x = 0; x < 3; x ++){
            for (int y = 0; y < 3; y ++){
                System.out.print(matrix [x][y] + " ");
            }
            System.out.println();
        }
        System.out.println("-----------------------------------------------------");
        int [][] matrix2 = new int[2][3];

        matrix2[0][0] = 10;
        matrix2[0][1] = 20;
        matrix2[0][2] = 30;

        matrix2[1][0] = 40;
        matrix2[1][1] = 50;
        matrix2[1][2] = 60;

        System.out.println("Matriz personalizada: ");

        for (int x = 0; x < 2; x ++){
            for (int y = 0; y < 3; y ++){
                System.out.print(matrix2 [x][y] + " ");
            }
            System.out.println();
        }

        System.out.println("-----------------------------------------------------");

        int[][] matrix3 = {
                {1, 2},
                {3, 4}
        };
        int result = 0;

        for (int x = 0; x < matrix3.length; x ++){
            for (int y = 0; y < matrix3.length; y ++){
                result = result + matrix3[x][y];
            }
        }
        System.out.println("Resultado da soma dos valores da matriz: " + result);

        System.out.println("-----------------------------------------------------");

        int [] [] matrix5 = {
                {10, 8, 9},
                {29, 2, 100}
        };

        int highest = matrix5[0][0];

        for (int x = 0; x < matrix5.length; x++){
            for (int y = 0; y < matrix5[x].length; y++){
                if (matrix5[x][y] > highest){
                    highest = matrix5[x][y];
                }
            }
        }
        System.out.println("O maior valor da matriz: " + highest);

        System.out.println("-----------------------------------------------------");

        int [] [] matrix4 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("Diagonal principal: ");

        for (int x = 0; x < matrix4.length; x++){
            System.out.println(matrix4[x][x]);
        }
    }

    public static void creatingMatrix3x3(){
        int[][] matrix = {
                {1, 4, 7},
                {2, 5, 8},
                {9, 45, 2}
        };
        System.out.println("Matriz 3x3: ");
        for (int x = 0; x < matrix.length; x++){
            for (int y = 0; y< matrix.length;y++){
                System.out.print(matrix[x][y] + " ");
            }
            System.out.println();
        }
    }

    public static void userMatrix(){
        int[][] matrix = new int[2][2];
        Scanner input = new Scanner(System.in);

        for (int x = 0; x < matrix.length; x++){
            for (int y = 0; y < matrix.length; y++){
                System.out.println("Insira o valor da linha " + x + " e da coluna " + y + " : ");
                matrix [x][y] = input.nextInt();
            }
        }
        System.out.println("Sua matriz: ");

        for (int x = 0; x < matrix.length; x++){
            for (int y = 0; y < matrix.length; y++) {
                System.out.print(matrix[x][y] + " ");
            }
            System.out.println();
        }
    }

    public static void averageOfMatrixValues(){
        int[][] matrix = {
                {1, 2, 3},
                {6, 4, 8}
        };

        int added = 0;
        int counter = 0;

        for (int x = 0; x < matrix.length; x++){
            for(int y = 0; y < matrix[x].length; y++){
                added = added + matrix[x][y];
                counter ++;
            }
        }
        int result = added / counter;
        System.out.println("A média dos valores da matriz é: " + result);
    }

    public static void evenValues(){
        int [][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int counter = 0;
        for (int x = 0; x < matrix.length; x++){
            for(int y = 0; y < matrix.length; y++){
                if (matrix[x][y] % 2 == 0){
                    counter ++;
                }
            }
        }
        System.out.println("A quantidade de valores pares na matriz é: " + counter);
    }
    public static void transposedMatrix(){
        int [][] matrix = {
                {1, 2},
                {3, 4},
                {5, 6}
        };

        System.out.println("Matriz original: ");
        for (int x = 0; x < matrix.length; x++){
            for (int y = 0; y< matrix[x].length;y++){
                System.out.print(matrix[x][y] + " ");
            }
            System.out.println();
        }

        System.out.println("Matriz transposta: ");
        for (int x = 0; x < 2; x++){
            for (int y = 0; y < 3;y++){
                System.out.print(matrix[y][x] + " ");
            }
            System.out.println();
        }
    }

    public static void matrixAdd(){
        int[][] matrix = {
                {1, 2},
                {3, 4}
        };
        int[][] matrix2 = {
                {1, 2},
                {3, 4}
        };

        int[][] result = new int[2][2];

        for (int x = 0; x < result.length; x++){
            for (int y = 0; y < result.length; y++){
                result[x][y] = matrix[x][y] + matrix2[x][y];
            }
        }
        for (int x = 0; x < result.length; x++){
            for (int y = 0; y < result.length;y++){
                System.out.print(result[x][y] + " ");
            }
            System.out.println();
        }

    }

    public static void findNumberinMatrix(){
        int [][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        Scanner input = new Scanner(System.in);
        int userChoice;
        System.out.println("Digite um valor para que possa ser verificado na matriz: ");
        userChoice = input.nextInt();
        input.nextLine();
        boolean found = false;
        for (int x = 0; x < matrix.length; x++){
            for (int y = 0; y < matrix.length;y++){
               if (userChoice == matrix[x][y]){
                   found = true;
               }
            }
        }if (found){
            System.out.println("Valor encontrado na Matriz");
        } else {
            System.out.println("Valor não encontrado");
        }

    }

    public static void main(String[] args) {
        findNumberinMatrix();
    }
}
