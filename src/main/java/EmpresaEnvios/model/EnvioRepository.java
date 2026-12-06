package EmpresaEnvios.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class EnvioRepository {
    public static final ObservableList<Envio> envios =
            FXCollections.observableArrayList(
                    new Envio(1,"jos","Local",3000)
            );
    public static ObservableList<Envio> getEnvios(){
        ObservableList<Envio> Envios = FXCollections.observableArrayList();
        String sql = "select id, clienteRemitente, tipoEnvio, costoBase from clinica";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
            while(rs.next()){
                Envios.add(new Envio(
                        rs.getInt("id"),
                        rs.getString("clienteRemitente"),
                        rs.getString("tipoEnvio"),
                        rs.getInt("valor")
                ));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return envios;
    }
    public static void agregar(Envio envio){
        String sql = "insert into envio (clienteRemitente,tipoEnvio,costoBase) values(?,?,?)";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

            stmt.setString(1,envio.getClienteRemitente());
            stmt.setString(2,envio.getTipoEnvio());
            stmt.setInt(3,envio.getCostoBase());
            stmt.executeUpdate();
            try(ResultSet keys = stmt.getGeneratedKeys()){
                if(keys.next()){
                    envio.setId(keys.getInt(1));
                }
            }

        }catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static void actualizar(Envio envioEditado){
        String sql = "update envio set clienteRemitente = ?,tipoEnvio= ?, costoBase = ? where id = ?";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1,envioEditado.getClienteRemitente());
            stmt.setString(2,envioEditado.getTipoEnvio());
            stmt.setInt(3,envioEditado.getCostoBase());
            stmt.setInt(4,envioEditado.getId());

            stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    public static void eliminar(Envio envio){
        String sql = "delete from envio where id = ?";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt  = conn.prepareStatement(sql)){
            stmt.setInt(1,envio.getId());
            stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
