import java.util.Scanner;
public class Integradora {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        String[] placas = new String[10];

        int opcion;
        int espaciosOcupados = 0;


        for (int i = 0; i < placas.length; i++) {
            placas[i] = "";
        }


        while (true) {

            System.out.println("\n===== ESTACIONAMIENTO =====");
            System.out.println("1. Registrar entrada");
            System.out.println("2. Registrar salida");
            System.out.println("3. Consultar vehiculos");
            System.out.println("4. Ver espacios disponibles");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    if (espaciosOcupados < placas.length) {

                        System.out.print("Ingrese la placa del vehiculo: ");
                        String nuevaPlaca = sc.nextLine();

                        boolean existe = false;

                        for (int i = 0; i < placas.length; i++) {
                            if (placas[i].equalsIgnoreCase(nuevaPlaca)) {
                                existe = true;
                            }
                        }

                        if (existe) {
                            System.out.println("Este vehiculo ya esta registrado.");
                        } else {

                            for (int i = 0; i < placas.length; i++) {

                                if (placas[i].equals("")) {
                                    placas[i] = nuevaPlaca;
                                    espaciosOcupados++;

                                    System.out.println("Vehiculo registrado correctamente.");
                                    break;
                                }
                            }
                        }

                    } else {
                        System.out.println("El estacionamiento esta lleno.");
                    }
                    break;

                case 2:
                    // Registrar salida
                    System.out.print("Ingrese la placa del vehiculo: ");
                    String placaSalida = sc.nextLine();

                    boolean encontrado = false;

                    for (int i = 0; i < placas.length; i++) {

                        if (placas[i].equalsIgnoreCase(placaSalida)) {

                            placas[i] = "";
                            espaciosOcupados--;
                            encontrado = true;

                            System.out.println("Salida registrada correctamente.");
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Vehiculo no encontrado.");
                    }
                    break;

                case 3:

                    System.out.println("\n--- VEHICULOS ESTACIONADOS ---");

                    for (int i = 0; i < placas.length; i++) {

                        if (!placas[i].equals("")) {
                            System.out.println("Espacio " + (i + 1) +
                                    ": " + placas[i]);
                        }
                    }

                    if (espaciosOcupados == 0) {
                        System.out.println("No hay vehiculos estacionados.");
                    }
                    break;

                case 4:
                    System.out.println("\nTotal de espacios: " + placas.length);
                    System.out.println("Espacios ocupados: " + espaciosOcupados);
                    System.out.println("Espacios disponibles: " +
                            (placas.length - espaciosOcupados));
                    break;

                case 5:
                    System.out.println("Gracias por utilizar el estacionamiento.");
                    sc.close();
                    return;

                default:
                    System.out.println("Opcion no valida. Intente nuevamente.");
                    break;
            }
        }
    }
}

