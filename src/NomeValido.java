import java.util.Scanner;

public class NomeValido {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String nome = "";

        while (nome.length() < 3) {
            System.out.println("Digite seu nome: ");
            nome = input.nextLine();
            if (nome.length() < 3) {
                System.out.println("Nome inválido! Digite novamente!");
            }
        }
        System.out.println("Nome " + nome + " cadastrado com sucesso!");
        input.close();
    }
}
