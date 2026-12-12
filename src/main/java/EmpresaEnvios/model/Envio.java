package EmpresaEnvios.model;

public class Envio extends ValorEnvio {
    private String codigo;
    private Cliente cliente;
    private String tipoEnvio;
    private String estado;

    public Envio(String codigo, Cliente cliente, String tipoEnvio, int costoBase, String estado) {
        super(costoBase);
        this.codigo = codigo;
        this.cliente = cliente;
        this.tipoEnvio = tipoEnvio;
        this.estado = estado;
    }

    public String getCodigo() { return codigo; }

    public Cliente getCliente() { return cliente; }

    // La tabla muestra el nombre del cliente
    public String getClienteRemitente() { return cliente.getNombre(); }

    public String getTipoEnvio() { return tipoEnvio; }
    public void setTipoEnvio(String tipoEnvio) { this.tipoEnvio = tipoEnvio; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
