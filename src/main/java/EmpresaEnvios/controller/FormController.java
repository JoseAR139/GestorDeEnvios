package EmpresaEnvios.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import EmpresaEnvios.app.AppNavigator;
import EmpresaEnvios.model.Envio;
import EmpresaEnvios.model.EnvioRepository;

public class FormController {
    @FXML
    private TextField txtClienteRemitente;
    @FXML private TextField txtTipoEnvio;
    @FXML private TextField txtCostoBase;
    @FXML private Label lblMensaje;

    //Método para recibir el computador si se va a editar
    private Envio envioActual = null;
    public void initData(Envio envio){
        this.envioActual = envio;
        if(envio != null){
            txtClienteRemitente.setText(envio.getClienteRemitente());
            txtTipoEnvio.setText(envio.getTipoEnvio());
            txtCostoBase.setText(String.valueOf(envio.getCostoBase()));
        }
    }

    @FXML
    private void guardarEnvio(){
        String clienteRemitente = txtClienteRemitente.getText().trim();
        String tipoEnvio = txtTipoEnvio.getText().trim();
        String costoBaseTexto = txtCostoBase.getText().trim();
        if(clienteRemitente.isEmpty()) {
            lblMensaje.setText("El Cliente remitente es obligatorio");
            return;
        }
        int costoBase;
        try{
            costoBase = Integer.parseInt(costoBaseTexto);
            if(costoBase <= 0){
                lblMensaje.setText("El valor debe ser mayor que cero");
                return;
            }
        }catch(NumberFormatException e){
            lblMensaje.setText("El valor debe ser numérico");
            return;
        }
        if(envioActual == null) {
            int nuevoId = EnvioRepository.getEnvios().size() + 1;
            EnvioRepository.agregar(new Envio(nuevoId, clienteRemitente, tipoEnvio, costoBase));
        }else{
            envioActual.setClienteRemitente(clienteRemitente);
            envioActual.setTipoEnvio(tipoEnvio);
            envioActual.setCostoBase(costoBase);
            EnvioRepository.actualizar(envioActual);
        }
        AppNavigator.showView("lista-view.fxml","Listado de Envios");
    }
    @FXML
    private void  volverLista(){
        AppNavigator.showView("lista-view.fxml","Listado de Envios");
    }
}
