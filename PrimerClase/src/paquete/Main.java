void main()
{
    Scanner sc = new Scanner(System.in);
    int num1;
    int num2;
    System.out.print("Ingrese su nombre: ");
    String nombre;


    nombre = sc.nextLine();
    System.out.println("Ingrese el valor de 2 enteros");
    num1 = Integer.parseInt(sc.nextLine());
    num2 = Integer.parseInt(sc.nextLine());

    System.out.println(num1 + num2);
}