import java.util.Scanner;

public class MotorIMC {

    // Função 1: calcular IMC
    public static double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }

    // Função 2: classificar IMC
    public static String classificarIMC(double imc) {
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 25) {
            return "Normal";
        } else if (imc < 30) {
            return "Sobrepeso";
        } else {
            return "Obesidade";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double peso;
        double altura;

        System.out.print("Digite seu peso (kg): ");
        peso = sc.nextDouble();

        System.out.print("Digite sua altura (m): ");
        altura = sc.nextDouble();

        // Evita divisão por zero
        if (altura <= 0) {
            System.out.println("Altura inválida!");
            sc.close();
            return;
        }

        double imc = calcularIMC(peso, altura);
        String classificacao = classificarIMC(imc);

        System.out.printf("Seu IMC é: %.2f\n", imc);
        System.out.println("Classificação: " + classificacao);

        sc.close();
    }
}