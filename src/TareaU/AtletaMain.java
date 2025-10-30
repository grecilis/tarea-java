package TareaU;

public class AtletaMain {
    public static void main(String[] args) {
        Atleta atleta = new Atleta("roy", "corre", 21, 65, 1.60, 2);
        System.out.println(" Información del Atleta");
        System.out.println(atleta.toString());
        System.out.println("¿Es joven?: " + atleta.esJoven());
        System.out.println("IMC: " + String.format("%.2f", atleta.calcularIMC()));
        atleta.agregarMedalla();
        System.out.println("Medallas después de ganar una más: " + atleta.getMedallas());
        System.out.println("¿Es atleta destacado?: " + atleta.esAtletaDestacado());
    }

}
