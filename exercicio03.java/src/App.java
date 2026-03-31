import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        double n1 = sc.nextDouble();

        System.out.print("Digite o segundo número: ");
        double n2 = sc.nextDouble();

        System.out.println("1-Soma  2-Subtração  3-Multiplicação  4-Divisão");
        System.out.print("Escolha: ");
        int op = sc.nextInt();

        switch (op) {
            case 1:
                System.out.println("Resultado: " + (n1 + n2));
                break;
            case 2:
                System.out.println("Resultado: " + (n1 - n2));
                break;
            case 3:
                System.out.println("Resultado: " + (n1 * n2));
                break;
            case 4:
                if (n2 == 0) {
                    System.out.println("Erro: divisão por zero.");
                } else {
                    System.out.println("Resultado: " + (n1 / n2));
                }
                break;
            default:
                System.out.println("Opção inválida.");
        }

        sc.close();
    }
}