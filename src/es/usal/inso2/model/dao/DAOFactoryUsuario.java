package es.usal.inso2.model.dao;

import es.usal.inso2.model.Usuario;

public abstract class DAOFactoryUsuario {
	public abstract int insertarUsuario(Usuario u);
	public abstract Usuario obtenerUsuario(int id);
}
