package herencia.clases;

public class Guardia extends Persona
{
    private String sectorAsignado;
    private String turno;

    public Guardia(){}
    public Guardia(String nombre, String apellido, String dni,
                   String sectorAsignado, String turno)
    {
        super(nombre, apellido, dni);
        this.sectorAsignado=sectorAsignado;
        this.turno=turno;
    }

    public String getSectorAsignado() {return sectorAsignado;}
    public String getTurno() {return turno;}

    public void setSectorAsignado(String sectorAsignado) {this.sectorAsignado = sectorAsignado;}
    public void setTurno(String turno) {this.turno = turno;}
}
