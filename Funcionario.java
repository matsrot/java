import java.util.Date;

public class Funcionario {
    String nome;
    String sobrenome;
    double horasTrabalhadas;
    double valorPorHora;
    double salariototal;

    String nomeCompleto(){
        return nome + " " + sobrenome;
    }

    double salarioHora(){
        return horasTrabalhadas * valorPorHora;
    }

    void incrementoSalario(double acrecimo){
         horasTrabalhadas += acrecimo;
    }
}
