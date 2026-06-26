package Controlador;

import java.util.List;

public interface IConsultas {
    boolean registrar(String nombre, String apellido, String usuario, String contrasena, String email, String telefono, String edad, String fechaNacimiento);
    boolean autenticacion(String usuario, String contrasena);
    List<String> obtenerUsuarios();
    boolean agregarFavorita(int usuarioId, String receta);
    List<String> obtenerFavoritas(int usuarioId);

    public int obtenerUsuarioId(String usuario);
}
