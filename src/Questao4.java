import java.util.Scanner;

public class Questao4 {
    public static void main(String[] args) throws Exception {
        double n1, n2, n3;
        Scanner in = new Scanner(System.in);

        System.out.print("Informe a 1º nota: ");
        n1 = in.nextInt();
        
        System.out.print("Informe a 2º nota: ");
        n2 = in.nextInt();

        System.out.print("Informe a 3º nota: ");
        n3 = in.nextInt();

    System.out.printf("Média = %.2f", ((n1 + n2 + n3) / 3));        
    }
}
