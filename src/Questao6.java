import java.util.Scanner;

public class Questao6 {
    public static void main(String[] args) throws Exception {
        int x, y, soma, dif, ope;
        Scanner in = new Scanner(System.in);

        System.out.print("Informe o 1º número inteiro: ");
        x = in.nextInt();

        System.out.print("Informe o 2º número inteiro: ");
        y = in.nextInt();

        System.out.println("Soma = " + x + " + " + y + " = " + (x + y));
        System.out.println("Diferença = " + x + " - " + y + " = " + (x - y));
        System.out.println("Operação = " + x + " * " + y + " = " + (x * y));

    }
}
