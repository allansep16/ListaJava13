package lista09;

import java.util.Scanner;
import java.util.Random;

public class AdivinheNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int numeroSecreto = random.nextInt(10) + 1;
        int tentativa;
        do {
            System.out.print("Adivinhe o número entre 1 e 10: ");
            tentativa = scanner.nextInt();
            if (tentativa != numeroSecreto) {
                System.out.println("Errado! Tente novamente.");
            }
        } while (tentativa != numeroSecreto);
        System.out.println("Parabéns! Você acertou.");
        scanner.close();
    }
}