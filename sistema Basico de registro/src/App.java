import java.util.Scanner; //se importa la libreria para el scanner

public class App {
    // variables de alcance de clase (es una variable que puede ser usada por todos los metodos de una clase, se mantiene en memoria mientras el programa esta corriendo)
    static String nombreEstudiante = "N/A"; //la palabra clave static permite que la variable pueda ser usada por todos los metodos de la clase
    static double nota1 = 0, nota2 = 0, nota3 = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // se crea un scanner (lector de entrada) y se guarda en la variable sc
        int opcion;
        //se inicia un ciclo do while: se ejecuta almenos una vez y se repite si la condicion es verdadera
        do {
            mostrarMenu();
            opcion = sc.nextInt(); // lee la opcion que el usuario quiea hacer en el programa
            sc.nextLine(); // limpia el salto de línea
            //si la opcion del usuario es 1 se ejecuta el metodo registrar informacion
            if (opcion == 1) {
                registrarInformacion(sc);
            } 
            //si la opcion es 2 se ejecuta el respectivo metodo
            else if (opcion == 2) {
                mostrarInformacion();
            } 
            //si la opcion es 3 se ejecuta el respectivo metodo
            else if (opcion == 3) {
                double promedio = calcularPromedio();
                //se verifica que si halla un nombre de estudiante
                if (!nombreEstudiante.equals("N/A")) {
                    System.out.printf("El promedio del estudiante es: %.2f%n", promedio); // %.2f%n: es un formato (%:viene un valor para insertar)(.2: mostar 2 decimales)(f: es un numero float)(%n salto de linea similar a \n)
                 // si no hay un estudiante registrado, pide registrarlo primero   
                } else {
                    System.out.println("Primero debe registrar un estudiante.");
                }
            }
            //si la opcion es 0, sale del programa 
            else if (opcion == 0) {
                System.out.println("Saliendo del programa...");
            }
            //si la opcion digitada no esta dentro de las validas, se solicita volver a seleccionar una opcion valida
            else {
                System.out.println("Opción inválida. Intente nuevamente.");
            }
            //mientras la opcion seleccionada por el usuario sea distinta de cero, el programa se repite
        } while (opcion != 0);
        //se cierra el scanner
        sc.close();
    }

    // metodo: mostrar menu
    public static void mostrarMenu() {
        System.out.println("\n--- Sistema de Registro de Estudiantes ---");
        System.out.println("1. Registrar datos de un estudiante");
        System.out.println("2. Mostrar datos del estudiante actual");
        System.out.println("3. Calcular promedio de notas del estudiante actual");
        System.out.println("0. Salir");
        System.out.print("Ingrese su opción: ");
    }

    // metodo registrar informacion
    public static void registrarInformacion(Scanner sc) {
        System.out.println("\n--- Registro de Estudiante ---");
        // solicita nombre
        do {
            System.out.print("Ingrese el nombre del estudiante: ");
            nombreEstudiante = sc.nextLine();
            if (!validarNombre(nombreEstudiante)) {
                System.out.println("Nombre inválido. Intente nuevamente.");
            }
        } while (!validarNombre(nombreEstudiante));
        // solicita nota 1
        do {
            System.out.print("Ingrese la nota 1 (0 - 100): ");
            nota1 = sc.nextDouble();
            if (!validarNota(nota1)) {
                System.out.println("Nota inválida. Intente nuevamente.");
            }
        } while (!validarNota(nota1));
        // solicitar nota 2
        do {
            System.out.print("Ingrese la nota 2 (0 - 100): ");
            nota2 = sc.nextDouble();
            if (!validarNota(nota2)) {
                System.out.println("Nota inválida. Intente nuevamente.");
            }
        } while (!validarNota(nota2));
        // solicitar nota 3
        do {
            System.out.print("Ingrese la nota 3 (0 - 100): ");
            nota3 = sc.nextDouble();
            if (!validarNota(nota3)) {
                System.out.println("Nota inválida. Intente nuevamente.");
            }
        } while (!validarNota(nota3));

        sc.nextLine(); // limpiar buffer
        System.out.println("Registro completado con éxito.");
    }

    // metodo: mostrar informacion
    public static void mostrarInformacion() {
        System.out.println("\n--- Información del Estudiante ---");

        if (nombreEstudiante.equals("N/A")) {
            System.out.println("Aún no se ha registrado ningún estudiante.");
        } else {
            System.out.println("Nombre: " + nombreEstudiante);
            System.out.println("Nota 1: " + nota1);
            System.out.println("Nota 2: " + nota2);
            System.out.println("Nota 3: " + nota3);
        }
    }

    // metodo: calcular promedio
    public static double calcularPromedio() {
        if (nombreEstudiante.equals("N/A")) {
            return -1; // Sin estudiante
        }
        return (nota1 + nota2 + nota3) / 3;
    }

    // metodo validar nota
    public static boolean validarNota(double nota) {
        return nota >= 0 && nota <= 100;
    }

    // metodo: validar nombre
    public static boolean validarNombre(String nombre) {
        return nombre != null && !nombre.trim().isEmpty(); //Devuelve true si el nombre no(!) es nulo y el nombre no esta vacio despues de quitar espacios 
                                                            //trim: elimina los espacios al inicio y al final
                                                            //isEmpty: ¿esta vacio?
                                                            //&& operador logico Y
    }
}
