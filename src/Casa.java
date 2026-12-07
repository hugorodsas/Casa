public class Casa {
    //Creamos la variable y el constructor
    private String direccion;

    public Casa(String direccion) {
        this.direccion = direccion;
    }
    //Creamso la clase no estatica anidada Habitacion
    public class Habitacion {
        private String nombre;

        public Habitacion(String nombre) {
            this.nombre = nombre;
        }

        public void imprimir() {
            System.out.println("Habitacion: " + nombre);
            System.out.println("Direccion de la casa: " + direccion);
        }
    }
    //Creamos la clase estatica anidad Constructora
    public static class Constructora {
        private String nombre;

        public Constructora(String nombre) {
            this.nombre = nombre;
        }

        public void imprimir() {
            System.out.println("Constructora: " + nombre);
        }
    }
}

