public class Tarea {
    private String titulo;
    private String descripcion;
    private boolean completada;

    //contructor
    public Tarea (String titulo, String descripcion) {
        setTitulo(titulo);
        setDescripcion(descripcion);
        this.completada=false;
    }

    // setters
    public void setTitulo(String nombre) {
        this.titulo=nombre;
    }

    public void setDescripcion (String descripcion) {
        this.descripcion=descripcion;
    }

    public void setCompletada(boolean variable) {
        this.completada=variable; // si la variable es falsa se marca como no completada, si es verdadera se marca como completada
    }

    //getters
    public String getTitulo () {
        return titulo;
    }

    public String getDescripcion () {
        return descripcion;
    }

    public boolean isCompletada() {
        return completada;
    }

    //otros metodos
    public void mostrar() {
        if(this.completada==true) {
            System.out.println("[X] " + this.titulo);
        } else {
            System.out.println("[ ]" + this.titulo);
        }
        System.out.println("Descripcion: " + this.descripcion);
    }

}
