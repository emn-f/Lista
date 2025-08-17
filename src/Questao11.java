import java.util.Scanner;

public class Questao11 {
    public static void main(String[] args) throws Exception {
        Double dep, juros, valorTotal, rend;
        Scanner in = new Scanner(System.in);

        System.out.print("Informe o valor do depósito: ");
        dep = in.nextDouble();

        System.out.print("Informe a taxa de juros: ");
        juros = in.nextDouble();
        
        rend = dep * (juros / 100);
        valorTotal = dep + rend;

        System.out.printf("\nValor do Rendimento = R$ %.2f \n", rend);
        System.out.printf("Valor Total com Rendimento = R$ %.2f", valorTotal);

    }
}
