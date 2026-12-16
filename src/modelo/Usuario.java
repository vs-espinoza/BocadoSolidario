package modelo;

public abstract class Usuario {
	private String nombre; 
	private String email;
	private String contrasena;
	
 public Usuario(String n, String e,String c) {
	 this.nombre= n; 
	 this.email=e;
	 this.contrasena=c;
			 
 }
 
 public abstract String getRol (); 
 }

