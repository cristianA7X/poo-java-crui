package clases;

public class TarjetaDebito implements IMetodoDePago
{
    private double recargo;

    public TarjetaDebito(double recargo)
    {
        this.recargo = recargo;
    }

    @Override
    public double calcularImporteFinal(double importe)
    {
        return importe + recargo;
    }
}
