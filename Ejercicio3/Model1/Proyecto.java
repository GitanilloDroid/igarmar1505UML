import java.util.ArrayList;

/**
 * 
 */
public class Proyecto {

    /**
     * Default constructor
     */
    public Proyecto(String fechaIn, String fechaFin, String descripcion) {
        this.fechaIn = fechaIn;
        this.fechaFin = fechaFin;
        this.descripcion = descripcion;
    }

    ArrayList<Empleado> empleados = new ArrayList<>();
    Lugar lugar;

    public Proyecto(String descripcion) {
        this.descripcion = descripcion;
    }

    public void addEmpleado(Empleado e) {
        empleados.add(e);
        e.proyecto = this;
    }

    public void setLugar(Lugar l) {
        this.lugar = l;
    }
    /**
     * 
     */
    public String fechaIn;

    /**
     * 
     */
    public String fechaFin;

    /**
     * 
     */
    public String descripcion;



}