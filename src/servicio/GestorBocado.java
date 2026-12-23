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

	public boolean registroUsuario(Usuario usuarioNuevo) {
		// Definimos emailNuevo para guardar la variable que queremos verificar si ya
		// existe, para comparar con equalsIgnoreCase
		String emailNuevo = usuarioNuevo.getEmail();
		// Recorremos el array con for
		for (int i = 0; i < arrayListUsuario.size(); i++) {
			Usuario usuarioGuardado = arrayListUsuario.get(i);
			if (usuarioGuardado.getEmail().equalsIgnoreCase(emailNuevo)) {
				return false;
			}

		}
		arrayListUsuario.add(usuarioNuevo);
		return true;
	}

	public boolean inicioSesion(String emailLogin, String claveLogin) {

		for (int i = 0; i < arrayListUsuario.size(); i++) {
			Usuario usuarioCheck = arrayListUsuario.get(i);

			if ((usuarioCheck.getEmail().equalsIgnoreCase(emailLogin))
					&& (usuarioCheck.getContrasena().equals(claveLogin))) {
				usuarioActivo = usuarioCheck;
				return true;
			}
		}
		usuarioActivo = null;
		return false;
	}

	public void cerrarSesion() {
		usuarioActivo = null;
	}

	public Usuario getUsuarioActivo() {
		return usuarioActivo;
	}

	
}
