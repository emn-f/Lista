import java.util.Scanner;

public class Questao5 {
    public static void main(String[] args) throws Exception {
        int soma = 0, n;
        Scanner in = new Scanner(System.in);

        for (int i = 0; i < 4; i++) {
            System.out.print("Informe o nº " + (i + 1) + ": ");
            soma += in.nextInt();
        }
        System.out.print("Soma = " + soma);
    }
}
