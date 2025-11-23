public class HistoticoConsulta {

    private int id;
    private String dataConsulta;
    private String observacoes;
    
    public HistoticoConsulta() {
    }
    
    public HistoticoConsulta(int id, String dataConsulta, String observacoes) {
        this.id = id;
        this.dataConsulta = dataConsulta;
        this.observacoes = observacoes;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getDataConsulta() {
        return dataConsulta;
    }
    public void setDataConsulta(String dataConsulta) {
        this.dataConsulta = dataConsulta;
    }
    public String getObservacoes() {
        return observacoes;
    }
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
    
}
