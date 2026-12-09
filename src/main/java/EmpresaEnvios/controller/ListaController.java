package EmpresaEnvios.controller;

import EmpresaEnvios.model.Envio;
import EmpresaEnvios.model.EnvioRepository;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import EmpresaEnvios.app.AppNavigator;

public class ListaController {
    @FXML private TableView<Envio> tablaEnvio;
    @FXML private TableColumn<Envio,String> colCodigo;
    @FXML private TableColumn<Envio,String> colClienteRemitente;
    @FXML private TableColumn<Envio,String> colTipoEnvio;
    @FXML private TableColumn<Envio,Integer> colCostobase;

    @FXML
    public void initialize(){
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colClienteRemitente.setCellValueFactory(new PropertyValueFactory<>("clienteRemitente"));
        colTipoEnvio.setCellValueFactory(new PropertyValueFactory<>("tipoEnvio"));
        colCostobase.setCellValueFactory(new PropertyValueFactory<>("costoBase"));

        tablaEnvio.setItems(EnvioRepository.getEnvios());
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
    @FXML
    private void eliminarEnvio(){
        Envio seleccionado = tablaEnvio.getSelectionModel().getSelectedItem();
        if(seleccionado != null){
            EnvioRepository.eliminar(seleccionado);
            tablaEnvio.getItems().remove(seleccionado);
        }
    }
}
