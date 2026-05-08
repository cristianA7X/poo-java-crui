package Clases;

public class Pared implements Superficie
{
    //Atributos
    private double base;
    private double altura;

    //Constructores
    public Pared(){}
    public Pared(double base, double altura)
    {
        this.base = base;
        this.altura = altura;
    }

    //Métodos


    @Override
    public double calcularArea() {
        return base * altura;
    }

    public double getBase()
    {return base;}
    public double getAltura()
    {return altura;}

    public void setBase(double base)
    {this.base = base;}
    public void setAltura(double altura)
    {this.altura = altura;}
}
