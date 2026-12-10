import java.util.Scanner;

public class Parqueadero {
    static String[][] matriz = new String[5][5];
    static String[] placas = new String[25];
    static String[] tipos = new String[25];
    static int totalRegistrados = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        inicializarParqueadero();
        int opcion;

        do {
            System.out.println("\n--- SISTEMA DE PARQUEADERO ---");
            System.out.println("1. Registrar vehiculo y asignar espacio");
            System.out.println("2. Mostrar mapa del parqueadero");
            System.out.println("3. Consultar espacios libres y ocupados");
            System.out.println("4. Salir y ver resumen por tipo");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    registrarYAsignar();
                    break;
                case 2:
                    mostrarMapa();
                    break;
                case 3:
                    consultarEspacios();
                    break;
                case 4:
                     contarVehiculosPorTipo();
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 4);
    }

    public static void inicializarParqueadero() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                matriz[i][j] = "L";
            }
        }
    }

    
    public static void registrarYAsignar() {
        if (totalRegistrados >= 25) {
            System.out.println("El parqueadero esta lleno.");
            return;
        }

        System.out.print("Ingrese la placa del vehiculo: ");
        String placa = sc.nextLine().toUpperCase();

        System.out.print("Tipo de vehiculo (A = Automovil / M = Motocicleta): ");
        String tipo = sc.nextLine().toUpperCase();

        if (!tipo.equals("A") && !tipo.equals("M")) {
            System.out.println("Tipo no valido. Debe ser A o M.");
            return;
        }

        System.out.print("Ingrese fila (0 a 4): ");
        int fila = sc.nextInt();
        System.out.print("Ingrese columna (0 a 4): ");
        int col = sc.nextInt();
        sc.nextLine();

        if (fila < 0 || fila > 4 || col < 0 || col > 4) {
            System.out.println("Coordenadas fuera de rango.");
            return;
        }

        if (matriz[fila][col].equals("L")) {
            matriz[fila][col] = tipo;
            placas[totalRegistrados] = placa;
            tipos[totalRegistrados] = tipo;
            totalRegistrados++;
            System.out.println("Vehiculo registrado y espacio asignado con exito.");
        } else {
            System.out.println("Ese espacio ya esta ocupado.");
        }
    }
    public static void mostrarMapa() {
        System.out.println("\n--- MAPA DEL PARQUEADERO (5x5) ---");
        System.out.println("L = Libre | A = Automovil | M = Motocicleta\n");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("[" + matriz[i][j] + "] ");
            }
            System.out.println();
        }
    }

    public static void consultarEspacios() {
        int libres = 0;
        int ocupados = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (matriz[i][j].equals("L")) {
                    libres++;
                } else {
                    ocupados++;
                }
            }
        }
        System.out.println("\nEspacios libres: " + libres);
        System.out.println("Espacios ocupados: " + ocupados);
    }
        
    public static void contarVehiculosPorTipo() {
        int autos = 0;
        int motos = 0;
        for (int i = 0; i < totalRegistrados; i++) {
            if (tipos[i].equals("A")) {
                autos++;
            } else if (tipos[i].equals("M")) {
                motos++;
            }
        }
        System.out.println("\n--- RESUMEN FINAL DE VEHICULOS ---");
        System.out.println("Total Automoviles (A): " + autos);
        System.out.println("Total Motocicletas (M): " + motos);
        System.out.println("Total general ingresados: " + totalRegistrados);
    }

}
