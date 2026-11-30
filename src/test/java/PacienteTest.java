import org.example.Logs;
import org.example.OrdemClinica;
import org.example.Paciente;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class PacienteTest {
    @Test
    void deveRetornarHistoricoPaciente() {
        Logs triagem = new Logs("Triagem");

        Logs internacao = new Logs("Internacao");
        OrdemClinica ordem21 = new OrdemClinica("Administrar dipirona", "Enfermeiro Joao");
        internacao.addEntidade(ordem21);

        Logs exames = new Logs("Exames");
        OrdemClinica ordem31 = new OrdemClinica("Hemograma completo", "Dra. Ana");
        OrdemClinica ordem32 = new OrdemClinica("Raio-X de torax", "Dr. Carlos");
        exames.addEntidade(ordem31);
        exames.addEntidade(ordem32);

        Logs historico = new Logs("Atendimento 2026");
        historico.addEntidade(triagem);
        historico.addEntidade(internacao);
        historico.addEntidade(exames);

        Paciente paciente = new Paciente();
        paciente.setHistorico(historico);

        assertEquals("Logs: Atendimento 2026\n" +
                "Logs: Triagem\n" +
                "Logs: Internacao\n" +
                "Ordem clinica: Administrar dipirona - responsavel: Enfermeiro Joao\n" +
                "Logs: Exames\n" +
                "Ordem clinica: Hemograma completo - responsavel: Dra. Ana\n" +
                "Ordem clinica: Raio-X de torax - responsavel: Dr. Carlos\n", paciente.getHistorico());
    }

    @Test
    void deveRetornarHistoricoComApenasUmaOrdem() {
        Paciente paciente = new Paciente();
        paciente.setHistorico(new OrdemClinica("Curativo", "Enfermeira Maria"));

        assertEquals("Ordem clinica: Curativo - responsavel: Enfermeira Maria\n", paciente.getHistorico());
    }

    @Test
    void deveRetornarExcecaoPacienteSemHistorico() {
        try {
            Paciente paciente = new Paciente();
            paciente.getHistorico();
            fail();
        } catch (NullPointerException e) {
            assertEquals("Paciente sem historico", e.getMessage());
        }
    }
}