package modelo;

public abstract class Usuario{
	private int id;
	private String nombre; 
	private String email;
	private String contrasena;
	private static int contadorId = 1;
	
 public Usuario(String n, String e,String c) {
	 this.nombre= n; 
	 this.email=e;
	 this.contrasena=c;
	 this.id = contadorId++;		 
 }
 
 public int getId() {
	return id;
}

 public String getNombre() {
	return nombre;
 }

 public void setNombre(String nombre) {
	this.nombre = nombre;
 }

 public String getEmail() {
	return email;
 }

 public void setEmail(String email) {
	this.email = email;
 }

 public String getContrasena() {
	return contrasena;
 }

 public void setContrasena(String contrasena) {
	this.contrasena = contrasena;
 }

 public abstract String getRol (); 
 }
