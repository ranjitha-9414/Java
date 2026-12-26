package com.kodnest.autotable;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
        Student  stu = new  Student(sc.next(), sc.nextInt(), sc.next());
        
      //step 1: Load the configuration 
        Configuration conf =   new Configuration();
        
        conf.configure("hibernate.cfg.xml");//create object
        
        //Step 2: Create session factory
        
        SessionFactory factory = conf.buildSessionFactory();
        
        //step 3: Open the session
        
        Session session = factory.openSession();
        
        //step 4: Begin transaction 
        Transaction transaction = session.beginTransaction();
        
        //step 5: perform operation
        
        session.persist(stu);
        
        //step 6: commit the transaction
        
        transaction.commit();
        
        //step 7: close session  & session factory
        
        session.close();
        factory.close();

    }
}
