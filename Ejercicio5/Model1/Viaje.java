

/**
 * 
 */
public class Viaje {

    /**
     * Default constructor
     */
    public Viaje(String codigo, String destino, String fechaSalida, String fechaRegreso, double precio) {
        this.codigo = codigo;
        this.destino = destino;
        this.fechaSalida = fechaSalida;
        this.fechaRegreso = fechaRegreso;
        this.precio = precio;
    }

    /**
     * 
     */
    public String codigo;

    /**
     * 
     */
    public String destino;

    /**
     * 
     */
    public String fechaSalida;

    /**
     * 
     */
    public String fechaRegreso;

    /**
     * 
     */
    public double precio;

    /**
     * 
     */


    /**
     * @return
     */
    public String getCodigo() {
        // TODO implement here
        return codigo;
    }

    /**
     * @return
     */
    public double getPrecio() {
        // TODO implement here
        return precio;
    }

}