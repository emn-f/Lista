import java.util.Scanner;

public class Questao1 {
    public static void main(String[] args) throws Exception {
        int n;
        Scanner in = new Scanner(System.in);

        System.out.println("Informe um número inteiro: ");
        n = in.nextInt();

        System.out.println("+---Resultado---+");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("| %2d * %2d = %3d |\n", i, n, i * n);
        }

        System.out.println("+---------------+");
    }
}
