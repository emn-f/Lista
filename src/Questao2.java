import java.util.Scanner;

public class Questao2 {
    public static void main(String[] args) throws Exception {
        int n;
        Scanner in = new Scanner(System.in);

        System.out.println("Informe um número inteiro: ");
        n = in.nextInt();

        System.out.println("Antecessor = " + (n - 1));
        System.out.println("Sucessor = " + (n + 1));
    }
}
