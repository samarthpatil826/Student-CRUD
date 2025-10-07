package com.jsp.studentcrud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class StudentReadOperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			
			String url="jdbc:postgresql://localhost:5432/studentcrud";
			String user="postgres";
			String pass="root";
			
			Connection con = DriverManager.getConnection(url, user, pass);
			
			String query="SELECT * FROM student Where id=?";
			
			PreparedStatement st = con.prepareStatement(query);
			
			Scanner sc=new Scanner(System.in);
			
			System.out.println("Enter the id: ");
			int id=sc.nextInt();
			
			st.setInt(1, id);
			st.execute();
			
			ResultSet rs = st.getResultSet();
			
			while (rs.next()) {
				
				int i=rs.getInt(1);
				String n=rs.getString(2);
				int a=rs.getInt(3);
				String sn=rs.getString(4);
				String ad=rs.getString(5);
				
				System.out.print("id: "+i+" name: "+n+" age: "+a+" college name: "+sn+" address: "+ad);
				System.out.println();
			}
			
			
			con.close();
			
		} 
		
		catch (Exception e) {
			// TODO: handle exception
			
			e.printStackTrace();
		}

	}

}
