package cl.duoc.taller.backend.ms_ejemplo.config;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import cl.duoc.taller.backend.ms_ejemplo.model.Estadopedido;
import cl.duoc.taller.backend.ms_ejemplo.model.Pedido;
import cl.duoc.taller.backend.ms_ejemplo.model.Repartidor;
import cl.duoc.taller.backend.ms_ejemplo.repository.PedidoRepository;
import cl.duoc.taller.backend.ms_ejemplo.repository.RepartidorRepository;

@Configuration
public class DataLoader {
    
    @Bean
    CommandLineRunner seed(PedidoRepository pedidos, RepartidorRepository reps) {

        return args ->
        {
            reps.saveAll(List.of(new Repartidor("Ana Torres", "Providencia"), 
                                new Repartidor("Luis Perez", "Santiago")));

            LocalDate hoy = LocalDate.now();
            LocalDate manana = hoy.plusDays(1);

            pedidos.saveAll(List.of(
            new Pedido("C001", "Av. Italia", "Las Condes", "08:00-12:00", Estadopedido.PENDIENTE,hoy),
            new Pedido("C002","Condell", "Providencia", "12:00-16:00", Estadopedido.CANCELADO,hoy),
            new Pedido("C003","Central 123" ," Santiago", "16:00-18:00", Estadopedido.EN_RUTA,hoy),
            new Pedido("C004", "Chacabuco 1" ," La Reina", "18:00-20:00", Estadopedido.PENDIENTE,manana),
            new Pedido("C005", " Av. Tobalaba 1000", "Las Condes", "20:00-22:00", Estadopedido.PENDIENTE,manana),
            new Pedido("C006","Calle 1", "Macul", "22:00-23:00", Estadopedido.ENTREGADO,manana)
            ));
        };

    }
}
