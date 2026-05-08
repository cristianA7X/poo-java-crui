package clases;

import java.util.ArrayList;

public class Micro
{
    //Atributos
    private int asientos;
    private int dePie;
    private double volumen;
    private ArrayList<Empleado> pasajeros;

    //Constructor

    public Micro(int asientos, int dePie, double volumen) {
        this.asientos = asientos;
        this.dePie = dePie;
        this.volumen = volumen;
        pasajeros = new ArrayList<Empleado>();
    }

    //Metodos
    public void agregarEmpleado(Empleado e)
    {
        if(e.aceptarSubir(this))
        {
            pasajeros.add(e);
            asientos--;

            if(asientos < 1);
            {
                dePie--;
                asientos = 0;
            }
        }
    }

    public void sacarEmpleado(Empleado e)
    {
        pasajeros.remove(e);
    }

    public void mostrarEmpleados()
    {
        int orden = 1;
        IO.println("Empleados en el micro:");
        for (var empleado : pasajeros)
        {
            IO.println(orden + empleado.nombre);
            orden++;
        }
    }

    public int getAsientos() {
        return asientos;
    }

    public int getDePie() {
        return dePie;
    }

    public double getVolumen() {
        return volumen;
    }

}