package com.AnuragIT.dao.impl;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.AnuragIT.dao.StudentDAO;
import com.AnuragIT.entity.StudentCompositeKey;
import com.AnuragIT.entity.StudentEntity;

public class StudentDAOImpl implements StudentDAO {
	private EntityManagerFactory factory = Persistence.createEntityManagerFactory("CompositeKey");

	@Override
	public void saveStudent(StudentEntity entity) {
		EntityManager entityManager = factory.createEntityManager();
		EntityTransaction tx = entityManager.getTransaction();
		tx.begin();
		try {
			entityManager.persist(entity);
			tx.commit();
			System.out.println("Student is persisted to the DataBase....");
		}
		catch(Exception e) {
			tx.rollback();
			System.out.println("Issue in persisting StudentEntity : " + e);
			
		}
		finally {
			entityManager.close();
		}
	}

	@Override
	public StudentEntity fetchStudent(StudentCompositeKey compositeKey) {
		EntityManager entityManager = factory.createEntityManager();
		StudentEntity entity = entityManager.find(StudentEntity.class, compositeKey);
		entityManager.close();
		return entity;
	}
}






/*
 * IN JPA
 * find() :- to load early. 
 * getReference():-  to load lazy. 
 * 
 * IN HIBERNAATE:- 
 * load():- to load lazy 
 * get():- to load early 
 * */

