package cl.duoc.taller.backend.ms_ejemplo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.taller.backend.ms_ejemplo.model.Repartidor;

@Repository
public interface RepartidorRepository extends JpaRepository<Repartidor, String> {
    
}
