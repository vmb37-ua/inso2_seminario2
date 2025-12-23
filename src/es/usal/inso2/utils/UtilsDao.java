package es.usal.inso2.utils;

import es.usal.inso2.model.dao.DAOFactoryUsuario;
import es.usal.inso2.model.dao.DaoUsuarioDos;
import es.usal.inso2.model.dao.DaoUsuarioUno;

public class UtilsDao {
	private static int numIdentificador = 1;
	
	private static DaoUsuarioUno daoUno;
	private static DaoUsuarioDos daoDos;
	
	public static DAOFactoryUsuario getDao(int id) {
		if (id < 3) {
			if (daoUno == null) {
				daoUno = new DaoUsuarioUno();
			}
			return daoUno;
		}
		else {
			if (daoDos == null) {
				daoDos = new DaoUsuarioDos();
			}
			return daoDos;
		}
	}

	public static int getNumIdentificador() {
		return numIdentificador;
	}

	public static void setNumIdentificador(int numIdentificador) {
		UtilsDao.numIdentificador = numIdentificador;
	}
	
	
}
