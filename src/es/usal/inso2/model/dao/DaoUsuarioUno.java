package es.usal.inso2.model.dao;

import es.usal.inso2.model.Usuario;

public class DaoUsuarioUno extends DAOFactoryUsuario{

	FileDataHandler fdh;
	public DaoUsuarioUno() {
		fdh = new FileDataHandlerUno("Persistencia1.txt");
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
