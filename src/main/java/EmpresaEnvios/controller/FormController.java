package EmpresaEnvios.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import EmpresaEnvios.app.AppNavigator;
import EmpresaEnvios.model.Envio;
import EmpresaEnvios.model.EnvioRepository;

public class FormController {
    @FXML private TextField txtCodigo;
    @FXML private TextField txtClienteRemitente;
    @FXML private TextField txtTipoEnvio;
    @FXML private TextField txtCostoBase;
    @FXML private TextField txtTelefono;
    @FXML private Label lblMensaje;

    // Método para recibir el envío si se va a editar
    private Envio envioActual = null;
    public void initData(Envio envio){
        this.envioActual = envio;
        if(envio != null){
            txtCodigo.setText(envio.getCodigo());
            txtCodigo.setDisable(true);
            txtClienteRemitente.setText(envio.getClienteRemitente());
            txtClienteRemitente.setDisable(true);
            txtTelefono.setDisable(true);
            txtTipoEnvio.setText(envio.getTipoEnvio());
            txtCostoBase.setText(String.valueOf(envio.getCostoBase()));
        }
    }

    @FXML
    private void guardarEnvio(){
        String codigo = txtCodigo.getText().trim();
        String clienteRemitente = txtClienteRemitente.getText().trim();
        String tipoEnvio = txtTipoEnvio.getText().trim();
        String costoBaseTexto = txtCostoBase.getText().trim();
        String telefono = txtTelefono.getText().trim();


        if(!codigoValido(codigo)) {
            lblMensaje.setText("El código debe tener el formato ENV-0001");
            return;
        }
        if(clienteRemitente.isEmpty()) {
            lblMensaje.setText("El cliente remitente es obligatorio");
            return;
        }
        if(tipoEnvio.isEmpty()) {
            lblMensaje.setText("El tipo de envío es obligatorio");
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
            if(telefono.length() != 9) {
                lblMensaje.setText("El teléfono debe tener 9 dígitos");
                return;
            }
            try{
                Integer.parseInt(telefono);
            }catch(NumberFormatException e){
                lblMensaje.setText("El teléfono debe ser numérico");
                return;
            }
            EnvioRepository.agregar(new Envio(codigo, clienteRemitente, tipoEnvio, costoBase), telefono);
        }else{
            envioActual.setTipoEnvio(tipoEnvio);
            envioActual.setCostoBase(costoBase);
            EnvioRepository.actualizar(envioActual);
        }
        AppNavigator.showView("lista-view.fxml","Listado de Envios");
    }


    private boolean codigoValido(String codigo){
        if(codigo.length() != 8){
            return false;
        }
        if(!codigo.startsWith("ENV-")){
            return false;
        }
        for(int i = 4; i < 8; i++){
            if(!Character.isDigit(codigo.charAt(i))){
                return false;
            }
        }
        return true;
    }

    @FXML
    private void volverLista(){
        AppNavigator.showView("lista-view.fxml","Listado de Envios");
    }
}
