

/**
 * 
 */
public class Guia {

    /**
     * Default constructor
     */
    public Guia(String nombre, String aps, String cedula, String telefono, String especialidad) {
        this.nombre = nombre;
        this.aps = aps;
        this.cedula = cedula;
        this.telefono = telefono;
        this.especialidad = especialidad;
    }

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
    public String cedula;

    /**
     * 
     */
    public String telefono;

    /**
     * 
     */
    public String especialidad;


    /**
     * @return
     */
    public String getTelefono() {
        // TODO implement here
        return this.telefono;
    }

    /**
     * @return
     */
    public String getEspecialidad() {
        // TODO implement here
        return this.especialidad;
    }

}