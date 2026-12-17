package modelo;

public class Administrador extends Usuario {

	public Administrador(String n, String e, String c) {
		super(n, e, c);
	}

	@Override
	public String getRol() {
		return "ADMINISTRADOR";
	}
}
