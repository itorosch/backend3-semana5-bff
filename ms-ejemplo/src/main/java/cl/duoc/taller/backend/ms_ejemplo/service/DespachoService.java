package cl.duoc.taller.backend.ms_ejemplo.service;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import cl.duoc.taller.backend.ms_ejemplo.model.Estadopedido;
import cl.duoc.taller.backend.ms_ejemplo.model.Pedido;
import cl.duoc.taller.backend.ms_ejemplo.repository.PedidoRepository;

@Service
public class DespachoService {

    private final PedidoRepository repository;
    private final List<String> prioridadComunas;

    public DespachoService(PedidoRepository repository, @Value("${app.comunas.prioridad:}") String prioridadComunasCsv) {

        this.repository = repository;

        if (prioridadComunasCsv == null || prioridadComunasCsv.isBlank()) {

            this.prioridadComunas = List.of();
        } else {
            this.prioridadComunas = Arrays.stream(prioridadComunasCsv.split(",")).map(String::trim).toList();
        }
    }
    
    public List<Pedido> listarDespachos(LocalDate fecha, Optional<Estadopedido> estado) {

        List<Pedido> base = estado.map(e -> repository.findByFechaAndEstado(fecha, e)).orElseGet(() ->  repository.findByFecha(fecha));

        Comparator<Pedido> porComunaPreferente = Comparator.comparingInt(p -> indexOrMax(p.getComuna(), prioridadComunas));

        Comparator<Pedido> porFranja = Comparator.comparingInt(p -> parseFranjaInicialMinutos(p.getFranjaHoraria()));

        Comparator<Pedido> comp = porComunaPreferente.thenComparing(porFranja).thenComparing(Pedido::getId);

        return base.stream().sorted(comp).collect(Collectors.toList());
    }

    private int indexOrMax(String valor , List<String> orden) {

        int idx = orden.indexOf(valor);

        return idx < 0 ? Integer.MAX_VALUE : idx;
    }

    private int parseFranjaInicialMinutos(String franja) {

       if (franja == null || !franja.contains("-")){
            return Integer.MAX_VALUE;
       }

       try {

        String ini = franja.split("-")[0];
        String[] hm = ini.split(":");
        int h = Integer.parseInt(hm[0].trim());
        int m = Integer.parseInt(hm[1].trim());

        return h * 60 + m;


       } catch(Exception e) {

        return Integer.MAX_VALUE;
       }
    }
}
