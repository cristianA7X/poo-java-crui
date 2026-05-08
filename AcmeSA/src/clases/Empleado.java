package clases;

public abstract class Empleado
{
    //Atributos
    protected String nombre;
    protected boolean esJefe;

    //Constructor
    public Empleado(String nombre)
    {
        this.nombre = nombre;
    }

    //Metodos
    public boolean isEsJefe() {
        return esJefe;
    }

    public void validarJefe()
    {
        IO.println("Es jefe??");
        IO.println("1. Si");
        IO.println("2. No");

        int opcion = Integer.parseInt(IO.readln());
        if(opcion == 1)
            esJefe = true;
        else if(opcion == 2)
            esJefe = false;
        else
            IO.println("Opcion inválida.");
    }

    public abstract boolean aceptarSubir(Micro m);

}
