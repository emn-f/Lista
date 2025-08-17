import java.util.Scanner;

public class Questao10 {
    public static void main(String[] args) throws Exception {
        Double salario, salFinal;
        Scanner in = new Scanner(System.in);

        System.out.print("Informe o salário base do funcionário: ");
        salario = in.nextDouble();

        salFinal = salario + (salario * 0.05) - (salario * 0.07);
        System.out.printf("Salario final = R$ %.2f", salFinal);

    }
}
