package EmpresaEnvios.model;

public class Envio extends ValorEnvio {
    private String codigo;
    private String clienteRemitente;
    private String tipoEnvio;

    public Envio(String codigo, String clienteRemitente, String tipoEnvio, int costoBase) {
        super(costoBase);
        this.codigo = codigo;
        this.clienteRemitente = clienteRemitente;
        this.tipoEnvio = tipoEnvio;
    }
    public String getCodigo() { return codigo; }
    public String getClienteRemitente() { return clienteRemitente; }
    public void setClienteRemitente(String clienteRemitente) { this.clienteRemitente = clienteRemitente; }
    public String getTipoEnvio() { return tipoEnvio; }
    public void setTipoEnvio(String tipoEnvio) { this.tipoEnvio = tipoEnvio; }
}
