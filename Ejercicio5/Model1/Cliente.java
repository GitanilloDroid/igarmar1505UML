

/**
 * 
 */
public class Cliente {

    /**
     * Default constructor
     */
    public Cliente(String nombre, String aps, String dni, String telefono) {
        this.nombre = nombre;
        this.aps = aps;
        this.dni = dni;
        this.telefono = telefono;
    }

    private Viaje v;

    /**
     * 
     */
    public String nombre;

    /**
     * 
     */
    public String aps;

    /**
     * 
     */
    public String dni;

    /**
     * 
     */
    public String telefono;


    /**
     * @return
     */
    public String getTelefono() {
        // TODO implement here
        return telefono;
    }

    /**
     * @return
     */
    public Viaje getViaje() {
        // TODO implement here
        return v;
    }

    

}