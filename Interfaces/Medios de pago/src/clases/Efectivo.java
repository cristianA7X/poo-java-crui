package clases;

public class Efectivo implements IMetodoDePago
{
    private String moneda;

    public Efectivo(String moneda)
    {
        this.moneda = moneda;
    }

    @Override
    public double calcularImporteFinal(double importe)
    {
        return importe;
    }


}
