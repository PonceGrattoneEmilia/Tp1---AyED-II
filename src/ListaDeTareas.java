import java.util.ArrayList;

public class ListaDeTareas {
    //atributos
    private ArrayList<Tarea> tareas; 

    //constructor
    public ListaDeTareas () {
        this.tareas= new ArrayList <> ();
    }

    //otros metodos
    public void agregarTareas(Tarea t) {
        this.tareas.add(t); // se agrega la tarea "t" mediante .add al ArrayList "tareas"
    }

    public void marcarComoCompletada (int indice) {
        if (indice>=0 && indice<this.tareas.size() ) { // verifica que el indice sea mayor o igual a 0 y tambien que sea menor al tamaño de la ArrayList
        Tarea tareaNec = this.tareas.get(indice);
        tareaNec.setCompletada(true);
        System.out.println("Tarea Marcada como Completada.");
        } else {
            System.out.println("El indice no es váido.");
        }
    }

    public void mostrarTodas() {
        for(int i=0; i<tareas.size(); i++) {
            this.tareas.get(i).mostrar();
        }
    }

}