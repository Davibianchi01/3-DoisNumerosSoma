import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        double numero1 = en.nextDouble();

        System.out.print("Digite o segundo número: ");
        double numero2 = en.nextDouble();

        double soma = numero1 + numero2;

        System.out.println("A soma dos números é: " + soma);
    }
}
