import java.util.Scanner;
public class ContadorDePalavras {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Contador de Palavras em uma Frase");

        System.out.print("Digite uma frase completa: ");
        String frase = scanner.nextLine();

        scanner.close();

        String[] palavras = frase.trim().split("\\s+");

        int contador = 0;

        for (String palavra : palavras) {
            if (!palavra.isEmpty()) {
                contador++;
            }
        }
        System.out.println("Frase digitada: \"" + frase + "\"");
        System.out.println("Total de palavras encontradas: " + contador);
    }
}
