package clases;

public class Vendedor extends Empleado
{
    private double ventaMensual;
    public Vendedor(String nombre, String dni, double sueldo, double ventaMensual)
    {
        super(nombre, dni, sueldo);
        this.ventaMensual = ventaMensual;
    }

    @Override
    public double calcularSueldo()
    {
        double comision = ventaMensual * 0.1;
        return sueldo + comision;
    }

    public double getVentaMensual() {return ventaMensual;}

    public void setVentaMensual(double ventaMensual) {this.ventaMensual = ventaMensual;}
}
