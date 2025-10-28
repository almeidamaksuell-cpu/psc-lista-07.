        import java.util.ArrayList;
        import java.util.List;
        import java.util.Scanner;

        public class Investigacao02 {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("\n==== Breve depoimento para apuração do caso ====");
        
        List<String> perguntas = new ArrayList<>();
        perguntas.add("Telefonou para a vítima?");
        perguntas.add("Esteve no local do crime?");
        perguntas.add("Mora perto da vítima?");
        perguntas.add("Devia para a vítima?");
        perguntas.add("Já trabalhou com a vítima?");

        int respostasPositivas = 0; 

        for (String pergunta : perguntas) {
            System.out.println(pergunta + " (responda 'sim' ou 'não')");
            String resposta = sc.nextLine().trim().toLowerCase();

            if (resposta.startsWith("s")) {
                respostasPositivas++;
            }
        }

        String classificacao;

        if (respostasPositivas == 2) {
            classificacao = "Suspeita";
        } else if (respostasPositivas >= 3 && respostasPositivas <= 4) {
            classificacao = "Cúmplice";
        } else if (respostasPositivas == 5) {
            classificacao = "Assassino";
        } else {
            classificacao = "Inocente";
        }

        System.out.println("\nClassificação: " + classificacao);
        System.out.println("\n==== Dados coletados/Estimativas ====");

        sc.close();
    }
}
