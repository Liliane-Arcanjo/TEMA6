package projeto;

import java.util.Date;
import java.util.List;

public class Treinamento {

    private int idTreinamento;
    private TipoTreinamento tipo;
    private String descricao;
    private int cargaHoraria;
    private Date dataInicio;
    private Date dataFim;
    private String local;
    private StatusTreinamento status;
    private String nome;

    private Instituicao instituicao;
    private Instrutor instrutor;

    private List<Participacao> participacoes;
    private List<Certificado> certificados;

    public void cadastrar() {
    }

    public void atualizar() {
    }

    public boolean validarDatas() {
        return dataFim.after(dataInicio);
    }

    public void associarParticipante() {
    }

    public void excluir() {
    }

    public void consultar() {
    }

    public int getIdTreinamento() {
        return idTreinamento;
    }

    public void setIdTreinamento(int idTreinamento) {
        this.idTreinamento = idTreinamento;
    }

    public TipoTreinamento getTipo() {
        return tipo;
    }

    public void setTipo(TipoTreinamento tipo) {
        this.tipo = tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public Date getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(Date dataInicio) {
        this.dataInicio = dataInicio;
    }

    public Date getDataFim() {
        return dataFim;
    }

    public void setDataFim(Date dataFim) {
        this.dataFim = dataFim;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public StatusTreinamento getStatus() {
        return status;
    }

    public void setStatus(StatusTreinamento status) {
        this.status = status;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Instituicao getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(Instituicao instituicao) {
        this.instituicao = instituicao;
    }

    public Instrutor getInstrutor() {
        return instrutor;
    }

    public void setInstrutor(Instrutor instrutor) {
        this.instrutor = instrutor;
    }

    public List<Participacao> getParticipacoes() {
        return participacoes;
    }

    public void setParticipacoes(List<Participacao> participacoes) {
        this.participacoes = participacoes;
    }

    public List<Certificado> getCertificados() {
        return certificados;
    }

    public void setCertificados(List<Certificado> certificados) {
        this.certificados = certificados;
    }
}
