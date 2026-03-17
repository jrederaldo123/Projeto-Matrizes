import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Programa para criar uma matriz, dada a sua dimensão pelo usuário");

        Scanner sc = new Scanner(System.in);

        int n = 0;

        System.out.println();
        System.out.print("Entre com a dimensão da matriz: ");
        n = sc.nextInt();

        // Criando a matriz de tamanho n

        int[][] mat = new int[n][n];
        int contador = 0;

        // Preenchendo a matriz
        int x = 0;
        int z = 0;
        for (int i = 0; i< n; i++){
            x = i +1;
            for (int j = 0; j < n; j++){
                z = j + 1;
                System.out.print("Entre com o elemento da posição mat[" + x + "]" +"[" + z + "]: ");
                mat[i][j] = sc.nextInt();
                if (mat[i][j] < 0){
                    contador++;
                }
            }
        }

        // imprimindo os dados da matriz
        for (int i = 0; i< n; i++){
            for (int j = 0; j < n; j++){
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }


        System.out.print(" Matriz Diagonal: ");
        for (int i = 0; i< n; i++){
                System.out.print(mat[i][i] + " ");
            }
            System.out.println();


        System.out.print(" Quantidade de elementos negativos: " +  contador);
        sc.close();

    }
}
