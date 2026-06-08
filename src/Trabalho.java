import java.util.Scanner;

public class Trabalho {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite uma palavra: ");
        String entrada = sc.nextLine().toLowerCase();
        String palavra = "";
        for (int i = 0; i < entrada.length(); i++) {
            if (entrada.charAt(i) != ' ') {
                palavra += entrada.charAt(i);
            }
        }
        
        int n = palavra.length();
        if (n == 0) {
            System.out.println("Nenhuma palavra foi digitada.");
            return;
        }

        long numerador = 1;
        for (int cont = 2; cont <= n; cont++) {
            numerador *= cont;
        }

        int[] contagemLetras = new int[26];
        for (int cont = 0; cont < n; cont++) {
            char letra = palavra.charAt(cont);
            if (letra >= 'a' && letra <= 'z') {
                int indice = letra - 'a';
                contagemLetras[indice]++;
            }
        }

        long denominador = 1;
        for (int cont = 0; cont < 26; cont++) {
            int quantidade = contagemLetras[cont];
            if (quantidade > 1) {
                long fatorialRepeticao = 1;
                for (int j = 2; j <= quantidade; j++) {
                    fatorialRepeticao *= j;
                }
                denominador *= fatorialRepeticao;
            }
        }
        long totalAnagramas = numerador / denominador;
        System.out.println("Quantidade de anagramas possíveis: " + totalAnagramas);
        sc.close();
    }
}
