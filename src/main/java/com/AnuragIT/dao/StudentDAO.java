package com.AnuragIT.dao;

import com.AnuragIT.entity.StudentCompositeKey;
import com.AnuragIT.entity.StudentEntity;

public interface StudentDAO {
	void saveStudent(StudentEntity entity);
	StudentEntity fetchStudent(StudentCompositeKey compositeKey);
}

 