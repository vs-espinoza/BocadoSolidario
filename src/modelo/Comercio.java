package modelo;

public class Comercio extends Usuario {
	private String CIF;
	private String direccion;
	private EstadoComercio estado;

	public Comercio(String n, String e, String c, String cIF, String direccion) {

		super(n, e, c);
		this.CIF = cIF;
		this.direccion = direccion;
		this.estado = EstadoComercio.PENDIENTE;
	}

	public String getCIF() {
		return CIF;
	}

	public void setCIF(String cIF) {
		CIF = cIF;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public EstadoComercio getEstado() {
		return estado;
	}

	public void setEstado(EstadoComercio estado) {
		this.estado = estado;
	}

	@Override
	public String getRol() {
		return "COMERCIO";
	}
}
