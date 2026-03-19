import java.util.Scanner;

class Galleta {
    String modelo;

    public Galleta(String modelo) {
        this.modelo = modelo;
    }
}

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Galleta[] galletas = new Galleta[5];
        int contador = 0;
        int opcion;

        do{
            opcion = menu(sc);
            switch(opcion){
                case 1:
                    contador = agregar(sc, galletas, contador);
                    break;
                case 2:
                    mostrar(galletas, contador);
                    break;
                case 3:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción invalida.");
            }

        }while(opcion != 3);

        sc.close();
    }

    // ----------- MENU -----------

    public static int menu(Scanner sc) {
        System.out.println("\n============== MENÚ ==============");
        System.out.println("1. Agregar modelos de galletas (5).");
        System.out.println("2. Mostrar modelos de galletas.");
        System.out.println("3. Salir.");
        System.out.print("Ingrese una opción: ");
        return sc.nextInt();
    }

    //----------- AGREGAR MODELOS -----------

    public static int agregar(Scanner sc, Galleta[] galletas, int contador) {
        sc.nextLine(); //Limpiar buffer.

        for(int i = contador; i < galletas.length; i++){
            System.out.println("\nModelo de galleta #" + (i + 1));

            System.out.print("Modelo: ");
            String modelo = sc.nextLine();

            System.out.println("Modelo capturado: " + modelo); // 👈 Nuevo mensaje.

            galletas[i] = new Galleta(modelo);
            contador++;
        }

        System.out.println("Modelos de galletas registrados.");
        return contador;
    }

    //----------- ÚNICO MÉTODO MOSTRAR MODELOS -----------

    public static void mostrar(Galleta[] galletas, int contador) {
        for(int i = 0; i < contador; i++){
            System.out.println("\n--------------------------------");
            System.out.println("Modelo de galleta #" + (i + 1));
            System.out.println("Modelo: " + galletas[i].modelo);
            System.out.println("---------------------------------");

        }

        if(contador == 0){
            System.out.println("No hay modelos de galletas registrados.");
        }
    }
}
