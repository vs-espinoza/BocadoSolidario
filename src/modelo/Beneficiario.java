package modelo;

public class Beneficiario extends Usuario {
	private String dni;
	private int nCupones;
	

	public Beneficiario(String n, String e, String c, String dni) {

		super(n, e, c);
		this.dni = dni;
		this.nCupones= 3; 
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}
	
	public int getnCupones() {
		return nCupones;
	}

	public void setnCupones(int nCupones) {
		this.nCupones = nCupones;
	}

	@Override
	public String getRol() {
		return "BENEFICIARIO";
	}
}
