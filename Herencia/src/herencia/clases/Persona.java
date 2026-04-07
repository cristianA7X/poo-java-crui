package herencia.clases;

public class Persona
{
    protected String nombre;
    protected String apellido;
    protected String dni;

    public Persona(String nombre, String apellido, String dni)
    {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
    }
    public Persona(){}

    public String getNombre() {return nombre;}
    public String getApellido() {return apellido;}
    public String getDni() { return dni;}

    public void setNombre(String nombre) {this.nombre = nombre;}
    public void setApellido(String apellido) {this.apellido = apellido;}
    public void setDni(String dni) {this.dni = dni;}
}
