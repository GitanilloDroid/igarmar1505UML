public class MainProyecto {
    public static void main(String[] args) {
        Proyecto p = new Proyecto("App móvil");

        Empleado e1 = new Empleado("Luis", "Jimenez", "Arquitecto");
        Empleado e2 = new Empleado("Ana", "Fuentes", "Planificador");

        p.addEmpleado(e1);
        p.addEmpleado(e2);

        Lugar l = new Lugar(1, "C/ America", "Almeria", "Almeria");
        p.setLugar(l);

        System.out.println(p.empleados.size());
    }
}