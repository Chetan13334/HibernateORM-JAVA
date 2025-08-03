package com.MainL;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.SLibrary;

public class MainL {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(SLibrary.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		SLibrary s1 = new SLibrary();
		s1.setSname("Chetan");
		s1.setSurname("Patil");
		s1.setDepa("CS");
		
		ss.persist(s1);
		ss.close(); 
		
		System.out.println("Data inserted Succesfully....");
		
	}

}
