public class TestaPessoa {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        pessoa.nome = "matheus";
        pessoa.altura = 1.98;
        pessoa.peso = 80.0;

        Pessoa pessoa1 = new Pessoa();


        double imc = pessoa.peso /
                (Math.pow(pessoa.altura, 2));
        System.out.println("O pesso dp " + pessoa.nome +
                " é " + pessoa.peso + " kg e seu imc é "+ imc);
    }
   }
