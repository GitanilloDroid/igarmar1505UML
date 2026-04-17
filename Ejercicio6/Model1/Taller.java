

/**
 * 
 */
public class Taller {

    /**
     * Default constructor
     */
    public Taller(String nombre, String cif, String tlf, String direccion) {
        this.nombre = nombre;
        this.cif = cif;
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
    public String cif;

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
    public String getNombre() {
        // TODO implement here
        return this.nombre;
    }

    /**
     * @return
     */
    public String getCif() {
        // TODO implement here
        return this.cif;
    }

    /**
     * @return
     */
    public String getTlf() {
        // TODO implement here
        return this.tlf;
    }

    /**
     * @return
     */
    public String getDireccion() {
        // TODO implement here
        return this.direccion;
    }

}