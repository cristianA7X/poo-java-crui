import clases.*;

void main()
{
    String dia = "lunes";
    var p = new Producto(2300, "Coca-cola");
    var pago = new Banco(" Banco Sol", 10, dia);


    var venta = new Venta(pago,dia);

    venta.agregarProducto(p);
    venta.agregarProducto(p);

    venta.verProductos();
    double v = venta.calcularImporteParcial();
    double metodoPago = pago.calcularImporteFinal(v);
    IO.println("El importe final es " + metodoPago);

}