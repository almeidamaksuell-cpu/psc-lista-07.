import java.util.Scanner;

    public class VendasComissao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            int[] contadores = new int[9]; 

            while (true) {
            System.out.print("Digite as vendas brutas do vendedor (ou -1 para encerrar): ");
            double vendas = sc.nextDouble();

            if (vendas == -1) {
                break;
            }

            double salario = 200 + 0.09 * vendas;

            int indice = (int)((salario - 200) / 100);
            if (indice > 8) { 
                indice = 8;
            }
            contadores[indice]++;
            }

        System.out.println("\nNúmero de vendedores em cada faixa de salário:");
        
        System.out.println("$200 - $299: " + contadores[0]);
        System.out.println("$300 - $399: " + contadores[1]);
        System.out.println("$400 - $499: " + contadores[2]);
        System.out.println("$500 - $599: " + contadores[3]);
        System.out.println("$600 - $699: " + contadores[4]);
        System.out.println("$700 - $799: " + contadores[5]);
        System.out.println("$800 - $899: " + contadores[6]);
        System.out.println("$900 - $999: " + contadores[7]);
        System.out.println("$1000 ou mais: " + contadores[8]);

        System.out.println("\nPrograma encerrado ==========");
    }
}
