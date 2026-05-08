package clases;

import java.util.ArrayList;

public class Venta
{
    private ArrayList<Producto> productos;
    private double importeTotal;
    private IMetodoDePago metodoDePago;
    private String dia;

    public Venta(IMetodoDePago metodoDePago, String dia)
    {
        productos = new ArrayList<Producto>();
        this.metodoDePago = metodoDePago;
        this.dia = dia;
    }

    public void agregarProducto(Producto producto)
    {
        productos.add(producto);
    }

    public void quitarProducto(Producto producto)
    {
        productos.remove(producto);
    }

    public double getImporteTotal() {
        return importeTotal;
    }

    public void setImporteTotal(double importeTotal) {
        this.importeTotal = importeTotal;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public double calcularImporteParcial()
    {
        importeTotal = 0;
        for (int i = 0; i < productos.size(); i++)
        {
            importeTotal += productos.get(i).getPrecio();
        }
        return importeTotal;
    }

    public void verProductos()
    {
        for (Producto producto : productos)
        {
            IO.println(producto);
        }
    }

}
