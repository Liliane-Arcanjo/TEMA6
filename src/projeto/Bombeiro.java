package projeto;

import java.util.Date;

public class Bombeiro {

    private int idBombeiro;
    private String nome;
    private String cpf;
    private String matricula;
    private Date dataNascimento;
    private String patente;
    private String especialidade;
    private String contato;
    private StatusBombeiro status;

    public void cadastrar() {
    }

    public void atualizar() {
    }

    public void exibirStatus() {
    }

    public void consultar() {
    }

    public void alterarStatus() {
    }

    public void participarTreinamento() {
    }

    public void excluir() {
    }

    public int getIdBombeiro() {
        return idBombeiro;
    }

    public void setIdBombeiro(int idBombeiro) {
        this.idBombeiro = idBombeiro;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    public StatusBombeiro getStatus() {
        return status;
    }

    public void setStatus(StatusBombeiro status) {
        this.status = status;
    }
}
