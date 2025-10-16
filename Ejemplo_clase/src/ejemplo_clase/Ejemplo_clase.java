package ejemplo_clase;

public class Ejemplo_clase {
    public static void main(String[] args) {
        UsuarioDAO dao = new UsuarioDAO();

        // Insertar usuario
        Usuario nuevo = new Usuario(1, "Fabian Vargas", "fabian@correo.com");
        dao.insertarUsuario(nuevo);

        // Actualizar usuario
        Usuario actualizado = new Usuario(1, "Hansel Vargas", "hansel@correo.com");
        dao.actualizarUsuario(actualizado);

        // Eliminar usuario
        dao.eliminarUsuario(1);
    }
}


