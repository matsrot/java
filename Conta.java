/*
import java.util.Date;

public class Conta {
    private int numero;
    private double saldo;
    private double limite;
    private Date data;
    private Cliente cliente;


    Conta(double limite, int numero){
        this.numero = 5000;
        this.limite = 5000;
    }
    Conta(double limite, int numero){
        this(numero,limite);
    }

    void depositar (double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Deposito de R$" + saldo + "realizado com sucesso");
        } else {
            System.out.println("Deposito invalido!");
        }
    }

    void sacar (double valor){
         double saldoDisponivel = saldo + limite;

         if(valor <= saldoDisponivel && valor > 0){
             saldo -=valor;
             System.out.println("saque de R$"+ valor+" realizado com sucesso!");
         }else if (valor > saldoDisponivel){
         System.out.println("Saldo insuficiente");
         }else{
             System.out.println("saque não permitido");
         }
    }

    void imprimirExtraro(){
        System.out.println("EXTRATO DA CONTA");
        System.out.println("Numero: "+ numero);
        System.out.println("nome do cliente: "+cliente.nome + " " +cliente.nome);
        System.out.println("Saldo R$"+saldo);
        System.out.println("Data de abertura: "+ data);

    }

    double consultarSaldoDisponivel(){
        return  saldo + limite;
    }
}*/
