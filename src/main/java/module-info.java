module EmpresaDeEnvios {
    requires java.sql;
    requires javafx.controls;
    requires javafx.fxml;

    opens EmpresaEnvios.app to javafx.fxml;
    opens EmpresaEnvios.controller to javafx.fxml;
    opens EmpresaEnvios.model to javafx.base;

    exports EmpresaEnvios.app;
    exports EmpresaEnvios.controller;
    exports EmpresaEnvios.model;
}
