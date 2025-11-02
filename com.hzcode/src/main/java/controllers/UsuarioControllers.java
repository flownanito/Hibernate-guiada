package controllers;

import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import models.Usuario;

public class UsuarioControllers {
	public String createUsuario(String nombre, String apellido, String ciudad) {

		SessionFactory sessionFactory = new Configuration()
		    .configure("hibernate.cfg.xml") 
		    .addAnnotatedClass(Usuario.class) 
		    .buildSessionFactory(); 
		
		Session session = sessionFactory.openSession();
		
		try {
			
			Usuario usuario = new Usuario(nombre, apellido, ciudad);
			
			session.beginTransaction();
		    session.persist(usuario); 
		    session.getTransaction().commit();
			
			return "Usuario Creado";
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return "Error al registrar usuario"; 
	}
	
	public String deleteUsuario(int id) {
		SessionFactory sessionFactory = new Configuration()
			    .configure("hibernate.cfg.xml") 
			    .addAnnotatedClass(Usuario.class) 
			    .buildSessionFactory(); 
			
			Session session = sessionFactory.openSession();
			
			try {
				
				Usuario usuario = session.get(Usuario.class, id);				
				session.beginTransaction();
			    session.remove(usuario); 
			    session.getTransaction().commit();
				
				return "Usuario Eliminado Correctamente";
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			return "Error al Eliminar usuario"; 
		
	}
	
	public String updateUsuario(int id, String nombre) {
		SessionFactory sessionFactory = new Configuration()
			    .configure("hibernate.cfg.xml") 
			    .addAnnotatedClass(Usuario.class) 
			    .buildSessionFactory(); 
			
			Session session = sessionFactory.openSession();
			
			try {
				
				session.beginTransaction();
				Usuario usuario = session.get(Usuario.class, id);				
				usuario.setNombre(nombre);
			    session.merge(usuario); 
			    session.getTransaction().commit();
				
				return "Usuario se ha Actualizado Correctamente";
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			return "Error al Actualizar usuario"; 
	}
	
	public String getUsuario(int id) {
		SessionFactory sessionFactory = new Configuration()
			    .configure("hibernate.cfg.xml") 
			    .addAnnotatedClass(Usuario.class) 
			    .buildSessionFactory(); 
			
			Session session = sessionFactory.openSession();
			
			try {
				
				session.beginTransaction();
				Usuario usuario = session.get(Usuario.class, id);				
			    session.getTransaction().commit();
				
				return usuario.toString();
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			return "Usuario no exixte"; 
	}
}
