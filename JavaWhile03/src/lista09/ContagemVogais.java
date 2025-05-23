package lista09;

import java.util.Scanner;

public class ContagemVogais {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String palavra;

        do {
            System.out.print("Digite uma palavra (ou 'sair' para encerrar): ");
            palavra = scanner.nextLine().toLowerCase();

            if (!palavra.equals("sair")) {
                int contador = 0;
                for (int i = 0; i < palavra.length(); i++) {
                    char c = palavra.charAt(i);
                    if ("aeiou".indexOf(c) != -1) {
                        contador++;
                    }
                }
                System.out.println("Número de vogais: " + contador);
            }
        } while (!palavra.equals("sair"));

        System.out.println("Programa encerrado.");
        scanner.close();
    }
}
