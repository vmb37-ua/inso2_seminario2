package es.usal.inso2.model;

public class Usuario {

	private int identificador;
	private String nombre;
	private String ape1;
	private String ape2;
	
	public Usuario(String _nombre, String _ape1, String _ape2) {
		this.nombre = _nombre;
		this.ape1 = _ape1;
		this.ape2 = _ape2;
	}
	
	public Usuario(int _identificador, String _nombre, String _ape1, String _ape2) {
		this.identificador = _identificador;
		this.nombre = _nombre;
		this.ape1 = _ape1;
		this.ape2 = _ape2;
	}
	
	public int getIdentificador() {
		return identificador;
	}
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApe1() {
		return ape1;
	}
	public void setApe1(String ape1) {
		this.ape1 = ape1;
	}
	public String getApe2() {
		return ape2;
	}
	public void setApe2(String ape2) {
		this.ape2 = ape2;
	}
	
	
}
