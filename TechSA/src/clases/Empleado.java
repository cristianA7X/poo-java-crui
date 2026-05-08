package clases;

public abstract class Empleado
{
    protected String nombre;
    protected String dni;
    protected double sueldo;

    public Empleado(String nombre, String dni, double sueldo)
    {
        this.nombre = nombre;
        this.dni = dni;
        this.sueldo = sueldo;
    }

    public abstract double calcularSueldo();

    public void imprimirRecibo()
    {
        double sueldoFinal = calcularSueldo();
        IO.println("Nombre: " + nombre);
        IO.println("DNI: " + dni);
        IO.println("Sueldo: " + sueldoFinal);
    }
}
