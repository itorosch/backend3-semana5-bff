package cl.duoc.taller.backend.ms_ejemplo.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.taller.backend.ms_ejemplo.model.Estadopedido;
import cl.duoc.taller.backend.ms_ejemplo.model.Pedido;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido,String> {
    
    List<Pedido> findByFechaAndEstado(LocalDate fecha, Estadopedido estado);

    List<Pedido> findByFecha(LocalDate fecha);
}
