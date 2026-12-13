package EmpresaEnvios.model;

public class Envio extends ValorEnvio implements Calculable {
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

    public String getEstado() { return estado; }

    // Contrato de la interfaz Calculable: aquí es el costo base
    // y cada tipo de envío lo redefine
    @Override
    public int calcularCosto() {
        return getCostoBase();
    }

    // La tabla usa este método para mostrar el costo final
    public int getCostoFinal() {
        return calcularCosto();
    }
}
