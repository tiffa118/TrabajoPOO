package TareaPOO;

public class MainAtleta {
    public static void main(String[] args) {
        Atleta Atleta1 = new Atleta("Dani maron", "Atletismo", 30, 75.0, 1.93, 4);
        Atleta1.mostrarInfo();
        Atleta1.calcularIMC();
        Atleta1.esJoven();
        Atleta1.agregarMedalla();
        Atleta1.esAtletaDestacado();
    }
}
