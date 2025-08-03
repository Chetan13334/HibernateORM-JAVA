package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class SLibrary {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int rno;
	private String sname;
	private String surname;
	private String depa;
	
	
	
	public SLibrary() {
		super();
		
	}
	public SLibrary(int rno, String sname, String surname, String depa) {
		super();
		this.rno = rno;
		this.sname = sname;
		this.surname = surname;
		this.depa = depa;
	}
	
	public int getRno() {
		return rno;
	}
	public void setRno(int rno) {
		this.rno = rno;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getSurname() {
		return surname;
	}
	public void setSurname(String surname) {
		this.surname = surname;
	}
	public String getDepa() {
		return depa;
	}
	public void setDepa(String depa) {
		this.depa = depa;
	}
	@Override
	public String toString() {
		return "SLibrary [rno=" + rno + ", sname=" + sname + ", surname=" + surname + ", depa=" + depa + "]";
	}
	
	
	

}
