public class Pelicula {
    private String titulo;
    private String director;
    private int duracionMinutos;

    public Pelicula(String titulo, String director, int duracionMinutos) {
        this.titulo = titulo;
        this.director = director;
        this.duracionMinutos = duracionMinutos;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDirector() {
        return director;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setTitulo(String titulo) {
        if(titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El titulo no puede estar vacio o ser nulo");
        }
        this.titulo = titulo;
    }

    public void setDirector(String director) {
        if(director == null || director.trim().isEmpty()) {
            throw new IllegalArgumentException("El titulo no puede estar vacio o ser nulo");
        }
        this.director = director;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        if(duracionMinutos <= 0) {
            throw new IllegalArgumentException("El duracion debe ser >= 0 minutos");
        }
        this.duracionMinutos = duracionMinutos;
    }
    public void mostrarInformacion() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Pelicula{" +
                "Titulo= "+titulo+'\''+
                "Director= "+director+'\''+
                "Duracion= "+duracionMinutos+'\''+"}";
    }
}
