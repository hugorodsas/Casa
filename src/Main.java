public class Main {
    public static void main(String[] args) {
    //Creamos las clases de casa en el main
        Casa casa = new Casa("Calle Mayor 25");

        Casa.Habitacion habitacion =
                casa.new Habitacion("Salon");


        habitacion.imprimir();

        System.out.println();

        Casa.Constructora constructora =
                new Casa.Constructora("Obras Sur");

        constructora.imprimir();

    }
}
