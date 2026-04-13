import java.util.Scanner;

public class ExercicioMaior {

    // Função que retorna o maior número
    public static int maior(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num1, num2;

        System.out.print("Digite o primeiro número: ");
        num1 = sc.nextInt();

        System.out.print("Digite o segundo número: ");
        num2 = sc.nextInt();

        int maximo = maior(num1, num2);

        System.out.println("Maior número: " + maximo);

        sc.close();
    }
}