package es.usal.inso2.model.dao;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import es.usal.inso2.model.Usuario;

public class FileDataHandlerDos implements FileDataHandler{

	String nombreFichero;	
	
	public FileDataHandlerDos(String nombreFichero) {
		super();
		this.nombreFichero = nombreFichero;
	}

	@Override
	public int escribirEnFichero(Usuario u) {
		FileWriter fw;
		try {
			fw = new FileWriter(nombreFichero, true);
			fw.write(u.getIdentificador()+"<<>>"+u.getNombre()+"<<>>"+u.getApe1() + "<<>>" + u.getApe2() +  "\n");
			
			fw.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		
		return 0;
	}

	@Override
	public Usuario leerDeFichero(int idUsuario) {
		// TODO Auto-generated method stub
		boolean encontrado = false;
		Usuario u=null;
		
		FileReader fr;
		try {
			fr = new FileReader(nombreFichero);
			BufferedReader br = new BufferedReader(fr);
			
			String linea = br.readLine();
			
			while((linea!=null) && !encontrado ) {
				String[] s = linea.split("<<>>");
				int id = Integer.parseInt(s[0]);
				String nombre = s[1];
				String ape1 = s[2];
				String ape2 = s[3];
				
				if(id == idUsuario) {
					u= new Usuario (id, nombre, ape1, ape2);
					encontrado = true;
				}
				else {
					linea=br.readLine();
				}				
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		
		return u;
	}
}
