package clases;

public class BilleteraVirtual implements IMetodoDePago
{
    private String nombre;
    private double porcentajeComision;

    public BilleteraVirtual(String nombre, double comision)
    {
        this.nombre = nombre;
        this.porcentajeComision = comision;
    }

    @Override
    public double calcularImporteFinal(double importe)
    {
        if(nombre.equalsIgnoreCase("mercadopago"))
        {
            double comision = porcentajeComision * importe / 100;
            return importe + comision ;
        }
        return importe;
    }
}
