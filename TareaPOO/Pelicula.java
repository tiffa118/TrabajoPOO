package TareaPOO;

public class Pelicula {

    private String titulo;
    private String director;
    private int año;
    private String genero;
    private int calificacion;

    public Pelicula(String titulo, String director, int año, String genero, int calificacion) {
        this.titulo = titulo;
        this.director = director;
        this.año = año;
        this.genero = genero;
        this.calificacion = calificacion;
    }
    public void mostrarInfo(){
        System.out.println("titulo:" + titulo + " | director: " + director + " | año: " +  año + " | genero: " + genero + " | calificacion: " + calificacion);
    }

    public void esRecien() {
        if (año >= 2023) {
            System.out.println("la pelicula " + titulo + " es nueva ");
        }else  {
        System.out.println("la pelicula " + titulo + " es antigua ");
        }
    }
    public void RevisarCalificacion(){
        if (calificacion >=3) {
        System.out.println("la pelicula " + titulo + " esta muy bien calificada ");
        }else {
        System.out.println("la pelicula " + titulo + " no esta calificada ");
        }
    }
}
