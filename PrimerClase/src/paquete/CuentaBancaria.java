package paquete;

public class CuentaBancaria
{
    //atributos
    String titular;
    double saldo;

    //constructor/es
    public CuentaBancaria() {}

    public CuentaBancaria(String titular)
    {
        this.titular = titular;
        this.saldo = 0;
    }

    //metodos
    void depositar(double valor)
    {
        this.saldo += valor;
    }

    void retirar(double valor)
    {
        if(this.saldo < valor)
            System.out.println("Saldo insuficiente");
        else
            this.saldo -= valor;
    }


    void transferir(CuentaBancaria a, CuentaBancaria b, double valor)
    {
        if(a.saldo< valor)
            System.out.println("Saldo insuficiente");
        else
        {
            a.depositar(valor);
            b.retirar(valor);
        }
    }
}
