package com.klef.fsad.exam;

import java.util.Date;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();

        Session session = sf.openSession();

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert");
        System.out.println("2. View By ID");

        int choice = sc.nextInt();

        if(choice == 1)
        {
            Transaction tx = session.beginTransaction();

            Course c = new Course();

            sc.nextLine();

            System.out.println("Enter Course Name");
            c.setName(sc.nextLine());

            System.out.println("Enter Description");
            c.setDescription(sc.nextLine());

            System.out.println("Enter Status");
            c.setStatus(sc.nextLine());

            c.setDate(new Date());

            session.save(c);

            tx.commit();

            System.out.println("Record Inserted Successfully");
        }

        else if(choice == 2)
        {
            System.out.println("Enter Course ID");
            int id = sc.nextInt();

            Course c = session.get(Course.class, id);

            if(c != null)
            {
                System.out.println("ID : " + c.getId());
                System.out.println("Name : " + c.getName());
                System.out.println("Description : " + c.getDescription());
                System.out.println("Date : " + c.getDate());
                System.out.println("Status : " + c.getStatus());
            }
            else
            {
                System.out.println("Course Not Found");
            }
        }

        session.close();
        sf.close();
        sc.close();
    }
}