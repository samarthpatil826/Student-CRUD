package com.jsp.studentcrud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class StudentUpdateOperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			
			String url="jdbc:postgresql://localhost:5432/studentcrud";
			String user="postgres";
			String pass="root";
			
			Connection con = DriverManager.getConnection(url, user, pass);
			
//			String query="UPDATE student SET ?=? WHERE id=?";
//			PreparedStatement st = con.prepareStatement(query);
			
			Scanner sc=new Scanner(System.in);
			
			System.out.println("Enter id of student which you have to update: ");
			int temp=sc.nextInt();
			
			sc.nextLine();
			
			System.out.println("What you have to update : 1.name, 2.age, 3.collegename, 4.address");
			String set=sc.nextLine();
			
			PreparedStatement st;
			switch (set) {
			case "name":
				
				System.out.println("Enter the name you want to update: ");
				String nm=sc.nextLine();
				String q1="UPDATE student SET name=? WHERE id=?";
				st=con.prepareStatement(q1);
				
				st.setString(1, nm);
				st.setInt(2, temp);
				
				st.execute();
				
				break;
				
            case "age":
				
				System.out.println("Enter the age you want to update: ");
				String age=sc.nextLine();
				String q2="UPDATE student SET age=? WHERE id=?";
				st=con.prepareStatement(q2);
				
				st.setString(1, age);
				st.setInt(2, temp);
				
				st.execute();
				
				break;
				
           case "collegename":
				
				System.out.println("Enter the collegename you want to update: ");
				String sn=sc.nextLine();
				String q3="UPDATE student SET collegename=? WHERE id=?";
				st=con.prepareStatement(q3);
				
				st.setString(1, sn);
				st.setInt(2, temp);
				
				st.execute();
				
				break;
				
           case "address":
				
				System.out.println("Enter the address you want to update: ");
				String ad=sc.nextLine();
				String q4="UPDATE student SET address=? WHERE id=?";
				st=con.prepareStatement(q4);
				
				st.setString(1, ad);
				st.setInt(2, temp);
				
				st.execute();
				
				break;
				
			}
			
			System.out.println(temp+" id "+set+ " is updated !!");
			
			con.close();
			
			
		} 
		
		catch (Exception e) {
			// TODO: handle exception
			
			e.printStackTrace();
		}

	}

}
