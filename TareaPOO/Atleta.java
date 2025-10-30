package TareaPOO;

public class Atleta {
    private String nombre;
    private String deporte;
    private int edad;
    private double peso;
    private double altura;
    private int medallas;


    public Atleta(String nombre, String deporte, int edad, double peso, double altura, int medallas) {
        this.nombre = nombre;
        this.deporte = deporte;
        this.edad = edad;
        this.peso = peso;
        this.altura = altura;
        this.medallas = medallas;
        }
        public void mostrarInfo() {
        System.out.println("Nombre: " + nombre + " | Deporte: " + deporte + " | Edad: " + edad + " años | Peso: " + peso + "kg | Altura: " + altura + " | Medallas: " + medallas);

    }
        public void calcularIMC() {
            double imc = peso / (altura * altura);
            System.out.println("El IMC de " + nombre + " es: " + String.format("%.2f", imc));
        }

        public void esJoven() {
            if (edad < 25) {
                System.out.println(nombre + " es un atleta joven.");
            } else {
                System.out.println(nombre + " no es tan joven.");
            }
        }

        public void agregarMedalla() {
            medallas++;
            System.out.println(nombre + " ganó una medalla | Total: " + medallas);
        }
        public void esAtletaDestacado() {
        if (medallas > 5) {
            System.out.println(nombre + " es un atleta destacado ");
        } else {
            System.out.println(nombre + " no es un atleta destacado.");
        }
    }
}

