package modelo;

public class Reserva {

	private int id;
	private Beneficiario beneficiario;
	private Pack pack;
	private EstadoReserva estado;
	private static int contadorId = 1;
	private String codigoRecogida;

	public Reserva(Beneficiario beneficiario, Pack pack, String codigoRecogida) {

		this.id = contadorId++;
		this.beneficiario = beneficiario;
		this.pack = pack;
		this.codigoRecogida = codigoRecogida;
		this.estado = EstadoReserva.PENDIENTE;
	}

	public int getId() {
		return id;
	}

	public Beneficiario getBeneficiario() {
		return beneficiario;
	}

	public void setBeneficiario(Beneficiario beneficiario) {
		this.beneficiario = beneficiario;
	}

	public Pack getPack() {
		return pack;
	}

	public void setPack(Pack pack) {
		this.pack = pack;
	}

	public EstadoReserva getEstado() {
		return estado;
	}

	public void setEstado(EstadoReserva estado) {
		this.estado = estado;
	}

	public String getCodigoRecogida() {
		return codigoRecogida;
	}

	public void setCodigoRecogida(String codigoRecogida) {
		this.codigoRecogida = codigoRecogida;
	}

}
