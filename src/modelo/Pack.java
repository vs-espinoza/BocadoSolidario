package modelo;

public class Pack {
	
	private int id;
	private static int contadorId = 1; 
	private Comercio comercio;
	private String descripcion; 
	private String alergenos; 
	private String franjaRecogida;
	private int stock; 
	
	public Pack (Comercio comercio, String d, String a, String h, int s) {
		this.id= contadorId++;
		this.comercio= comercio;
		this.descripcion= d; 
		this.alergenos= a;
		this.franjaRecogida= h; 
		this.stock=s; 
		 
	}

	public int getId() {
		return id;
	}

	public static int getContadorId() {
		return contadorId;
	}

	public Comercio getComercio() {
		return comercio;
	}

	public void setComercio(Comercio comercio) {
		this.comercio = comercio;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getAlergenos() {
		return alergenos;
	}

	public void setAlergenos(String alergenos) {
		this.alergenos = alergenos;
	}

	public String getFranjaRecogida() {
		return franjaRecogida;
	}

	public void setFranjaRecogida(String franjaRecogida) {
		this.franjaRecogida = franjaRecogida;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	@Override
	public String toString() {
		return "Pack [id=" + id + ", comercio=" + comercio + ", descripcion=" + descripcion + ", alergenos=" + alergenos
				+ ", franjaRecogida=" + franjaRecogida + ", stock=" + stock + "]";
	}
	
}
