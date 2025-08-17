import java.util.Scanner;

public class Questao7 {
    public static void main(String[] args) throws Exception {
        Double x, y, media;
        Scanner in = new Scanner(System.in);

        System.out.print("Informe a 1º nota: ");
        x = in.nextDouble();

        System.out.print("Informe a 2º nota: ");
        y = in.nextDouble();

        media = ((x * 2) + (y * 3))/(2 + 3);
        System.out.printf("Média Ponderada = %.2f", media);

    }
}
