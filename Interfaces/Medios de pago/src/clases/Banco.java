package clases;

public class Banco implements IMetodoDePago
{
    private String nombre;
    private double porcentajeDescuento;
    private String dia;

    public Banco(String nombre, double porcentajeDescuento, String dia)
    {
        this.nombre = nombre;
        this.porcentajeDescuento = porcentajeDescuento;
        this.dia = dia;
    }


    @Override
    public double calcularImporteFinal(double importe)
    {
        double descuento = porcentajeDescuento * importe / 100;
        if (dia.equalsIgnoreCase(Dia.LUNES))
            return importe - descuento;
        else
            return importe;
    }
}
