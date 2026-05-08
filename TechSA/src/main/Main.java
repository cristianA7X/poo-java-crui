import clases.Administracion;
import clases.EmpleadoRelacionDependencia;
import clases.Vendedor;

void main()
{
    var administracion = new Administracion();
    var empleado1 = new Vendedor("Zacarias", "42696969", 120, 100);
    var empleado2 = new EmpleadoRelacionDependencia("Beto", "42666888", 100);
    administracion.agregarEmpleado(empleado1);
    administracion.agregarEmpleado(empleado2);

    administracion.generarRecibos();
}