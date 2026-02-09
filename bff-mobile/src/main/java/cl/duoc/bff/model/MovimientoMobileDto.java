package cl.duoc.bff.model;

public class MovimientoMobileDto {

    private String fecha;
    private Integer monto;
    private String tipo;

    public MovimientoMobileDto() {
    }

    public MovimientoMobileDto(String fecha, Integer monto, String tipo) {
        this.fecha = fecha;
        this.monto = monto;
        this.tipo = tipo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Integer getMonto() {
        return monto;
    }

    public void setMonto(Integer monto) {
        this.monto = monto;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}