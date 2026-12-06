package EmpresaEnvios.model;

public class Envio extends ValorEnvio{
    private int id;
    private String clienteRemitente;
    private String tipoEnvio;

    public Envio(int id,String clienteRemitente,String tipoEnvio,int costoBase){
        super(costoBase);
        this.id = id;
        this.clienteRemitente = clienteRemitente;
        this.tipoEnvio = tipoEnvio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getClienteRemitente() {
        return clienteRemitente;
    }

    public void setClienteRemitente(String clienteRemitente) {
        this.clienteRemitente = clienteRemitente;
    }

    public String getTipoEnvio() {
        return tipoEnvio;
    }

    public void setTipoEnvio(String tipoEnvio) {
        this.tipoEnvio = tipoEnvio;
    }
}
