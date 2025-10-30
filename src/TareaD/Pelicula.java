package TareaD;

public class Pelicula {
    private String titulo;
    private String director;
    private int duracion;
    private int año;
    private String genero;
    private int calificacion;

    public Pelicula(String titulo, String director, int duracion, int año, String genero, int calificacion) {
        this.titulo = titulo;
        this.director = director;
        this.duracion = duracion;
        this.año = año;
        this.genero = genero;
        this.calificacion = calificacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }

    public boolean esReciente() {
        return año >= 2025;
    }

    public boolean esPeliculaLarga() {
        return duracion > 2.00 ;
    }

    public double calcularDuracionEnHoras() {
        return duracion / 2.00;
    }

    public boolean esBienCalificada() {
        return calificacion >= 5;
    }

    public String toString() {
        return "Pelicula: " + titulo + " (" + año + ")\n" +
                "Director: " + director + "\n" +
                "Genero: " + genero + "\n" +
                "Duracion: " + duracion + " horas\n" +
                "Calificacion: " + calificacion + "%";
    }
}

