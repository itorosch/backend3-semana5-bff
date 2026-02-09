package cl.duoc.bff.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

@RestController
public class TerminalBffController {

    @GetMapping("/terminal/movimientos")
    public List<Map<String, Object>> movimientosTerminal(@RequestParam String fecha) throws Exception {

        if (fecha == null || fecha.isBlank()) {
            return List.of();
        }

        var is = getClass().getClassLoader()
                .getResourceAsStream("data/movimientos_financieros_diarios.csv");

        if (is == null) {
            return List.of();
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {

            List<String> lineas = br.lines().collect(Collectors.toList());

            List<Map<String, Object>> result = new ArrayList<>();

            for (int i = 1; i < lineas.size(); i++) { // salta header
                String[] c = lineas.get(i).split(",", -1);
                if (c.length < 4) continue;

                String fechaCsv = c[1].trim();
                String montoStr = c[2].trim();
                String tipo = c[3].trim().toLowerCase();

                boolean match =
                        fechaCsv.equals(fecha) ||
                        fechaCsv.equals(fecha.replace("-", "/")) ||
                        fechaCsv.equals(fecha.substring(8, 10) + "/" + fecha.substring(5, 7) + "/" + fecha.substring(0, 4)) ||
                        fechaCsv.equals(fecha.substring(8, 10) + "-" + fecha.substring(5, 7) + "-" + fecha.substring(0, 4));

                if (!match) continue;

                if (montoStr.isBlank()) continue;
                if (!tipo.equals("credito") && !tipo.equals("debito")) continue;

                Integer monto;
                try {
                    monto = Integer.parseInt(montoStr);
                } catch (Exception e) {
                    continue;
                }

                Map<String, Object> m = new LinkedHashMap<>();
                m.put("tipo", tipo);
                m.put("monto", monto);
                result.add(m);
            }

            // Orden simple: credito primero, luego debito; y por monto desc
            result.sort((a, b) -> {
                String ta = (String) a.get("tipo");
                String tb = (String) b.get("tipo");
                int tipoCmp = ta.compareTo(tb);
                if (tipoCmp != 0) return tipoCmp;
                return Integer.compare((Integer) b.get("monto"), (Integer) a.get("monto"));
            });

            return result;
        }
    }
}