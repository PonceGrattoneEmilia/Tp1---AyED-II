public class App {
    public static void main(String[] args) throws Exception {
        
        // HACER MENU xd

        ListaDeTareas lista1= new ListaDeTareas();

        Tarea tarea1= new Tarea("Lavarse los Dientes", "Ir al baño y usar el cepillo de dientes para cepillarlos.");
        Tarea tarea2= new Tarea("Hacer café", "Preparar café para ir a la facu");
        Tarea tarea3= new Tarea("Estudiar", "Entender los conceptos y hacer ejercicios prácticos.");

        lista1.agregarTareas(tarea1);
        lista1.agregarTareas(tarea3);
        lista1.agregarTareas(tarea2);

        System.out.println("LISTA DE TAREAS 1:");
        lista1.mostrarTodas();
        lista1.marcarComoCompletada(2);

        System.out.println("LISTA DE TAREAS 1 MODIFICADA:");
        lista1.mostrarTodas();

    }
}
