public class Cliente extends Pessoa {

private String bairro;
private String cidade;
private String cep;


public Cliente() {
}

public Cliente(int id, String nome, String telefone, String email) {
    super(id, nome, telefone, email);
}
public String getBairro() {
    return bairro;
}
public void setBairro(String bairro) {
    this.bairro = bairro;
}
public String getCidade() {
    return cidade;
}
public void setCidade(String cidade) {
    this.cidade = cidade;
}
public String getCep() {
    return cep;
}
public void setCep(String cep) {
    this.cep = cep;
}
     
}
