package org.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static Scanner sc = new Scanner(System.in);

    // create
    public static void addStudent(){
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter course: ");
        String course = sc.nextLine();

        Transaction tx = null;

        try (Session session = HibernateUtil.getFactory().openSession()){
            tx = session.beginTransaction();
            Student student = new Student(name, email, course);
            session.persist(student);
            tx.commit();

            System.out.println("Student added successfully!");
        } catch (Exception e){
            if (tx != null && tx.isActive()){
                tx.rollback();
            }

            e.printStackTrace();
        }
    }

    // read
    public static void viewStudents(){
        try (Session session = HibernateUtil.getFactory().openSession()) {

            List<Student> studens = session.createSelectionQuery(
                    "from Student", Student.class
            ).getResultList();

            System.out.println("\n-------- Student Records -------");

            for (Student s : studens){
                System.out.println(s);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    // update
    public static void updateStudent(){
        System.out.println("Enter student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Transaction tx = null;

        try (Session session = HibernateUtil.getFactory().openSession()){
            tx = session.beginTransaction();
            Student student = session.get(Student.class, id);

            if (student != null){
                System.out.println("Enter new name: ");
                student.setName(sc.nextLine());

                System.out.println("Enter new email: ");
                student.setEmail(sc.nextLine());

                System.out.println("Enter new course: ");
                student.setCourse(sc.nextLine());

                tx.commit();

                System.out.println("Student updated successfully!");
            } else{
                tx.rollback();
                System.out.println("Student not found!");
            }
        } catch (Exception e){
            if (tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
        }
    }

    // delete
    public static void deleteStudent(){
        System.out.println("Enter student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Transaction tx = null;

        try (Session session = HibernateUtil.getFactory().openSession()){
            tx = session.beginTransaction();
            Student student = session.get(Student.class, id);

            if(student != null){
                session.remove(student);
                tx.commit();
                System.out.println("Student deleted successfull!");
            } else{
                tx.rollback();
                System.out.println("Student not found!");
            }

        } catch (Exception e){
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        while(true){
            System.out.println("\n====== Student Management ======");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            switch (choice){
                case "1":
                    addStudent();
                    break;
                case "2":
                    viewStudents();
                    break;
                case "3":
                    updateStudent();
                    break;
                case "4":
                    deleteStudent();
                    break;
                case "5":
                    HibernateUtil.shutdown();
                    sc.close();
                    System.out.println("Application closed!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}