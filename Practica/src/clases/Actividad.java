package clases;

public abstract class Actividad
{
    protected int codigo;

    public Actividad(int codigo)
    {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }
}
