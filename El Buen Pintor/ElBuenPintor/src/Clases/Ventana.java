package Clases;

public class Ventana implements Superficie
{
    //Atributos
    private double radio;

    //Constructores
    public Ventana(){}
    public Ventana(double radio)
    {
        this.radio = radio;
    }

    //Métodos
    @Override
    public double calcularArea()
    {
        return Math.PI * Math.pow(radio,2);
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

}
