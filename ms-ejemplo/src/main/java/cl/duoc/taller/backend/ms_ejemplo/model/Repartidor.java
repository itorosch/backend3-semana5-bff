package cl.duoc.taller.backend.ms_ejemplo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "repartidores")
public class Repartidor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;
	
	@Column(nullable = false)
	private String nombre;
	
	private String sectorPreferente;
	
	public Repartidor() {
		
	}

	public Repartidor(String nombre, String sectorPreferente) {
		
		this.nombre = nombre;
		this.sectorPreferente = sectorPreferente;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getSectorPreferente() {
		return sectorPreferente;
	}

	public void setSectorPreferente(String sectorPreferente) {
		this.sectorPreferente = sectorPreferente;
	}
}
