package es.usal.inso2.model.dao;

import es.usal.inso2.model.Usuario;

public class DaoUsuarioDos extends DAOFactoryUsuario{

	FileDataHandler fdh;
	public DaoUsuarioDos() {
		fdh = new FileDataHandlerDos("Persistencia2.txt");
	}
	
	@Override
	public int insertarUsuario(Usuario u) {
		return fdh.escribirEnFichero(u);
	}

	@Override
	public Usuario obtenerUsuario(int id) {
		return fdh.leerDeFichero(id);
	}

}
