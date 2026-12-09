package EmpresaEnvios.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class EnvioRepository {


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

    public static void agregar(Envio envio, String telefono){
        String sqlBuscar = "select id from clientes where nombre = ?";
        String sqlCliente = "insert into clientes (nombre, telefono) values (?, ?)";
        String sqlEnvio = "insert into envios (codigo, cliente_id, tipo, costo_base) values (?, ?, ?, ?)";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement psBuscar = conn.prepareStatement(sqlBuscar);
            PreparedStatement psCliente = conn.prepareStatement(sqlCliente, Statement.RETURN_GENERATED_KEYS);
            PreparedStatement psEnvio = conn.prepareStatement(sqlEnvio)){

            // 1. Buscar si el cliente ya existe
            int clienteId = 0;
            psBuscar.setString(1, envio.getClienteRemitente());
            try(ResultSet rs = psBuscar.executeQuery()){
                if(rs.next()){
                    clienteId = rs.getInt("id");
                }
            }

            // 2. Si no existe, registrarlo y recuperar su id
            if(clienteId == 0){
                psCliente.setString(1, envio.getClienteRemitente());
                psCliente.setString(2, telefono);
                psCliente.executeUpdate();
                try(ResultSet claves = psCliente.getGeneratedKeys()){
                    if(claves.next()){
                        clienteId = claves.getInt(1);
                    }
                }
            }

            // 3. Guardar el envío con el id del cliente
            psEnvio.setString(1, envio.getCodigo());
            psEnvio.setInt(2, clienteId);
            psEnvio.setString(3, envio.getTipoEnvio());
            psEnvio.setInt(4, envio.getCostoBase());
            psEnvio.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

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
