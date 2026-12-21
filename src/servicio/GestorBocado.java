package servicio;

import java.util.ArrayList;

import modelo.Administrador;
import modelo.Pack;
import modelo.Reserva;
import modelo.Usuario;

public class GestorBocado {

	private ArrayList<Usuario> arrayListUsuario = new ArrayList<Usuario>();
	private ArrayList<Pack> arrayListPack = new ArrayList<Pack>();
	private ArrayList<Reserva> arrayListReserva = new ArrayList<Reserva>();
	private Usuario usuarioActivo;

	public GestorBocado() {
		arrayListUsuario.add(new Administrador("ADMIN", "bocadoSolidario@admin.com", "Bs34567"));
	}

	public void registroUsuario(Usuario u) {
		arrayListUsuario.add(u);
	}

}
