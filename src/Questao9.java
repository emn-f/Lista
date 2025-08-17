import java.util.Scanner;

public class Questao9 {
    public static void main(String[] args) throws Exception {
        Double salario, perc, novoSal;
        Scanner in = new Scanner(System.in);

        System.out.print("Informe o salário mensal do funcionário: ");
        salario = in.nextDouble();

        System.out.print("Informe o percentual de reajuste: ");
        perc = in.nextDouble();

        novoSal = salario + (salario * (perc / 100));
        System.out.printf("Novo Salário com reajuste = R$ %.2f", novoSal);

    }
}
