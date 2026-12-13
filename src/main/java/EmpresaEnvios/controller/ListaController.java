package EmpresaEnvios.controller;

import EmpresaEnvios.model.Envio;
import EmpresaEnvios.model.EnvioRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import EmpresaEnvios.app.AppNavigator;

public class ListaController {
    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cmbFiltroTipo;
    @FXML private TableView<Envio> tablaEnvio;
    @FXML private TableColumn<Envio,String> colCodigo;
    @FXML private TableColumn<Envio,String> colClienteRemitente;
    @FXML private TableColumn<Envio,String> colTipoEnvio;
    @FXML private TableColumn<Envio,String> colEstado;
    @FXML private TableColumn<Envio,Integer> colCostoBase;
    @FXML private TableColumn<Envio,Integer> colCostoFinal;
    @FXML private Label lblMensaje;

    // Lista con todos los envíos leídos de la base de datos
    private ObservableList<Envio> todos;

    // Envío que el usuario ya pulsó una vez para eliminar
    private Envio porEliminar = null;

    @FXML
    public void initialize(){
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colClienteRemitente.setCellValueFactory(new PropertyValueFactory<>("clienteRemitente"));
        colTipoEnvio.setCellValueFactory(new PropertyValueFactory<>("tipoEnvio"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colCostoBase.setCellValueFactory(new PropertyValueFactory<>("costoBase"));
        colCostoFinal.setCellValueFactory(new PropertyValueFactory<>("costoFinal"));

        todos = EnvioRepository.getEnvios();
        tablaEnvio.setItems(todos);

        // 1. Opciones del filtro por tipo
        cmbFiltroTipo.getItems().addAll("Todos", "Documento", "Paquete");
        cmbFiltroTipo.setValue("Todos");
    }

    // 2. Se ejecuta al escribir en el buscador o al cambiar el tipo
    @FXML
    private void buscar(){
        String texto = txtBuscar.getText().toLowerCase().trim();
        String tipo = cmbFiltroTipo.getValue();
        ObservableList<Envio> resultado = FXCollections.observableArrayList();
        for(Envio e : todos){
            boolean coincideTexto = e.getCodigo().toLowerCase().contains(texto)
                    || e.getClienteRemitente().toLowerCase().contains(texto);
            boolean coincideTipo = tipo == null || tipo.equals("Todos")
                    || e.getTipoEnvio().equals(tipo);
            if(coincideTexto && coincideTipo){
                resultado.add(e);
            }
        }
        tablaEnvio.setItems(resultado);
    }

    @FXML
    private void abrirFormulario(){
        AppNavigator.showView("form-view.fxml","Nuevo Envio");
    }

    @FXML
    private void editarEnvio(){
        Envio seleccionado = tablaEnvio.getSelectionModel().getSelectedItem();
        if(seleccionado != null){
            AppNavigator.showViewWithData("form-view.fxml","Editar Envio",seleccionado);
        }
    }

    // 3. Elimina pidiendo confirmación: el primer clic pregunta y el segundo elimina
    @FXML
    private void eliminarEnvio(){
        Envio seleccionado = tablaEnvio.getSelectionModel().getSelectedItem();
        if(seleccionado == null){
            lblMensaje.setText("Seleccione un envío de la tabla");
            return;
        }
        if(seleccionado != porEliminar){
            porEliminar = seleccionado;
            lblMensaje.setText("¿Eliminar " + seleccionado.getCodigo() + "? Pulse Eliminar otra vez para confirmar");
            return;
        }
        EnvioRepository.eliminar(seleccionado);
        todos.remove(seleccionado);
        porEliminar = null;
        lblMensaje.setText("");
        buscar();
    }
}
