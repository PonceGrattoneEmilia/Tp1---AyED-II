import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        
        // AGREGAR AUTOSAVE 
        // falta agregar los numeros al mostrar las tareas, para poder seleccionar el indice !

        int opMenu=0, cantidadTareas=0, opIndice=0; // op para el menú, en 0 para inicializarla en un valor inexistente en las opciones - cantidadTareas --> contador de tareas - opIndice para elegir que tarea cargar
        boolean listaCreada=false; // variable para poder controlar la existencia de una Lista para poder relaizar las diferentes opciones con ella
        Scanner sc = new Scanner(System.in); // creo un scanner !
        String titulo, descripcion; // titulo y descripcion de la tarea
        ListaDeTareas lista1=null; // declaro la lista - inicializo en null porq sino me sale error "no se inicializ+o la variable"

        do{
            System.out.print("\nMENU PRINCIPAL\n1- Crear Lista de Tareas\n2- Agregar Tarea a la Lista\n3- Marcar Tareas\n4- Mostrar Listas\n5- Salir\nSu opcion --> ");
            opMenu = sc.nextInt();
            sc.nextLine();

            switch (opMenu) {
                case 1: // CREAR LISTA
                    lista1 = new ListaDeTareas();
                    listaCreada=true;
                break;
                case 2: // Agregar-Crear tarea en la lista EXISTENTE
                    if(listaCreada!=true) {
                        System.out.println("Primero debe Crear una Lista\n");
                    } else {
                        System.out.println("Ingrese el Titulo de la Tarea: ");
                        titulo=sc.nextLine();
                        System.out.println("Ingrese la Descripcion de la Tarea: ");
                        descripcion=sc.nextLine();
                        Tarea tarea= new Tarea(titulo, descripcion);
                        lista1.agregarTareas(tarea);
                        System.out.println("Lista Creada!\n");
                        cantidadTareas++;
                    }
                break;
                case 3: // Completar-Descompletar Tareas
                    if (listaCreada!=true || cantidadTareas==0) {
                        System.out.println("\nPrimero debe existir una lista o deben existir tareas.\n");
                    } else {
                        System.out.println("COMPLETAR TAREAS\n- Seleccione la Tarea a Marcar: \n");
                        lista1.mostrarTodas();
                        System.out.print("Su Opcion (numero) --> ");
                        opIndice=sc.nextInt();
                        while (opIndice > cantidadTareas || opIndice < 1) {
                            System.out.println("Seleccione una tarea válida.\n");
                            opIndice= sc.nextInt();
                        }
                        lista1.marcarComoCompletada(opIndice-1); // opIndice -1 porq al listarlas ignoro que las posiciones inician en 0
                    }
                break;
                case 4: // Mostrar Lista
                    if (listaCreada==false){
                        System.out.println("Debe existir una Lista de Tareas primero.\n");
                    } else {
                        lista1.mostrarTodas();
                    }
                break;
                case 5: System.out.println("\nSaliendo...\n");
                break;
                default: System.out.println("ERROR\n");
                break;
            }


        } while (opMenu!=5);

        sc.close();
        
    }
}
