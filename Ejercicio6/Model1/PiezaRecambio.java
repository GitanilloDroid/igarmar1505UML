

/**
 * 
 */
public class PiezaRecambio {

    /**
     * Default constructor
     */
    public PiezaRecambio(String codigo, double precioCompra, double precioVenta) {
        this.codigo = codigo;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
    }

    /**
     * 
     */
    public String codigo;

    /**
     * 
     */
    public double precioCompra;

    /**
     * 
     */
    public double precioVenta;



    /**
     * @return
     */
    public void modificarPrecioCompra(double newPrecioC) {
        // TODO implement here
        this.precioCompra = newPrecioC;
    }

    /**
     * @return
     */
    public void modificarPrecioVenta(double newPrecioV) {
        // TODO implement here
        this.precioVenta = newPrecioV;
    }

    /**
     * @return
     */
    public void comprar() {
        // TODO implement here
        
    }

    /**
     * @return
     */
    public void vender() {
        // TODO implement here
        
    }

}