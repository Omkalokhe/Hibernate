package service;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import config.Config;
import entity.Adhar;
import entity.Person;

public class PersonServiceImpl implements PersonService {
	SessionFactory sf = Config.getSessionFactory();
	Scanner sc = new Scanner(System.in);
	Person p = new Person();

	@Override
	public void addperson() {
		Session s = sf.openSession();
		System.out.println("Enter number of person u need to add :");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			System.out.println("Enter Person Name :");
			p.setpName(sc.next());
			System.out.println("Enter Address :");
			p.setpAddress(sc.next());

			Adhar adhar = new Adhar();
			System.out.println("Enter Adhar Number :");
			adhar.setAdharNo(sc.nextLong());
			p.setAdhar(adhar);
			

			s.save(p);
			s.beginTransaction().commit();
			System.out.println("Person Details Saved");
			if (i < n) {
				System.out.println("Enter Next Person Details...!\n");
			}

		}

	}

	@Override
	public void getPersonOnlyUsingPid() {
		Session s = sf.openSession();
		System.out.println("Enter pId u need to See Details :");
		int id = sc.nextInt();
		Person person = s.get(Person.class, id);
		if (person != null && person.getPid() == id) {
			System.out.println(person);
		} else {
			System.out.println("Invalid pId");
		}

	}

	@Override
	public void getAdharOnlyUsingPid() {
		Session s = sf.openSession();
		System.out.println("Enter pId u need to See Details :");
		int id = sc.nextInt();
		Person person = s.get(Person.class, id);
		if (person != null && person.getPid() == id) {
			System.out.println(person.getAdhar());
		} else {
			System.out.println("Invalid pId");
		}

	}

	@Override
	public void updatePersonDetailsUsingPid() {
		Session s = sf.openSession();
		System.out.println("Enter pId u need to update Details :");
		int id = sc.nextInt();
		Person person = s.get(Person.class, id);
		if (person != null && person.getPid() == id) {
			System.out.println("Enter Person Name you Need to Update :");
			person.setpName(sc.next());
			s.update(person);
			s.beginTransaction().commit();
		} else {
			System.out.println("Invalid pId");
		}

	}

	@Override
	public void updateAdharDetailsUsingPid() {
		Session s = sf.openSession();
		System.out.println("Enter pId u need to update Details :");
		int id = sc.nextInt();
		Person person = s.get(Person.class, id);
		if (person != null && person.getPid() == id) {
			Adhar adhar = person.getAdhar();
			System.out.println("Enter Person Adhar Number you Need to Update :");
			adhar.setAdharNo(sc.nextLong());
			s.update(person);
			s.beginTransaction().commit();
		} else {
			System.out.println("Invalid pId");
		}

	}

	@Override
	public void deletePersonOnlyUsingPid() {
		Session s = sf.openSession();
		System.out.println("Enter pId u need to delete Details :");
		int id = sc.nextInt();
		Person person = s.get(Person.class, id);
		if (person != null && person.getPid() == id) {
			person.setAdhar(null);
			s.delete(person);
			s.beginTransaction().commit();
		} else {
			System.out.println("Invalid pId");
		}

	}

	@Override
	public void deleteAdharOnlyUsingPid() {
		Session s = sf.openSession();
		System.out.println("Enter pId u need to delete Details :");
		int id = sc.nextInt();
		Person person = s.get(Person.class, id);
		Adhar adhar = person.getAdhar();
		if (person != null && person.getPid() == id) {
			person.setAdhar(null);
			s.delete(adhar);
			s.beginTransaction().commit();
		} else {
			System.out.println("Invalid pId");
		}

	}


	

}
