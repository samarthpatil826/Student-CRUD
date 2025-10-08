package com.jsp.studentcrud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class StudentDeleteOperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			
			String url="jdbc:postgresql://localhost:5432/studentcrud";
			String user="postgres";
			String pass="root";
			
			Connection con = DriverManager.getConnection(url, user, pass);
			
			String query="DELETE FROM student where id=?";
			
			PreparedStatement st = con.prepareStatement(query);
			
			Scanner sc=new Scanner(System.in);
			
			System.out.println("Enter id of student which you have to delete");
			int temp=sc.nextInt();
			
			st.setInt(1, temp);
			
			st.execute();
			
			System.out.println(temp+" Data Deleted");
			
			con.close();
			
		} 
		
		catch (Exception e) {
			// TODO: handle exception
			
			e.printStackTrace();
		}

	}

}
