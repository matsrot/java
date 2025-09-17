import java.time.LocalDate;
import java.time.LocalTime;

public class TestaEvento {
    public static void main(String[] args) {
        Evento e = new Evento("simposio de Educação");
        e.setTipo(TipoEvento.SIMPOSIO);
        e.setLocal("FAFRAM");
        e.setData(LocalDate.of(2025, 9, 12));
        e.setHoraInicio(LocalTime.of(13,30));

        Participante p1 = new Participante();
        p1.setNome("paulo");
        p1.setEmail("paulo@sou.fafram.com.br");
        p1.setInstituicao("FAFRAM");

        Participante p2 = new Participante();
        p2.setNome("sofia");
        p2.setEmail("sofia@gamil.com");
        p2.setInstituicao("FAFRAM");

        e.cadastrarParticipante(p1);
        e.cadastrarParticipante(p2);

        e.exibirEvento();
    }
}
