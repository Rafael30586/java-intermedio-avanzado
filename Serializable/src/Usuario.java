import java.io.Serializable;

public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L; // Este atributo indica la versión de la clase, si en algún momento queremos serializar esta clase y agregamos o quitamos un atributo, debemos cambiar el número de versión
    private String nombre;
    private String apellido;
    private transient String contrasena; // La palabra transient evita que este atributo se serialice

    public Usuario() {
        this.nombre = "";
        this.apellido = "";
    }

    public Usuario(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
