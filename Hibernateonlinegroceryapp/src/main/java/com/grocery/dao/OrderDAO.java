package com.grocery.dao;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.grocery.bean.GroceryOrder;
import com.grocery.util.HibernateUtil;


public class OrderDAO {

    

    public boolean recordOrder(GroceryOrder groceryOrder) throws Exception {
    	 Transaction transaction = null;
         try (Session session = HibernateUtil.getSessionFactory().openSession()) {
             transaction = session.beginTransaction();
             session.save(groceryOrder);
             transaction.commit();
             return true;
         } catch (Exception e) {
             if (transaction != null) {
                 transaction.rollback();
             }
             e.printStackTrace();
             return false;
             
              
         }
     }
    

    public boolean updateOrderStatus(int orderID, String status) throws Exception {
    	  Transaction transaction = null;
          try (Session session = HibernateUtil.getSessionFactory().openSession()) {
              transaction = session.beginTransaction();
             GroceryOrder order=session.get(GroceryOrder.class, orderID);
              if (order != null) {
            	  order.setStatus(status);
            	  session.update(order);
                  System.out.println("order deleted: " +order);
              }
              transaction.commit();
              return true;
          } catch (Exception e) {
              if (transaction != null) {
                  transaction.rollback();
              }
              e.printStackTrace();
              return false;
          }
    }

    public boolean updateOrderDelivery(int orderID, java.util.Date d, String slot) throws Exception {
    	   Transaction transaction = null;
           try (Session session = HibernateUtil.getSessionFactory().openSession()) {
               transaction = session.beginTransaction();
               GroceryOrder order=session.get(GroceryOrder.class, orderID);
               if (order != null) {
            	   order.setDeliveryDate(d);
            	   order.setDeliverySlot(slot);
            	   session.update(order);
            	   System.out.println("order deleted: " + order);
               }
            	  
               transaction.commit();
               return true;
           } catch (Exception e) {
               if (transaction != null) {
                   transaction.rollback();
               }
               e.printStackTrace();
               return false;
           }
       }
   

    public List<GroceryOrder> findOrdersByCustomer(String customerID) throws Exception {
    	 try (Session session = HibernateUtil.getSessionFactory().openSession()) {
             return session.createQuery("from GroceryOrder",GroceryOrder.class).list();
         }
    	 
    }

    public List<GroceryOrder> findOrdersByDeliverySlot(java.util.Date dd, String slot) throws Exception {
    	 try (Session session = HibernateUtil.getSessionFactory().openSession()) {
             return session.createQuery("from GroceryOrder",GroceryOrder.class).list();
         
    	 }
    }

    
}




