import java.util.Scanner;
public class ColaboradorTeste {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in) ;
        System.out.print("Nome: ");
        String nome = entrada.nextLine();
        System.out.print("CPF: ");
        String CPF = entrada.nextLine();
        System.out.print("Email: ");
        String Email = entrada.nextLine();
        Colaborador colaborador = new Colaborador();
        colaborador.CPF = CPF;
        colaborador.email =  Email;
        colaborador.nome = nome;
    }
}
