package EmpresaEnvios.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class EnvioRepository {

    // 1. Lee todos los envíos con los datos de su cliente
    public static ObservableList<Envio> getEnvios(){
        ObservableList<Envio> envios = FXCollections.observableArrayList();
        String sql = "select e.codigo, e.tipo, e.costo_base, e.estado, c.id, c.nombre, c.telefono " +
                "from envios e join clientes c on e.cliente_id = c.id";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
            while(rs.next()){
                Cliente cliente = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("telefono")
                );
                String codigo = rs.getString("codigo");
                String tipo = rs.getString("tipo");
                int costoBase = rs.getInt("costo_base");
                String estado = rs.getString("estado");

                // Según el tipo se crea un Documento o un Paquete
                if(tipo.equals("Documento")){
                    envios.add(new Documento(codigo, cliente, tipo, costoBase, estado));
                }else{
                    envios.add(new Paquete(codigo, cliente, tipo, costoBase, estado));
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return envios;
    }

    // 2. Guarda un envío; si el cliente no existe, lo registra primero
    public static boolean agregar(Envio envio){
        String sqlBuscar = "select id from clientes where nombre = ?";
        String sqlCliente = "insert into clientes (nombre, telefono) values (?, ?)";
        String sqlEnvio = "insert into envios (codigo, cliente_id, tipo, costo_base, estado) values (?, ?, ?, ?, ?)";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement psBuscar = conn.prepareStatement(sqlBuscar);
            PreparedStatement psCliente = conn.prepareStatement(sqlCliente, Statement.RETURN_GENERATED_KEYS);
            PreparedStatement psEnvio = conn.prepareStatement(sqlEnvio)){

            // 1. Buscar si el cliente ya existe
            int clienteId = 0;
            psBuscar.setString(1, envio.getCliente().getNombre());
            try(ResultSet rs = psBuscar.executeQuery()){
                if(rs.next()){
                    clienteId = rs.getInt("id");
                }
            }

            // 2. Si no existe, registrarlo y recuperar su id
            if(clienteId == 0){
                psCliente.setString(1, envio.getCliente().getNombre());
                psCliente.setString(2, envio.getCliente().getTelefono());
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
            psEnvio.setString(5, envio.getEstado());
            return psEnvio.executeUpdate() > 0;
        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    // 3. Modifica un envío existente (el código no se edita)
    public static boolean actualizar(Envio envioEditado){
        String sql = "update envios set tipo = ?, costo_base = ?, estado = ? where codigo = ?";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, envioEditado.getTipoEnvio());
            stmt.setInt(2, envioEditado.getCostoBase());
            stmt.setString(3, envioEditado.getEstado());
            stmt.setString(4, envioEditado.getCodigo());
            return stmt.executeUpdate() > 0;
        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    // 4. Borra un envío por su código
    public static boolean eliminar(Envio envio){
        String sql = "delete from envios where codigo = ?";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, envio.getCodigo());
            return stmt.executeUpdate() > 0;
        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }
}
