package cl.duoc.bff.controller;

import cl.duoc.bff.model.MovimientoDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@RestController
public class WebBffController {

    @GetMapping("/web/movimientos")
    public List<MovimientoDto> movimientos(@RequestParam String fecha) throws Exception {

        if (fecha == null || fecha.isBlank()) {
            return List.of();
        }

        var is = getClass().getClassLoader().getResourceAsStream("data/movimientos_financieros_diarios.csv");
        if (is == null) {
            return List.of();
        }

        List<MovimientoDto> result = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            br.readLine(); // header

            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length < 4) continue;

                String idStr = parts[0].trim();
                String fechaCsv = parts[1].trim();
                String montoStr = parts[2].trim();
                String tipo = parts[3].trim().toLowerCase();

                // Filtrar por fecha (acepta varios formatos)
                boolean match =
                        fechaCsv.equals(fecha) ||
                        fechaCsv.equals(fecha.replace("-", "/")) ||
                        fechaCsv.equals(fecha.substring(8, 10) + "/" + fecha.substring(5, 7) + "/" + fecha.substring(0, 4)) ||
                        fechaCsv.equals(fecha.substring(8, 10) + "-" + fecha.substring(5, 7) + "-" + fecha.substring(0, 4));

                if (!match) continue;

                // Reglas de limpieza
                if (montoStr.isBlank()) continue;
                if (!tipo.equals("credito") && !tipo.equals("debito")) continue;

                Long id;
                Integer monto;
                try {
                    id = Long.parseLong(idStr);
                    monto = Integer.parseInt(montoStr);
                } catch (Exception e) {
                    continue;
                }

                result.add(new MovimientoDto(id, fechaCsv, monto, tipo));
            }
        }

        return result;
    }
}