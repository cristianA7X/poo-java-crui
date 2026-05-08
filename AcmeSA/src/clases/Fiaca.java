package clases;

public class Fiaca extends Empleado
{
    public Fiaca(String nombre)
    {
        super(nombre);
    }

    @Override
    public boolean aceptarSubir(Micro m)
    {
        if(m.getAsientos() > 0)
            return true;
        else
            return false;
    }
}
