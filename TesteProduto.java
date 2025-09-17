public class TesteProduto {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        produto1.Nome = "leite";
        produto1.preco = 7.99;
        produto1.quantidade = 10;

        Produto produto2 = new Produto();
        produto2.Nome = "maca";
        produto2.preco = 0.99;
        produto2.quantidade = 15;

        Produto produto3 = new Produto();
        produto3.Nome = "agua";
        produto3.preco = 1.99;
        produto3.quantidade = 20;

        double precoLeite = produto1.quantidade * produto1.preco;
        double precoMaca = produto2.quantidade * produto2.preco;
        double precoAgua = produto3.quantidade * produto3.preco;
        double precoTotal = precoAgua + precoLeite + precoMaca;

        System.out.println("o leite tem " + precoLeite);
        System.out.println("o maca tem " + precoMaca);
        System.out.println("o agua tem " + precoAgua);
        System.out.println("Total: " + precoTotal);
        String resultado = (precoTotal >= 18) ? "gastando de Mais " : "Gastando pouco";
        System.out.println(resultado);
    }
}
