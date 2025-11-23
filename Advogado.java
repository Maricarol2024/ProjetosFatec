public class Advogado extends Pessoa {

    private String oab;
    private String login;


    public Advogado (){
 }

    public Advogado(int id, String nome, String telefone, String email, String oab, String login) {
        super(id, nome, telefone, email);
        this.oab = oab;
        this.login = login;
    }
    public String getOab() {
        return oab;
    }
    public void setOab(String oab) {
        this.oab = oab;
    }
    public String getLogin() {
        return login;
    }
    public void setLogin(String login) {
        this.login = login;
    }

    
    
}
