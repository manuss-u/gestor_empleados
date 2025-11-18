
package gestorempleados;

public class Empleado {
    
    private int idempleado;
    private String apellido;
    private String nombre;
    private String direccion;
    private String email;

    // Constructor vacío
    public Empleado() {
    }

    // Constructor completo
    public Empleado(int id, String ap, String nom, String dir, String em) {
        this.idempleado = id;
        this.apellido = ap;
        this.nombre = nom;
        this.direccion = dir;
        this.email = em;
    }

    // Getters y setters
    public int getIdempleado() { return idempleado; }
    public void setIdempleado(int idempleado) { this.idempleado = idempleado; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
}
