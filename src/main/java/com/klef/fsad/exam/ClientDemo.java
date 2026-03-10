package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo
{
 public static void main(String[] args)
 {
  SessionFactory sf = new Configuration().configure().buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  // Insert Record 1
  Library l1 = new Library();
  l1.setName("Central Library");
  l1.setDescription("Main Library");
  l1.setDate(new Date());
  l1.setStatus("Active");
  session.save(l1);

  // Insert Record 2
  Library l2 = new Library();
  l2.setName("Digital Library");
  l2.setDescription("Online Resources");
  l2.setDate(new Date());
  l2.setStatus("Active");
  session.save(l2);

  // Delete Record (ID = 1)
  Library lib = session.get(Library.class,1);
  if(lib != null)
  {
   session.delete(lib);
  }

  tx.commit();

  session.close();
  sf.close();
 }
}