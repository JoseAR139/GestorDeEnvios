package EmpresaEnvios.model;

public class ValorEnvio {
    private  int costoBase;

    public int getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(int costoBase) {
        this.costoBase = costoBase;
    }

    public ValorEnvio(int costoBase){
        this.costoBase = costoBase;

    }
}
