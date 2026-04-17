

/**
 * 
 */
public class Proveedor {

    /**
     * Default constructor
     */
    public Proveedor(String nombre, String tlf, String direccion) {
        this.nombre = nombre;
        this.tlf = tlf;
        this.direccion = direccion;
    }

    /**
     * 
     */
    public String nombre;

    /**
     * 
     */
    public String tlf;

    /**
     * 
     */
    public String direccion;


    /**
     * @return
     */
    public String getDatosContacto() {
        // TODO implement here
        return "Nombre" + nombre + ", Telefono" + tlf + ", Direccion" + direccion;
    }

}