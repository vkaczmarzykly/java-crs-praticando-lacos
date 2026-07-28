import java.util.Scanner;

public class ContandoPositivoNegativo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean fim = false;
        long totalPositivo = 0;
        long totalNegativo = 0;

        while (!fim) {
            System.out.println("Digite um número (ou 'fim' para encerrar): ");
            String numString = sc.nextLine();
            if (numString.equals("fim")) {
                fim = true;
                break;
            }
            long num = Long.parseLong(numString);
            if (num > 0) {
                totalPositivo++;
            } else if (num < 0) {
                totalNegativo++;
            }
        }
        System.out.println("Números positivos: " + totalPositivo);
        System.out.println("Números negativos: " + totalNegativo);
        sc.close();
    }
}
