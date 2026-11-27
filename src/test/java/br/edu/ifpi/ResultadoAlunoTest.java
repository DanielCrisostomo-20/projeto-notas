package br.edu.ifpi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ResultadoAlunoTest {
    @Test
    void deveAprovarNotaOito() {
        // Arrange: preparar o objeto e a entrada.
        ResultadoAluno aluno = new ResultadoAluno();
        double nota = 8.0;

        // Act: executar o comportamento que queremos verificar.
        String resultado = aluno.classificar(nota);

        // Assert: comparar o resultado esperado com o obtido.
        assertEquals("Aprovado", resultado);
    }

    @Test
    void deveReprovarNotaSeis() {
        ResultadoAluno aluno = new ResultadoAluno();
        String resultado = aluno.classificar(6.0);
        assertEquals("Reprovado", resultado);
    }

    @Test
    void deveAprovarNotaSete() {
        ResultadoAluno aluno = new ResultadoAluno();
        String resultado = aluno.classificar(7.0);
        assertEquals("Aprovado", resultado);
    }

    @Test
    void deveCalcularMediaDeDuasNotas() {
        // Arrange (Preparar): instancia a classe e define as entradas
        ResultadoAluno resultadoAluno = new ResultadoAluno();
        double nota1 = 6.0;
        double nota2 = 8.0;

        // Act (Executar): chama o método que queremos testar
        double mediaCalculada = resultadoAluno.calcularMedia(nota1, nota2);

        // Assert (Verificar): compara o resultado obtido com o esperado (7.0)
        assertEquals(7.0, mediaCalculada, 0.0001);
    }

    @Test
    void deveCalcularMediaDeNotasIguais() {
        ResultadoAluno resultadoAluno = new ResultadoAluno();

        double media = resultadoAluno.calcularMedia(6.0, 6.0);

        assertEquals(6.0, media, 0.0001);
    }
    @Test
    void deveCalcularMediaDeNotasExtremas() {
        ResultadoAluno resultadoAluno = new ResultadoAluno();

        double media = resultadoAluno.calcularMedia(0.0, 10.0);

        assertEquals(5.0, media, 0.0001);
    }@Test
    void deveClassificarComoInsuficiente() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals("Insuficiente", aluno.classificarDesempenho(3.0));
    }

    @Test
    void deveClassificarComoRegular() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals("Regular", aluno.classificarDesempenho(6.0));
    }

    @Test
    void deveClassificarComoBom() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals("Bom", aluno.classificarDesempenho(8.0));
    }

    @Test
    void deveClassificarComoExcelente() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals("Excelente", aluno.classificarDesempenho(9.5));
    }

    @Test
    void deveClassificarNotaCincoComoRegular() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals("Regular", aluno.classificarDesempenho(5.0));
    }

    @Test
    void deveClassificarNotaSeteComoBom() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals("Bom", aluno.classificarDesempenho(7.0));
    }

    @Test
    void deveClassificarNotaNoveComoExcelente() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals("Excelente", aluno.classificarDesempenho(9.0));
    }
    @Test
    void deveAprovarQuandoTodasAsCondicoesForemVerdadeiras() {
        ResultadoAluno aluno = new ResultadoAluno();

        assertEquals(true, aluno.verificarAprovacao(8.0, 90.0, true));
    }

    @Test
    void deveReprovarQuandoMediaForInsuficiente() {
        ResultadoAluno aluno = new ResultadoAluno();

        assertEquals(false, aluno.verificarAprovacao(6.0, 90.0, true));
    }

    @Test
    void deveReprovarQuandoFrequenciaForInsuficiente() {
        ResultadoAluno aluno = new ResultadoAluno();

        assertEquals(false, aluno.verificarAprovacao(8.0, 70.0, true));
    }

    @Test
    void deveReprovarQuandoAtividadesNaoForemEntregues() {
        ResultadoAluno aluno = new ResultadoAluno();

        assertEquals(false, aluno.verificarAprovacao(8.0, 90.0, false));
    }

    @Test
    void deveReprovarQuandoMediaEFrequenciaForemInsuficientes() {
        ResultadoAluno aluno = new ResultadoAluno();

        assertEquals(false, aluno.verificarAprovacao(6.0, 70.0, true));
    }

    @Test
    void deveReprovarQuandoMediaEAtividadesForemInsuficientes() {
        ResultadoAluno aluno = new ResultadoAluno();

        assertEquals(false, aluno.verificarAprovacao(6.0, 90.0, false));
    }

    @Test
    void deveReprovarQuandoFrequenciaForInsuficienteEAtividadesNaoEntregues() {
        ResultadoAluno aluno = new ResultadoAluno();

        assertEquals(false, aluno.verificarAprovacao(8.0, 70.0, false));
    }

    @Test
    void deveReprovarQuandoTodasAsCondicoesForemFalsas() {
        ResultadoAluno aluno = new ResultadoAluno();

        assertEquals(false, aluno.verificarAprovacao(6.0, 70.0, false));
    }
}
