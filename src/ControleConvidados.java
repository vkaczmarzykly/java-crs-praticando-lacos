import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ControleConvidados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = "";
        ArrayList<String> listaConvidados = new ArrayList<>();

        do {
            System.out.println("Digite o nome do convidado (ou 'ver' para visualizar a lista, 'sair' para terminar): ");
            input = sc.nextLine();

            if (input.equals("ver")) {
                System.out.println("Lista atualizada de convidados: ");
                for (String convidado : listaConvidados) {
                    System.out.println(convidado);
                }
            } else {
                String finalInput = input;
                if (!listaConvidados.stream().anyMatch(convidado -> convidado.equalsIgnoreCase(finalInput))) {
                    listaConvidados.add(input);
                    System.out.println(input + " foi adicionado à lista de convidados");
                } else {
                    System.out.println("O nome " +  input + " já está na lista de convidados.");
                }
            }

        } while (!input.equals("sair"));
        System.out.println("Programa finalizado com sucesso!");
        sc.close();
    }
}
