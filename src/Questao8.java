import java.util.Scanner;

public class Questao8 {
    public static void main(String[] args) throws Exception {
        Double salario, novoSal;
        Scanner in = new Scanner(System.in);

        System.out.print("Informe o salário atual do funcionário: ");
        salario = in.nextDouble();

        novoSal = salario + (salario * 0.25);
        System.out.printf("Novo Salário = R$ %.2f", novoSal);

    }
}
