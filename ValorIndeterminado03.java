import java.util.ArrayList;
import java.util.Scanner;

    public class ValorIndeterminado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> notas = new ArrayList<>();
        
        double nota;
        double soma = 0;
        int abaixoDeSete = 0;

        System.out.print("Digite uma nota (ou -1 para encerrar): ");
        nota = sc.nextDouble();

        while (nota != -1) {
            notas.add(nota);
            soma += nota;
            if (nota < 7) {
                abaixoDeSete++;
            }

            System.out.print("Digite outra nota (ou -1 para encerrar): ");
            nota = sc.nextDouble();
        }

        double media = soma / notas.size();

        int acimaMedia = 0;
        for (double n : notas) {
            if (n > media) {
                acimaMedia++;
            }
        }

        System.out.println("Quantidade de notas lidas: " + notas.size());
        System.out.print("Notas na ordem original: ");
        for (double n : notas) System.out.print(n + " ");
        System.out.println("\nNotas na ordem inversa:");
        for (int i = notas.size() - 1; i >= 0; i--) System.out.println(notas.get(i));

        System.out.println("Soma das notas: " + soma);
        System.out.println("Média das notas: " + media);
        System.out.println("Notas acima da média: " + acimaMedia);
        System.out.println("Notas abaixo de 7: " + abaixoDeSete);
        System.out.println("Programa finalizado. Obrigado!");
    }
}
