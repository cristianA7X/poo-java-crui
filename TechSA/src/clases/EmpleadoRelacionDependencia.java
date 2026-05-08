package clases;

public class EmpleadoRelacionDependencia extends Empleado
{

    public EmpleadoRelacionDependencia(String nombre, String dni, double sueldo)
    {
        super(nombre, dni, sueldo);
    }

    @Override
    public double calcularSueldo()
    {
        double descuento = sueldo * 0.2;
        return sueldo - descuento;
    }
}
