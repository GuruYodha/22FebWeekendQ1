package com.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.model.Student;
import com.util.HibernateUtil;

public class MainApp {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== HIBERNATE CRUD MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Fetch All Students");
            System.out.println("3. Fetch Student By ID");
            System.out.println("4. Fetch Student By Name");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    fetchAll();
                    break;
                case 3:
                    fetchById();
                    break;
                case 4:
                    fetchByName();
                    break;
                case 5:
                    updateStudent();
                    break;
                case 6:
                    deleteStudent();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        HibernateUtil.getSessionFactory().close();
    }

    public static void addStudent() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        sc.nextLine(); 

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        Student student = new Student(name, email, marks);
        session.save(student);

        tx.commit();
        session.close();

        System.out.println("Student Added Successfully!");
    }

    public static void fetchAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Student> list = session.createQuery("from Student", Student.class).list();

        if (list.isEmpty()) {
            System.out.println("No Records Found!");
        } else {
            for (Student s : list) {
                System.out.println(s.getId() + " | " + s.getName() + " | " + s.getEmail() + " | " + s.getMarks());
            }
        }

        session.close();
    }

   
    public static void fetchById() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        Student student = session.get(Student.class, id);

        if (student != null) {
            System.out.println(student.getId() + " | " + student.getName() + " | "
                    + student.getEmail() + " | " + student.getMarks());
        } else {
            System.out.println("Student Not Found!");
        }

        session.close();
    }

 
    public static void fetchByName() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        Query<Student> query = session.createQuery(
                "from Student where name=:name", Student.class);
        query.setParameter("name", name);

        List<Student> list = query.list();

        if (list.isEmpty()) {
            System.out.println("No Student Found!");
        } else {
            list.forEach(s ->
                System.out.println(s.getId() + " | " + s.getName() + " | "
                        + s.getEmail() + " | " + s.getMarks())
            );
        }

        session.close();
    }

    public static void updateStudent() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter ID to Update: ");
        int id = sc.nextInt();

        Student student = session.get(Student.class, id);

        if (student != null) {
            sc.nextLine();

            System.out.print("Enter New Name: ");
            student.setName(sc.nextLine());

            System.out.print("Enter New Email: ");
            student.setEmail(sc.nextLine());

            System.out.print("Enter New Marks: ");
            student.setMarks(sc.nextDouble());

            session.update(student);
            tx.commit();

            System.out.println("Student Updated Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }

        session.close();
    }


    public static void deleteStudent() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter ID to Delete: ");
        int id = sc.nextInt();

        Student student = session.get(Student.class, id);

        if (student != null) {
            session.delete(student);
            tx.commit();
            System.out.println("Student Deleted Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }

        session.close();
    }
}