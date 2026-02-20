import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // clase - objeto - instancia

        Scanner teclado = new Scanner(System.in);



        Vehiculo v1 = new Vehiculo();
     v1.setModelo("Mazda");
     v1.setNunmotor("abc123");
     v1.setSerial("abc123456789");

     System.out.println(v1.toString());

     Vehiculo v2 = new Vehiculo("ford","v8.5","2008");

     System.out.print(v2.toString());

    // CREAR OBJETO POR DATOS INGRESADOS POR EL USARIO

        Vehiculo v3 = new Vehiculo();
        System.out.println("INGRESE MODELO DE VEHICULO");
        v3.setModelo(teclado.next());

        System.out.println("INGRESE NUMERO DE LMOTOR DE VEHICULO");
        v3.setNunmotor(teclado.next());

        System.out.println("INGRESE NUM DE SERIAL  DE VEHICULO");
        v3.setSerial(teclado.next());

        System.out.println(v3.toString());



    }
}