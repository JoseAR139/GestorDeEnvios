module EmpresaDeEnvios {
    requires java.sql;
    requires javafx.base;

    opens EmpresaEnvios.app to javafx.fxml;
    opens EmpresaEnvios.controller to javafx.fxml;
    opens EmpresaEnvios.model to javafx.base;

    exports EmpresaEnvios.app;
    exports EmpresaEnvios.controller;
    exports EmpresaEnvios.model;
}