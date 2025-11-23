public class Agendamento {

    private int id;
    private String status;
    private String data;
    private String hora;
    private String observacoes;
    
    public Agendamento() {
    }
    
    public Agendamento(int id, String status, String data, String hora, String observacoes) {
        this.id = id;
        this.status = status;
        this.data = data;
        this.hora = hora;
        this.observacoes = observacoes;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getData() {
        return data;
    }
    public void setData(String data) {
        this.data = data;
    }
    public String getHora() {
        return hora;
    }
    public void setHora(String hora) {
        this.hora = hora;
    }
    public String getObservacoes() {
        return observacoes;
    }
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
    
}
