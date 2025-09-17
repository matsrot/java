public class TesteCarro {
    public static void main(String[] args) {
        Proprietario proprietario = new Proprietario();
        proprietario.nomeProprietario = "Hyago";
        proprietario.cpfProprietario = "556.789.234-3";
        proprietario.idadeProprietario = 12;
        proprietario.logradouroProprietario = "Rua indalescio ed Souza melo";
        proprietario.bairroProprietario = "Santa Cruz";
        proprietario.cidade = "ipuã";
        proprietario.estado = "SP";

        Carro carro = new Carro();
        carro.fabricante = "volkswagen";
        carro.modelo = "gol";
        carro.cor = "amarelo";
        carro.tipoCombustivel = "gasolina";
        carro.anoFabricacao = 2000;
        carro.valorMercado = 100000;
        carro.proprietario = proprietario;

        System.out.println("fabricante: " +carro.fabricante);
        System.out.println("modelo: " +carro.modelo);
        System.out.println("cor: " +carro.cor);
        System.out.println("Tipo de combustivel: " +carro.tipoCombustivel);
        System.out.println("ano de fabricação: " +carro.anoFabricacao);
        System.out.println("Valor de mercado: " +carro.valorMercado);


    }
}
