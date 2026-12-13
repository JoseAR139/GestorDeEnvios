package EmpresaEnvios.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import EmpresaEnvios.app.AppNavigator;
import EmpresaEnvios.model.Cliente;
import EmpresaEnvios.model.Documento;
import EmpresaEnvios.model.Envio;
import EmpresaEnvios.model.EnvioRepository;
import EmpresaEnvios.model.Paquete;

public class FormController {
    @FXML private TextField txtCodigo;
    @FXML private TextField txtClienteRemitente;
    @FXML private TextField txtTelefono;
    @FXML private ComboBox<String> cmbTipoEnvio;
    @FXML private TextField txtCostoBase;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private Label lblMensaje;

    private Envio envioActual = null;

    // 1. Opciones fijas de las listas desplegables
    @FXML
    public void initialize(){
        cmbTipoEnvio.getItems().addAll("Documento", "Paquete");
        cmbEstado.getItems().addAll("Recibido", "En ruta", "Entregado");
        cmbEstado.setValue("Recibido");
    }

    // 2. Recibe el envío si se va a editar y llena el formulario
    public void initData(Envio envio){
        this.envioActual = envio;
        if(envio != null){
            txtCodigo.setText(envio.getCodigo());
            txtClienteRemitente.setText(envio.getClienteRemitente());
            cmbTipoEnvio.setValue(envio.getTipoEnvio());
            txtCostoBase.setText(String.valueOf(envio.getCostoBase()));
            cmbEstado.setValue(envio.getEstado());
        }
    }

    @FXML
    private void guardarEnvio(){
        String codigo = txtCodigo.getText().trim();
        String nombreCliente = txtClienteRemitente.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String tipoEnvio = cmbTipoEnvio.getValue();
        String costoBaseTexto = txtCostoBase.getText().trim();

        // 1. Validaciones
        if(!codigoValido(codigo)) {
            lblMensaje.setText("El código debe tener el formato ENV-0001");
            return;
        }
        if(nombreCliente.isEmpty()) {
            lblMensaje.setText("El cliente remitente es obligatorio");
            return;
        }
        if(tipoEnvio == null) {
            lblMensaje.setText("Debe seleccionar el tipo de envío");
            return;
        }
        int costoBase;
        try{
            costoBase = Integer.parseInt(costoBaseTexto);
            if(costoBase <= 0){
                lblMensaje.setText("El costo debe ser mayor que cero");
                return;
            }
        }catch(NumberFormatException e){
            lblMensaje.setText("El costo debe ser numérico");
            return;
        }

        // 2. Guardar: nuevo o editado
        if(envioActual == null) {
            // Teléfono: solo se pide al registrar un envío nuevo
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
            // Un envío nuevo siempre parte en Recibido
            Cliente cliente = new Cliente(0, nombreCliente, telefono);
            Envio nuevo = crearEnvio(codigo, cliente, tipoEnvio, costoBase, "Recibido");
            if(!EnvioRepository.agregar(nuevo)){
                lblMensaje.setText("No se pudo guardar (¿el código ya existe?)");
                return;
            }
        }else{
            // El código y el cliente no se pueden modificar
            if(!codigo.equals(envioActual.getCodigo())){
                lblMensaje.setText("El código no se puede modificar");
                return;
            }
            if(!nombreCliente.equals(envioActual.getClienteRemitente())){
                lblMensaje.setText("El cliente no se puede modificar");
                return;
            }
            Envio editado = crearEnvio(codigo, envioActual.getCliente(), tipoEnvio, costoBase, cmbEstado.getValue());
            EnvioRepository.actualizar(editado);
        }
        AppNavigator.showView("lista-view.fxml","Listado de Envios");
    }

    // 3. Crea un Documento o un Paquete según el tipo elegido
    private Envio crearEnvio(String codigo, Cliente cliente, String tipoEnvio, int costoBase, String estado){
        if(tipoEnvio.equals("Documento")){
            return new Documento(codigo, cliente, tipoEnvio, costoBase, estado);
        }
        return new Paquete(codigo, cliente, tipoEnvio, costoBase, estado);
    }

    // 4. Revisa el formato ENV-0001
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
