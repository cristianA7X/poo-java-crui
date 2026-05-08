package clases;

public class Curso
{
    private String nombre;
    private int cupo;

    public Curso(String nombre, int cupo)
    {
        this.nombre = nombre;
        this.cupo = cupo;
    }

    public String getNombre()
    {
        return nombre;
    }

    public int getCupo()
    {
        return cupo;
    }

    public void setCupo(int cupo)
    {
        this.cupo = cupo;
    }

    public String toString()
    {
        return nombre + " - Cupo: " + cupo;
    }
}
