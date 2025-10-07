package com.jsp.studentcrud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class StudentInsertOperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			
			String url="jdbc:postgresql://localhost:5432/studentcrud";
			String user="postgres";
			String pass="root";
			
			Connection connect = DriverManager.getConnection(url, user, pass);
			
			String query= "INSERT Into student VALUES(?,?,?,?,?)";
			
			PreparedStatement st = connect.prepareStatement(query);
			
			Scanner sc=new Scanner(System.in);
			
			System.out.println("How many data you have to insert: ");
			int n=sc.nextInt();
			
			for (int i = 1; i <= n; i++) {
				
				System.out.println("Enter id: ");
				int id = sc.nextInt();
				
				sc.nextLine();
				System.out.println("Enter name: ");
				String name=sc.nextLine();
				
				System.out.println("Enter age: ");
				int age= sc.nextInt();
				
				sc.nextLine();
				System.out.println("Enter college name: ");
				String sname=sc.nextLine();
				
//				sc.nextLine();
				System.out.println("Enter address: ");
				String add=sc.nextLine();
				
				st.setInt(1, id);
				st.setString(2, name);
				st.setInt(3, age);
				st.setString(4, sname);
				st.setString(5, add);
				
				st.execute();
				
				System.out.println(i+" Data Inserted");
				
				
			}
			connect.close();
		} 
		
		catch (Exception e) {
			// TODO: handle exception
			
			e.printStackTrace();
		}

	}

}
