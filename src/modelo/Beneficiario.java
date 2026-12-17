package modelo;

public class Beneficiario extends Usuario {
	private String DNI;

	@Override
	public String getRol() {
		return "BENEFICIARIO";
	}
}
