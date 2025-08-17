import java.util.Scanner;

public class Questao3 {
    public static void main(String[] args) throws Exception {
        int n1, n2;
        Scanner in = new Scanner(System.in);

        System.out.println("Informe o 1º número inteiro: ");
        n1 = in.nextInt();
        
        System.out.println("Informe o 2º número inteiro: ");
        n2 = in.nextInt();

        System.out.println(n2 + " - " + n1 + " = " + (n2 - n1));
        
    }
}
