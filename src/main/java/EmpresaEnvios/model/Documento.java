package EmpresaEnvios.model;

public class Documento extends Envio {

    public Documento(String codigo, Cliente cliente, String tipoEnvio, int costoBase, String estado) {
        super(codigo, cliente, tipoEnvio, costoBase, estado);
    }

    // El documento suma $500 por sello y registro
    @Override
    public int calcularCosto() {
        return getCostoBase() + 500;
    }
}
