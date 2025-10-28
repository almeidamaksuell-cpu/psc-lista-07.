import java.util.Scanner;
public class Temperaturas01 {
	public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      
      double [] temperaturas = new double[12];
      String[] meses = { "Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro" };
	
	  for (int i = 0; i < 12; i++) {
	  System.out.print("Digite a temperatura média de " + meses[i] + ": ");
      temperaturas[i] = sc.nextDouble();
      
	  }
	  
	  sc.close();
	  
	  double soma = 0;
	  for (int i = 0; i < 12; i++)
	  {soma += temperaturas[i];}
      
       double mediaAno =  soma / 12;
      
       System.out.println("\nMedia das temepraturas anuais:" + mediaAno);
      
       System.out.println("\nMeses com temperatura acima da média anual:");
       for (int i = 0; i < 12; i++) {
       if (temperaturas[i] > mediaAno) {
       System.out.println((i + 1) + " - " + meses[i] + ": " + temperaturas[i] + "°C");
            }
        }

        sc.close();
    }
}