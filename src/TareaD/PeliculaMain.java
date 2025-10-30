package TareaD;

public class PeliculaMain {
    public static void main(String[] args) {
        Pelicula pelicula = new Pelicula("caramelo", "Diego Freitas\n", 2, 2025, "pelicula", 5);
        System.out.println("Información de la Película");
        System.out.println(pelicula.toString());
        System.out.println("¿Es reciente?: " + pelicula.esReciente());
        System.out.println("¿Es una película larga?: " + pelicula.esPeliculaLarga());
        System.out.println("¿Está bien calificada?: " + pelicula.esBienCalificada());
        System.out.println();
    }
}

