import Clases.Pared;
import Clases.Superficie;

static double metroCuadrado = 4500;
void main()
{
    var pared = new Pared(4,10);
    double superficie = pared.calcularArea();
    double precioTotal = superficie * metroCuadrado;
    IO.println("La superficie es: " + superficie + "cm²");
    IO.println("El coste total de pintar la pared es: " + precioTotal + "USD");
}