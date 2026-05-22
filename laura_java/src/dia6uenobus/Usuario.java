package dia6uenobus;

public class Usuario {
	//atributos
	private String nombre, telefono;
	private int cedula;
	public Usuario() {}
	//cargar = set, mostrar = get
	public void setNombre(String n) {
		nombre = n;
	}
	public void setCedula(int c) {
		cedula = c;
	}
	
	public void setTelefono(String t) {
		telefono = t;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	
	
	public int getCedula() {
		return cedula;
	}
	public String getTelefono() {
		return telefono;
		
	}

}
