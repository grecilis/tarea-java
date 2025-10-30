package TareaU;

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

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDeporte() { return deporte; }
    public void setDeporte(String deporte) { this.deporte = deporte; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public int getMedallas() { return medallas; }
    public void setMedallas(int medallas) { this.medallas = medallas; }

    public double calcularIMC() {
        return peso / (altura * altura);
    }

    public boolean esJoven() {
        return edad < 22;
    }

    public void agregarMedalla() {
        medallas++;
    }

    public boolean esAtletaDestacado() {
        return medallas > 2;
    }

    public String toString() {
        return "Atleta: " + nombre + "\n" +
                "Deporte: " + deporte + "\n" +
                "Edad: " + edad + " años\n" +
                "Peso: " + peso + " kg\n" +
                "Altura: " + altura + " m\n" +
                "Medallas: " + medallas;
    }
}


