package es.usal.inso2.model.dao;

import es.usal.inso2.model.Usuario;

public interface FileDataHandler {
	public int escribirEnFichero(Usuario u);
	public Usuario leerDeFichero(int idUsuario);
}
