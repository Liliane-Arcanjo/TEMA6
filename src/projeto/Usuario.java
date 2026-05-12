package projeto;

public class Usuario {

    private int idUsuario;
    private String login;
    private String senha;
    private PerfilUsuario perfil;

    public void autenticar() {
    }

    public void cadastrarTreinamento() {
    }

    public void atualizarTreinamento() {
    }

    public void excluirTreinamento() {
    }

    public void atenticarTreinamento() {
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public PerfilUsuario getPerfil() {
        return perfil;
    }

    public void setPerfil(PerfilUsuario perfil) {
        this.perfil = perfil;
    }
}
