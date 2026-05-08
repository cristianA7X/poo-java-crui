package clases;

import java.util.ArrayList;
import java.util.List;

public class Administracion
{
    private List<Empleado> empleados;

    public Administracion()
    {
        empleados = new ArrayList<Empleado>();
    }

    public void agregarEmpleado(Empleado e)
    {
        empleados.add(e);
    }

    public void generarRecibos()
    {
        IO.println("------GENERANDO RECIBOS------");
        for (var empleado : empleados)
        {
            empleado.imprimirRecibo();
        }
    }
}
