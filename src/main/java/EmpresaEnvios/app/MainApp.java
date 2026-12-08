package EmpresaEnvios.app;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application{
    @Override
    public void init(){
        System.out.println("init(): Inicio de aplicación");
    }
    @Override
    public void start(Stage primaryStage){
        AppNavigator.setStage(primaryStage);
        AppNavigator.showView("lista-view.fxml","Listado de clinica");
    }
    @Override
    public void stop(){
        System.out.println("stop(): cerrando aplicación");
    }
    public static void main(String[] args){
        launch(args);
    }
}
