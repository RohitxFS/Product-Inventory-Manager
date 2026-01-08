package com.hibernateSec.Product_Inventory_Manager;

import java.util.Scanner;

import entity.Product;
import repository.ProductRepo;

public class Menu {
	
	public void showMenu() {
		Scanner sc = new Scanner(System.in);
		ProductRepo repo = new ProductRepo();
		
		while(true) {
			System.out.println("\n--- Product Menu ---");
			System.out.println("1. Add New Product ");
			System.out.println("2. View All Product ");
			System.out.println("3. Update Quantity ");
			System.out.println("4. Delete Product By ID ");
			System.out.println("5. Exit");
			System.out.println("Choose : ");
		
		int choice = sc.nextInt();
		sc.nextLine();
	
		switch(choice) {
		
		case 1:
			System.out.println("Enter Product Name : ");
			String name = sc.nextLine();
			
			System.out.println("Enter Price : ");
			double price = sc.nextDouble();
			
			System.out.println("Enter the Quantity : ");
			int quantity = sc.nextInt();
			
			sc.nextLine();
			
			System.out.println("Enter Manufacturer : ");
			String manufacturer = sc.nextLine();
		   
			Product p = new Product(name , price , quantity , manufacturer);
			repo.addProduct(p);
			break;
			
		case 2:
		 System.out.println("All Products : ");
		 repo.viewProduct();
		 break;
		 
		case 3: 
			System.out.println("Update Quantity By Product ID : ");
			int updateId = sc.nextInt();
			
			System.out.println("Enter New Updated Quantity : ");
			int newQuantity = sc.nextInt();
			sc.nextLine();
			
			repo.updateQuantity(updateId, newQuantity);
			break;
			
		case 4: 
			System.out.println("Delete Product By ID");
			int deleteId = sc.nextInt();
			sc.nextLine();
			
			repo.deleteProduct(deleteId);
			break;
			
		case 5:
			System.out.println("Thanks , exiting ... ");
			return;
			
			default:
				System.out.println("Invalid Option");
				sc.close();
			
		}
		}
	}

}
