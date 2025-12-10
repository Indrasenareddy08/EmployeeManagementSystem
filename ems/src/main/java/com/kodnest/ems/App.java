package com.kodnest.ems;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


/**
 * Hello world!
 */
public class App {

	static SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	static Scanner scan = new Scanner(System.in);
	static boolean stop = false;
	public static void main(String[] args) {
		System.out.println("WELCOME TO EMPLOYEE MANAGEMENT SYSTEM");
		while(true) {
		System.out.println("PRESS 1-> AddEmployee");
		System.out.println("PRESS 2-> GetEmployee");
		System.out.println("PRESS 3-> DeleteEmployee");
		System.out.println("PRESS 4-> UpdateEmployee");
		System.out.println("PRESS other-> Exit");
		
		int ch = scan.nextInt();
		switch(ch) {
		case 1 : addEmployee();
			break;
		case 2 : getEmployee();
		break;
		case 3 : deleteEmployee();
		break;
		case 4 : updateEmployee();
		break;
		default : System.out.println("THANK YOU BYE BYE");
		factory.close();
		break;
		}
		
		}
	} 

	public static void addEmployee() {
	Session session = factory.openSession();
	Transaction transaction = session.beginTransaction();
	System.out.println("Enter employee name, salary, email");
	Ems ems = new Ems(scan.next(),scan.nextInt(),scan.next());
	
	session.persist(ems);
	transaction.commit();
	session.close();
	}

	public static void getEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter employee id");
		int id = scan.nextInt();
		Ems obj = session.get(Ems.class, id);
		if(obj!=null) {
			
			System.out.println(obj);
		}
		else {
			System.out.println("Employee with id: " + id + " Does not exist");
		}
		transaction.commit();
		session.close();
		
	}

	public static void deleteEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter employee id");
		int id = scan.nextInt();
		Ems obj = session.get(Ems.class, id);
		if(obj!=null) {
			session.remove(obj);
			System.out.println("Employeewith id: " + id + " deleted successfully");
		}
		else {
			System.out.println("Employee with id: " + id + " Does not exist");
		}
		transaction.commit();
		session.close();
	}

	public static void updateEmployee() {

		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter employee id");
		int id = scan.nextInt();
		Ems obj = session.get(Ems.class, id);
		if(obj!=null) {
			System.out.println("Enter new name, salary, email");
			obj.setName(scan.next());
			obj.setSalary(scan.nextInt());
			obj.setEmail(scan.next());
				session.persist(obj);
				System.out.println("Employee updated successfully");
		}
		else {
			System.out.println("Employee with id: " + id + " Does not exist");
		}
		transaction.commit();
		session.close();
	}
	

}
