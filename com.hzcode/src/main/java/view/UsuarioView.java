package view;

import controllers.UsuarioControllers;

public class UsuarioView {
	public static void main (String[] args) {
		//Object usuario = new UsuarioControllers().createUsuario("nauzet", "sanchez", "canarias");
		//String usuario = new  UsuarioControllers().deleteUsuario(3);
		//String usuario = new  UsuarioControllers().updateUsuario(4, "papa");
		String usuario = new  UsuarioControllers().getUsuario(4);
	System.out.println(usuario);	
	}
}