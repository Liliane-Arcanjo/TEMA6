package projeto;

import java.util.Date;

public class Certificado {

    private int idCertificado;
    private Date dataEmissao;
    private int cargaHoraria;
    private String codigoValidacao;

    private Participacao participacao;
    private Treinamento treinamento;

    public boolean emitir() {
        return true;
    }

    public boolean validarEmissao() {
        return participacao.getStatus() == StatusParticipacao.CONCLUIDO;
    }

    public void consultar() {
    }

    public void excluir() {
    }

    public void cadastrar() {
    }

    public int getIdCertificado() {
        return idCertificado;
    }

    public void setIdCertificado(int idCertificado) {
        this.idCertificado = idCertificado;
    }

    public Date getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(Date dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public String getCodigoValidacao() {
        return codigoValidacao;
    }

    public void setCodigoValidacao(String codigoValidacao) {
        this.codigoValidacao = codigoValidacao;
    }

    public Participacao getParticipacao() {
        return participacao;
    }

    public void setParticipacao(Participacao participacao) {
        this.participacao = participacao;
    }

    public Treinamento getTreinamento() {
        return treinamento;
    }

    public void setTreinamento(Treinamento treinamento) {
        this.treinamento = treinamento;
    }
}
