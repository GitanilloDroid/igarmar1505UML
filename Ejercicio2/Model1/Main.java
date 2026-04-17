public class Main {
    public static void main(String[] args) {
        Persona p = new Persona("Juan","Mendez","Manolitez", "21-2-1967", h,"1");

        p.addPuesto(new PuestoTrabajo("Programador", "2020", "2022", 2000));
        p.addPuesto(new PuestoTrabajo("Analista", "2022", "2024", 2500));

        System.out.println(p.puestos.size());
    }
}