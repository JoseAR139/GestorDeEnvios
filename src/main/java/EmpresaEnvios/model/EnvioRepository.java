package EmpresaEnvios.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class EnvioRepository {

    // 1. Lee todos los envíos de la base, con el nombre de su cliente
    public static ObservableList<Envio> getEnvios(){
        ObservableList<Envio> envios = FXCollections.observableArrayList();
        String sql = "select e.codigo, c.nombre, e.tipo, e.costo_base " +
                     "from envios e join clientes c on e.cliente_id = c.id";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
            while(rs.next()){
                envios.add(new Envio(
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        rs.getString("tipo"),
                        rs.getInt("costo_base")
                ));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return envios;
    }

    // 2. Guarda un envío nuevo (el estado queda en 'Recibido' por defecto)
    public static void agregar(Envio envio){
        String sql = "insert into envios (codigo, cliente_id, tipo, costo_base) " +
                     "values (?, (select id from clientes where nombre = ?), ?, ?)";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, envio.getCodigo());
            stmt.setString(2, envio.getClienteRemitente());
            stmt.setString(3, envio.getTipoEnvio());
            stmt.setInt(4, envio.getCostoBase());
            stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    // 3. Modifica un envío existente (el código no se edita)
    public static void actualizar(Envio envioEditado){
        String sql = "update envios set tipo = ?, costo_base = ? where codigo = ?";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, envioEditado.getTipoEnvio());
            stmt.setInt(2, envioEditado.getCostoBase());
            stmt.setString(3, envioEditado.getCodigo());
            stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    // 4. Borra un envío por su código
    public static void eliminar(Envio envio){
        String sql = "delete from envios where codigo = ?";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, envio.getCodigo());
            stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
