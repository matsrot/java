public class FuncionarioTeste {
    public static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario();
        funcionario1.nome = "matheus";
        funcionario1.sobrenome = "rodrigues";
        funcionario1.horasTrabalhadas = 8.0;
        funcionario1.valorPorHora = 24.50;

        System.out.println(funcionario1.nomeCompleto());
        System.out.println(funcionario1.salarioHora());
        funcionario1.incrementoSalario(12.90);
        System.out.println(funcionario1.valorPorHora);
    }
}
