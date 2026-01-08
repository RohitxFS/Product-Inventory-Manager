package util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ProUtil {
	
	private static SessionFactory sessionFactory;
	
	private ProUtil() {
		
	}
	
	public static SessionFactory getSessionFactory() {
		
		if(sessionFactory == null) {
			sessionFactory = new Configuration()
					.configure("hibernate.cfg.xml").buildSessionFactory();
			System.out.println("SessionFactory Created : ");
		}
		return sessionFactory;
	}
	
	public static void close() {
		if(sessionFactory != null) {
			sessionFactory.close();
			System.out.println("SessionFactory closed...");
		}
		
	}

}
