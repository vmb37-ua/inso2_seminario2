package es.usal.inso2.controller;

import es.usal.inso2.model.Usuario;
import es.usal.inso2.model.businesslogic.NegocioUsuario;

public class ControladorUsuario {

	NegocioUsuario negocioUsuario = new NegocioUsuario();
	
	public Usuario obtenerUsuario(int id) {
		return negocioUsuario.obtenerUsuario(id);
	}

	public int insertarUsuario(String nombre, String ape1, String ape2) {
		return negocioUsuario.insertarUsuario(nombre, ape1, ape2);
	}

}
