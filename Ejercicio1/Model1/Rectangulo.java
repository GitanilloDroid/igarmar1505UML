

/**
 * 
 */
public class Rectangulo extends Cuadrilatero{

    /**
     * Default constructor
     */
    public Rectangulo(String color, double base, double altura, double longitud) {
        super(color, longitud);
        this.base = base;
        this.altura = altura;
    }

    /**
     * 
     */
    public String color;

    /**
     * 
     */
    public double base;

    /**
     * 
     */
    public double altura;

}