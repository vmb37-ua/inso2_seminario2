package es.usal.inso2.model.businesslogic;

import es.usal.inso2.model.Usuario;
import es.usal.inso2.model.dao.DAOFactoryUsuario;
import es.usal.inso2.utils.UtilsDao;

public class NegocioUsuario {
	
	DAOFactoryUsuario dao;

	public Usuario obtenerUsuario(int id) {
		
		dao = UtilsDao.getDao(id);
		
		return dao.obtenerUsuario(id);
	}

	public int insertarUsuario(String nombre, String ape1, String ape2) {
		Usuario u = new Usuario(nombre, ape1, ape2);
		
		u.setIdentificador(UtilsDao.getNumIdentificador());
		
		dao = UtilsDao.getDao(u.getIdentificador());
		
		if (dao.insertarUsuario(u) == 0) {
			int nuevo = u.getIdentificador()+1;
			UtilsDao.setNumIdentificador(nuevo);
			return u.getIdentificador();
		}
		return -1;
	}

}
