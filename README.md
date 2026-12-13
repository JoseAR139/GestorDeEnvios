# EmpresaDeEnvios

## Descripción
Aplicación de escritorio desarrollada en JavaFX para administrar clientes y envíos de una empresa. Permite registrar, consultar, buscar, filtrar, editar y eliminar envíos almacenados en una base de datos MySQL.

## Funcionalidades
- Registrar un envío con código, cliente remitente, teléfono, tipo y costo base.
- Registrar automáticamente un cliente si no existe otro con el mismo nombre.
- Mostrar envíos en una tabla con código, cliente, tipo, estado y costo base.
- Buscar por código del envío o nombre del cliente.
- Filtrar por tipo: Todos, Documento o Paquete.
- Editar el tipo, costo base y estado de un envío. El código y el cliente no se modifican al editar.
- Eliminar un envío con confirmación mediante un segundo clic.
- Gestionar estados: **Recibido**, **En ruta** y **Entregado**. Los envíos nuevos comienzan en Recibido.
- Validar código con formato `ENV-0001`, nombre obligatorio, teléfono de 9 dígitos numéricos y costo base numérico mayor que cero.

## Cálculo de costos
El modelo utiliza herencia y polimorfismo:

| Tipo | Cálculo |
| --- | --- |
| Envío general | Costo base |
| Documento | Costo base + $500 (sello y registro) |
| Paquete | Costo base + $1.500 (manipulación) |

> **Observación técnica:** al leer los registros desde MySQL, `EnvioRepository` actualmente crea objetos `Envio` en lugar de `Documento` o `Paquete`. Para que el cálculo específico de cada tipo se conserve después de consultar la base de datos, se debe ajustar esa carga.

## Tecnologías y requisitos
- **Java 25**, según la configuración de compilación de Maven.
- **JavaFX 21.0.2** (`javafx-controls` y `javafx-fxml`).
- **Maven**, para dependencias y ejecución.
- **MySQL** y **MySQL Connector/J 8.3.0**.
- **phpMyAdmin**, utilizado para visualizar y exportar el esquema relacional.

## Base de datos
Base de datos: `empresaenvios`.

**Tabla `clientes`**
- `id`: clave primaria, entero autoincremental.
- `nombre`: VARCHAR(80).
- `telefono`: VARCHAR(9).

**Tabla `envios`**
- `codigo`: clave primaria, VARCHAR(10).
- `cliente_id`: clave foránea hacia `clientes.id`.
- `tipo`: VARCHAR(30).
- `costo_base`: entero.
- `estado`: VARCHAR(20).

La relación es **uno a muchos (1:N)**: un cliente puede tener varios envíos y cada envío corresponde a un cliente.

El modelo entidad-relación está documentado en `empresaenvios.pdf`.

## Organización del código
- `MainApp`: inicia la aplicación y muestra `lista-view.fxml`.
- `AppNavigator`: abre las vistas JavaFX y pasa el envío seleccionado al formulario de edición.
- `ListaController`: muestra, busca, filtra, edita y elimina envíos.
- `FormController`: registra y edita envíos, y valida los datos ingresados.
- `Cliente`: representa al cliente.
- `ValorEnvio`: almacena el costo base.
- `Calculable`: define el método `calcularCosto()`.
- `Envio`: contiene los datos comunes de un envío.
- `Documento` y `Paquete`: especializan el cálculo del costo.
- `EnvioRepository`: realiza operaciones SQL sobre `clientes` y `envios`.
- `Conexion`: abre una conexión JDBC a MySQL mediante `DriverManager`.

## Cómo ejecutar el proyecto
1. Instala un JDK compatible con la configuración del proyecto (**Java 25**) y Maven, o utiliza el Maven integrado en IntelliJ IDEA.
2. Inicia MySQL y crea o importa la base de datos `empresaenvios` con las tablas y la relación descritas arriba.
3. Comprueba que MySQL esté disponible en `localhost:3306` y que exista la base `empresaenvios`. En `Conexion.java`, la conexión JDBC usa `jdbc:mysql://localhost:3306/empresaenvios`, usuario `root` y contraseña vacía. Ajusta el usuario y la contraseña según tu instalación. **No publiques credenciales reales en GitHub.**
4. Abre la carpeta del proyecto en IntelliJ IDEA y deja que Maven descargue las dependencias del `pom.xml`.
5. Desde la terminal ubicada en la raíz del proyecto, ejecuta:

   ```bash
   mvn clean javafx:run
   ```

6. La aplicación inicia en la pantalla **Listado de Envíos**.
