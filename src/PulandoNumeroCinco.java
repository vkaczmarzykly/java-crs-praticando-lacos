import java.util.Scanner;

public class PulandoNumeroCinco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int num = sc.nextInt();
        boolean restoDivisao;

        for (int i = 1; i <= num; i++) {
            restoDivisao = i % 10 == 5;
            if(!restoDivisao) {
                System.out.print(i + " ");
            }
        }
        sc.close();
    }
}
