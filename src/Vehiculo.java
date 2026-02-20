public class Vehiculo {

   // atrivutos

   private String modelo;
   private String nunmotor;
   private String serial;

    // constructor

    public Vehiculo() {

    }

   // CONSTRUCTOR

    public Vehiculo(String modelo, String nunmotor, String serial) {
        this.modelo = modelo;
        this.nunmotor = nunmotor;
        this.serial = serial;
    }


    // GETER - SETER


    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getNunmotor() {
        return nunmotor;
    }

    public void setNunmotor(String nunmotor) {
        this.nunmotor = nunmotor;
    }

    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    // TO STRING


    @Override
    public String toString() {
        return "Vehiculo{" +
                "modelo='" + modelo + '\'' +
                ", nunmotor='" + nunmotor + '\'' +
                ", serial='" + serial + '\'' +
                '}';
    }

    // METODOS PROPIOS

    public void arrancarCarro(){ // void = vacio
        System.out.print("SOY UN CARRO Y VOY A ARRANCAR");
    }


}

