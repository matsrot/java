public class TestaGato {
    public static void main(String[] args) {
        Gato gato = new Gato();
        gato.nome = "cheddar";
        gato.idade = 5;
        gato.raca = "persa";
        gato.genero = 'M';
        gato.tamanho = 'M';
        gato.cor = "Laranja";

        System.out.println(gato.nome);
        System.out.println(gato.idade);
        System.out.println(gato.genero);

        gato.miar();
        gato.comer("Carne A5");
        System.out.println(gato.dormir());
    }
}
