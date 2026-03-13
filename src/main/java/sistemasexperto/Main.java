package sistemasexperto;

import java.util.Scanner;

public class Main {

    private static final SistemaExperto sistema = new SistemaExperto();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("bienvenido al sistema de diagnóstico de maquinaria\n");
        String resp;
        do {
            System.out.print("id de la máquina: ");
            String id = sc.nextLine().trim();
            double temp = leerDouble("temperatura en °C: ");
            String vib  = leerSensor("vibración en mm/s (o escribí intermitente): ");
            String ruido = leerSensor("ruido en dB (o escribí intermitente): ");
            sistema.diagnosticar(id, temp, vib, ruido);
            System.out.print("revisamos otra? (s/n): ");
            resp = sc.nextLine().trim();
        } while ("s".equalsIgnoreCase(resp));

        System.out.println("hasta la proximaaaaaaaaaaaaaa");

        sc.close();
    }

    private static double leerDouble(String pregunta) {
        while (true) {
            System.out.print(pregunta);
            String val = sc.nextLine().trim();
            try { return Double.parseDouble(val); }
            catch (NumberFormatException e) {
                System.out.println("  eso no es un número válido, probá con algo como 95.5");
            }
        }
    }

    private static String leerSensor(String pregunta) {
        while (true) {
            System.out.print(pregunta);
            String val = sc.nextLine().trim();
            if ("intermitente".equalsIgnoreCase(val)) return val;
            try { Double.parseDouble(val); return val; }
            catch (NumberFormatException e) {
                System.out.println("  tiene que ser un número como 2.5 o 80, o la palabra intermitente");
            }
        }
    }

}
