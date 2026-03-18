package com.AnuragIT.entity;
import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class StudentCompositeKey implements Serializable{
	
	private static final long serialVersionUID = 1L;

	@Column(name = "ROLLNO")
	private Integer rollNumber;
	
	@Column(name = "SECTION") //optional
	private String section;

	public Integer getRollNumber() {
		return rollNumber;
	}

	public void setRollNumber(Integer rollNumber) {
		this.rollNumber = rollNumber;
	}

	public String getSection() {
		return section;
	}

	public void setSection(String section) {
		this.section = section;
	} 
	
	
	@Override
	public int hashCode() {
		return Objects.hash(rollNumber , section);
	}
	
	@Override
	public boolean equals(Object o) {
		if(this == o ) {
			return true;
		}
		
		if(!(o instanceof StudentCompositeKey)) {
			return false;
		}
		StudentCompositeKey that = (StudentCompositeKey) o;
		return Objects.equals(section, that.section)&& 
				Objects.equals(rollNumber, that.rollNumber);
	}
}

