public class Secretaria extends Pessoa {

    private String login;

    public Secretaria() {
    }

    public Secretaria(int id, String nome, String telefone, String email, String login) {
        super(id, nome, telefone, email);
        this.login = login;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

}
