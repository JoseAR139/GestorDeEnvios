package EmpresaEnvios.model;

public class Paquete extends Envio {

    public Paquete(String codigo, Cliente cliente, String tipoEnvio, int costoBase, String estado) {
        super(codigo, cliente, tipoEnvio, costoBase, estado);
    }

    // El paquete suma $1.500 por manipulación
    @Override
    public int calcularCosto() {
        return getCostoBase() + 1500;
    }
}
