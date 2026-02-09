package cl.duoc.taller.backend.ms_ejemplo.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.taller.backend.ms_ejemplo.model.Estadopedido;
import cl.duoc.taller.backend.ms_ejemplo.model.Pedido;
import cl.duoc.taller.backend.ms_ejemplo.service.DespachoService;
import jakarta.validation.constraints.Pattern;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/v1/despachos")
@Validated
public class DespachoController {

    private final DespachoService service;

    public DespachoController(DespachoService service) {

            this.service = service;
    }
    
    @GetMapping
    public ResponseEntity<List<Pedido>>  listar(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha, 
    @RequestParam(required = false) @Pattern(regexp = "PENDIENTE|EN_RUTA|ENTREGADO|CANCELADO") String estado) {

        Optional<Estadopedido> estadoEnum = Optional.ofNullable(estado).map(Estadopedido::valueOf);

        List<Pedido> pedidos = service.listarDespachos(fecha, estadoEnum);

        return ResponseEntity.ok(pedidos);
    }
}
