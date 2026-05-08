package clases;

public class Claustrofobico extends Empleado
{
    final int VOLUMEN_QUE_SOPORTA = 120;

    public Claustrofobico(String nombre)
    {
        super(nombre);

    }

    @Override
    public boolean aceptarSubir(Micro m)
    {
        if(m.getVolumen() > VOLUMEN_QUE_SOPORTA)
            return true;
        else
            return false;
    }
}
