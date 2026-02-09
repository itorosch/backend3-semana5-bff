package cl.duoc.taller.backend.ms_ejemplo.exception;

import java.time.OffsetDateTime;

public class ApiError {
	
	private String titulo;
	
	private int status;
	
	private String detalle;
	
	private String instancia;
	
	private OffsetDateTime timestamp = OffsetDateTime.now();

	public ApiError(String titulo, int status, String detalle, String instancia) {
		
		this.titulo = titulo;
		this.status = status;
		this.detalle = detalle;
		this.instancia = instancia;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getDetalle() {
		return detalle;
	}

	public void setDetalle(String detalle) {
		this.detalle = detalle;
	}

	public String getInstancia() {
		return instancia;
	}

	public void setInstancia(String instancia) {
		this.instancia = instancia;
	}

	public OffsetDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(OffsetDateTime timestamp) {
		this.timestamp = timestamp;
	}
}
