public class Testacomputador {
    public static void main(String[] args) {
        Computador computador = new Computador();

        computador.setMarca("Dell");
        computador.setModelo("inspiron");
        computador.setCor("preto");
        computador.setMemoria(16);
        computador.setArmazenamento(512);
        computador.setSistemaOperacional("Windows");

        computador.ligar();
        computador.executarTarefa("firefox");

    }
}
