package sistemasexperto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SistemaExperto {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private static final List<Regla> REGLAS = Arrays.asList(
        new Regla("R1", "Sobrecalentamiento leve",                        "Revisar sistema de refrigeración",          Severidad.ADVERTENCIA),
        new Regla("R2", "Sobrecalentamiento crítico más falla mecánica",  "Detener máquina inmediatamente",            Severidad.EMERGENCIA),
        new Regla("R3", "Falla de rodamiento o desbalance",               "Programar mantenimiento urgente",           Severidad.URGENTE),
        new Regla("R4", "Falla en transmisión o engranajes",              "Inspección visual requerida",               Severidad.URGENTE),
        new Regla("R5", "Máquina en condición normal",                    "Sin intervención requerida",                Severidad.NORMAL),
        new Regla("R6", "Falla múltiple crítica",                         "Parada de emergencia y revisión completa",  Severidad.EMERGENCIA),
        new Regla("R7", "Posible falla eléctrica o suministro irregular", "Revisar conexiones eléctricas",             Severidad.CRITICO)
    );

    public void diagnosticar(String idMaquina, double temp, String vibRaw, String ruidoRaw) {
        String vib  = clasificarVib(vibRaw);
        String ruido = clasificarRuido(ruidoRaw);

        List<Regla> activadas = new ArrayList<>();
        for (Regla r : REGLAS) {
            if (evaluar(r.id, temp, vib, ruido)) activadas.add(r);
        }
        Collections.sort(activadas, (a, b) -> b.severidad.compareTo(a.severidad));
        mostrar(idMaquina, temp, vib, ruido, activadas);
    }

    private boolean evaluar(String id, double temp, String vib, String ruido) {
        switch (id) {
            case "R1": return temp > 90  && vib.equals("normal")        && ruido.equals("normal");
            case "R2": return temp > 120 && vib.equals("alta");
            case "R3": return vib.equals("alta")        && ruido.equals("alto")    && temp <= 90;
            case "R4": return ruido.equals("muy_alto")  && vib.equals("normal")    && temp <= 90;
            case "R5": return temp <= 90 && vib.equals("normal")        && ruido.equals("normal");
            case "R6": return temp > 90  && vib.equals("alta")          && ruido.equals("alto");
            case "R7": return vib.equals("intermitente") && ruido.equals("intermitente");
            default:   return false;
        }
    }

    private void mostrar(String id, double temp, String vib, String ruido, List<Regla> activadas) {
        System.out.println("\nmáquina " + id + " — " + LocalDateTime.now().format(FMT));
        System.out.printf("temp %.1f°C  vibración %s  ruido %s%n", temp, vib, ruido);
        System.out.println("--------------------------------------------------");
        if (activadas.isEmpty()) {
            System.out.println("todo parece estar bien con esos valores");
        } else {
            for (int i = 0; i < activadas.size(); i++) {
                Regla r = activadas.get(i);
                System.out.printf("%d) %s  [%s]%n   qué hacer: %s%n", i + 1, r.diagnostico, r.severidad, r.accion);
            }
        }
        System.out.println("--------------------------------------------------\n");
    }

    private String clasificarVib(String raw) {
        if ("intermitente".equalsIgnoreCase(raw.trim())) return "intermitente";
        try {
            return Double.parseDouble(raw.trim()) >= 2.5 ? "alta" : "normal";
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Vibración inválida: '" + raw + "'.");
        }
    }

    private String clasificarRuido(String raw) {
        if ("intermitente".equalsIgnoreCase(raw.trim())) return "intermitente";
        try {
            double v = Double.parseDouble(raw.trim());
            return v > 90 ? "muy_alto" : v >= 70 ? "alto" : "normal";
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Ruido inválido: '" + raw + "'.");
        }
    }
}
