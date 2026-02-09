package cl.duoc.bff.controller;

import cl.duoc.bff.model.MovimientoMobileDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@RestController
public class MobileBffController {

    @GetMapping("/mobile/movimientos")
    public List<MovimientoMobileDto> movimientos(@RequestParam String fecha) throws Exception {

        if (fecha == null || fecha.isBlank()) {
            return List.of();
        }

        var is = getClass().getClassLoader()
                .getResourceAsStream("data/movimientos_financieros_diarios.csv");
        if (is == null) {
            return List.of();
        }

        List<MovimientoMobileDto> result = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(is, StandardCharsets.UTF_8))) {

            br.readLine(); // header
            String line;

            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", -1);
                if (p.length < 4) continue;

                String fechaCsv = p[1].trim();
                String montoStr = p[2].trim();
                String tipo = p[3].trim().toLowerCase();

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

                result.add(new MovimientoMobileDto(fechaCsv, monto, tipo));
            }
        }

        result.sort(
                Comparator.comparing(MovimientoMobileDto::getTipo)
                        .thenComparing(MovimientoMobileDto::getMonto, Comparator.reverseOrder())
        );

        return result;
    }
}