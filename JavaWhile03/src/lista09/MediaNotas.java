package lista09;

 import java.util.Scanner;

public class MediaNotas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int contador = 0;
        double soma = 0;
        double nota;
        do {
            System.out.print("Digite uma nota entre 0 e 10 (fora desse intervalo para sair): ");
            nota = scanner.nextDouble();
 if (nota >= 0 && nota <= 10) {
                soma += nota;
                contador++;
            }
        } while (nota >= 0 && nota <= 10);
        if (contador > 0) {
            double media = soma / contador;
            System.out.println("Média das notas: " + media);
        } else {
            System.out.println("Nenhuma nota válida foi inserida.");
        }
        scanner.close();
    }
}