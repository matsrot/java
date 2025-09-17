public class Aeronave {
    int totalAssentos;
    int assentosReservados;

    void reservarAssentos (int assentos){
        assentosReservados += assentos;
    }

    int calcularAssentosDisponiveis(){
        return totalAssentos - assentosReservados;
    }

    void alterarTotalAssentos (int totalAssentos){
        this.totalAssentos = totalAssentos;
    }
}
