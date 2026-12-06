package EmpresaEnvios.app;

import EmpresaEnvios.model.Envio;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import EmpresaEnvios.controller.FormController;
import EmpresaEnvios.model.Envio;

public class AppNavigator {
    private static Stage mainStage;
    public static void setStage(Stage stage) { mainStage = stage; }
    public static void showView(String fxml, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(AppNavigator.class.getResource("/view/" + fxml));
            Parent root = loader.load();
            mainStage.setTitle(title);
            mainStage.setScene(new Scene(root, 700, 450));
            mainStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void showViewWithData(String fxml, String title, Envio envio) {
        try {
            FXMLLoader loader = new FXMLLoader(AppNavigator.class.getResource("/view/" + fxml));
            Parent root = loader.load();
            //
            FormController controller = loader.getController();
            controller.initData(envio);
            //
            mainStage.setTitle(title);
            mainStage.setScene(new Scene(root, 700, 450));
            mainStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
}
