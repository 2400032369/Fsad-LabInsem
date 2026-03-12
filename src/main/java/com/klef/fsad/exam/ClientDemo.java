package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo
{
public static void main(String[] args)
{
Session session = HibernateUtil.getSessionFactory().openSession();
Transaction tx = session.beginTransaction();

Delivery d = new Delivery(1,"Order1","2026-03-12","Delivered");
session.save(d);

tx.commit();

session = HibernateUtil.getSessionFactory().openSession();
tx = session.beginTransaction();

Query<?> q = session.createQuery("delete from Delivery where id=?1");
q.setParameter(1,1);
q.executeUpdate();

tx.commit();
session.close();

System.out.println("Record Deleted");
}
}