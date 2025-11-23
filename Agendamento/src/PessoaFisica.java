import java.time.LocalDate;

public class PessoaFisica extends Cliente {

    private LocalDate dataNascimento;
    private String nomeMae;
    private String rg;
    private String orgaoExpedidor;
    private String cpf;
    private String estadoCivil;
    private String profissao;

    
    public PessoaFisica() {
    }

    public PessoaFisica(LocalDate dataNascimento, String nomeMae, String rg, String orgaoExpedidor, String cpf,
            String estadoCivil, String profissao, String bairro, String cidade, String cep) {
        this.dataNascimento = dataNascimento;
        this.nomeMae = nomeMae;
        this.rg = rg;
        this.orgaoExpedidor = orgaoExpedidor;
        this.cpf = cpf;
        this.estadoCivil = estadoCivil;
        this.profissao = profissao;
    }
    
    public LocalDate getDataNascimento() {
        return dataNascimento;
    }
    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
    public String getNomeMae() {
        return nomeMae;
    }
    public void setNomeMae(String nomeMae) {
        this.nomeMae = nomeMae;
    }
    public String getRg() {
        return rg;
    }
    public void setRg(String rg) {
        this.rg = rg;
    }
    public String getOrgaoExpedidor() {
        return orgaoExpedidor;
    }
    public void setOrgaoExpedidor(String orgaoExpedidor) {
        this.orgaoExpedidor = orgaoExpedidor;
    }
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public String getEstadoCivil() {
        return estadoCivil;
    }
    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }
    public String getProfissao() {
        return profissao;
    }
    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }
    
}
