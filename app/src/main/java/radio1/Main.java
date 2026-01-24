package radio1;
import java.util.Scanner;

/**
 * * @author Diego Ayala y David Berganza
 * @version 1.0
 */

public class Main {
    public static void main(String[] args) {
        IRadio miRadio = new MiRadio(); 
        try (Scanner sn = new Scanner(System.in)) {
            int opcion = 0;

            System.out.println("RADIO UVG");

            while (opcion != 6) {
                System.out.println("Estado: " + (miRadio.isEncendido() ? "Encendido" : "Apagado"));
                System.out.println("Sintonia: " + miRadio.getFrecuenciaActual());
                System.out.println("1. Encendido/Apagado\n2. AM/FM\n3. Avanzar\n4. Guardar Boton\n5. Cargar Boton\n6. Salir");
                System.out.print("Seleccione: ");
                opcion = sn.nextInt();

                switch (opcion) {
                    case 1 -> { if(miRadio.isEncendido()) miRadio.apagarRadio(); else miRadio.prenderRadio(); }
                    case 2 -> { if(miRadio.getFrecuenciaActual().contains("AM")) miRadio.cambiarFM(); else miRadio.cambiarAM(); }
                    case 3 -> miRadio.avanzarEstacion();
                    case 4 -> {
                        System.out.print("Boton (1 a 12): ");
                        miRadio.guardarEstacion(sn.nextInt());
                    }
                    case 5 -> {
                        System.out.print("Boton (1 a 12): ");
                        miRadio.cargarEstacion(sn.nextInt());
                    }
                }
            }
        }
    }
}
