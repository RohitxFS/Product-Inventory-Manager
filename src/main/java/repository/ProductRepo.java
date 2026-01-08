package repository;

import org.hibernate.Session;
import org.hibernate.Transaction;

import entity.Product;
import util.ProUtil;

public class ProductRepo {
	
	// Add product
	public void addProduct(Product p) {
		Session session = ProUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();
		
		session.persist(p);
		tx.commit();
		session.close();
		
		System.out.println("Product Added Successfully !! ");
	}
	
//	 View all products
	 public void viewProduct() {
		 Session session = ProUtil.getSessionFactory().openSession();
		 session.createQuery("from Product " , Product.class)
		 .getResultList()
		 .forEach(System.out::println);
		 
		 session.close();
	 }
	 
//	 Update quantity
	 public void updateQuantity(int id , int quantity) {
		 Session session = ProUtil.getSessionFactory().openSession();
		 Transaction tx = session.beginTransaction();
		 
		 Product p = session.find(Product.class, id);
		 
		 if(p != null) {
			 p.setQuantity(quantity);
			 System.out.println("Quantity Updated");
		 } else {
			 System.out.println("Product not found ");
		 }
		 tx.commit();
		 session.close();
	 }
	 
//	 Delete product by ID
	 public void deleteProduct(int id) {
		 Session session = ProUtil.getSessionFactory().openSession();
		 Transaction tx = session.beginTransaction();
		 
		 Product p = session.find(Product.class,id);
		 
		 if(p != null) {
			 session.remove(p);
			 System.out.println("Product Deleted Successfully! ID : " + id);
		 } else {
			 System.out.println("Product not found with ID: " + id);
		 }
		 tx.commit();
		 session.close();
	 }
}
