package clases;

public class Apurado extends Empleado
{
    public Apurado(String nombre)
    {
        super(nombre);
    }

    @Override
    public boolean aceptarSubir(Micro m)
    {
        return true;
    }
}
