public class TestaAeronave {
    public static void main(String[] args) {
        Aeronave aeronave = new Aeronave();
        aeronave.totalAssentos = 300;
        aeronave.assentosReservados = 0;
        System.out.println("Total de assentos: "+ aeronave.totalAssentos);
        System.out.println("Assentos reservados: "+ aeronave.assentosReservados);
        System.out.println("=====================================");

        aeronave.reservarAssentos(10);

        int assentosDisponiveis = aeronave.calcularAssentosDisponiveis();
        System.out.println("assentos disponiveis: "+ assentosDisponiveis);
        System.out.println("Total de assentos: "+ aeronave.totalAssentos);
        System.out.println("Assentos reservados: "+ aeronave.assentosReservados);

    }
}
