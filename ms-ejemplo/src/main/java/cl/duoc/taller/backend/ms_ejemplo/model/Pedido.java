package cl.duoc.taller.backend.ms_ejemplo.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name ="pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String clienteId;

    @Column(nullable = false)
    private String direccion;

    @Column(nullable = false)
    private String comuna;

    @Column(nullable = false)
    private String franjaHoraria;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Estadopedido estado;

    @Column(nullable = false)
    private LocalDate fecha;

    public Pedido() {

    }

    public Pedido(String clienteId, String direccion, String comuna, String franjaHoraria, Estadopedido estado, LocalDate fecha) {

        this.clienteId=clienteId;
        this.direccion=direccion;
        this.comuna=comuna;
        this.franjaHoraria=franjaHoraria;
        this.estado=estado;
        this.fecha=fecha;
    }

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getClienteId() {
		return clienteId;
	}

	public void setClienteId(String clienteId) {
		this.clienteId = clienteId;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getComuna() {
		return comuna;
	}

	public void setComuna(String comuna) {
		this.comuna = comuna;
	}

	public String getFranjaHoraria() {
		return franjaHoraria;
	}

	public void setFranjaHoraria(String franjaHoraria) {
		this.franjaHoraria = franjaHoraria;
	}

	public Estadopedido getEstado() {
		return estado;
	}

	public void setEstado(Estadopedido estado) {
		this.estado = estado;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
    
}
