package com.AnuragIT.client;

import com.AnuragIT.dao.StudentDAO;
import com.AnuragIT.dao.impl.StudentDAOImpl;
import com.AnuragIT.entity.StudentCompositeKey;
import com.AnuragIT.entity.StudentEntity;

public class Tester {

	public static void main(String[] args){
		StudentDAO dao = new StudentDAOImpl();
		
		//Save a Student Entity 
//		StudentCompositeKey compositeKey = new StudentCompositeKey();
//		compositeKey.setRollNumber(102);
//		compositeKey.setSection("A");
//		
//		StudentEntity entity = new StudentEntity();
//		entity.setCompositeKey(compositeKey);
//		entity.setStudentName("Anupam Tiwari");
//		entity.setMarks(800);
//		dao.saveStudent(entity);
		
		
		
		//Fetch Student 
		StudentCompositeKey compositeKey= new StudentCompositeKey();
		compositeKey.setRollNumber(101);
		compositeKey.setSection("A");
		
		StudentEntity entity = dao.fetchStudent(compositeKey);
		System.out.println("Name: "+entity.getStudentName());
		System.out.println("Marks: "+entity.getMarks());
	}

}





