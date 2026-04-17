import java.util.ArrayList;

/**
 * 
 */
public class Persona {

    /**
     * Default constructor
     */
    public Persona(String nombre, String ap1, String ap2, String fechaNacimiento, char sexo, String numId) {
        this.nombre = nombre;
        this.ap1 = ap1;
        this.ap2 = ap2;
        this.fechaNacimiento = fechaNacimiento;
        this.sexo = sexo;
        this.numID = numId;
    }

    ArrayList<PuestoTrabajo> puestos;


    public void addPuesto(PuestoTrabajo p){
        puestos.add(p);
    }
    /**
     * 
     */
    public String nombre;

    /**
     * 
     */
    public String ap1;

    /**
     * 
     */
    public String ap2;

    /**
     * 
     */
    public String fechaNacimiento;

    /**
     * 
     */
    public char sexo;

    /**
     * 
     */
    public String numID;


}