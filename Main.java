import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Digite a placa do veiculo: ");
        String placa = scanner.nextLine().trim().toUpperCase();

        placa.matches("^[A-Z]{3}-?[0-9]{4}$ | ^[A-Z]{3}[0-9][A-Z][0-9]{2}$");
        char digito = placa.charAt(placa.length() - 1);
        String datapagamento = "";
        switch (digito) {
            case '1':
                datapagamento = "13/01/2025";
                break;
            case '2':
                datapagamento = "14/01/2025";
                break;
            default:
                System.out.println("final da placa invalida");
        }
        System.out.println("Data de pagamento é "+ datapagamento);

    }}