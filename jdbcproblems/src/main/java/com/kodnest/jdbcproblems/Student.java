package com.kodnest.jdbcproblems;

import java.util.Objects;

public class Student {

	int id;
	String name;
	String gender;
	int age;
	String college;
	String university;
	int tenthmarks;
	int twelthmarks;
	int degreemarks;
	Address address;//Aggregation
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Student(int id, String name, String gender, int age, String college, String university, int tenthmarks,
			int twelthmarks, int degreemarks, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.age = age;
		this.college = college;
		this.university = university;
		this.tenthmarks = tenthmarks;
		this.twelthmarks = twelthmarks;
		this.degreemarks = degreemarks;
		this.address = address;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getCollege() {
		return college;
	}
	public void setCollege(String college) {
		this.college = college;
	}
	public String getUniversity() {
		return university;
	}
	public void setUniversity(String university) {
		this.university = university;
	}
	public int getTenthmarks() {
		return tenthmarks;
	}
	public void setTenthmarks(int tenthmarks) {
		this.tenthmarks = tenthmarks;
	}
	public int getTwelthmarks() {
		return twelthmarks;
	}
	public void setTwelthmarks(int twelthmarks) {
		this.twelthmarks = twelthmarks;
	}
	public int getDegreemarks() {
		return degreemarks;
	}
	public void setDegreemarks(int degreemarks) {
		this.degreemarks = degreemarks;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	@Override
	public int hashCode() {
		return Objects.hash(address, age, college, degreemarks, gender, id, name, tenthmarks, twelthmarks, university);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return Objects.equals(address, other.address) && age == other.age && Objects.equals(college, other.college)
				&& degreemarks == other.degreemarks && Objects.equals(gender, other.gender) && id == other.id
				&& Objects.equals(name, other.name) && tenthmarks == other.tenthmarks
				&& twelthmarks == other.twelthmarks && Objects.equals(university, other.university);
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", gender=" + gender + ", age=" + age + ", college=" + college
				+ ", university=" + university + ", tenthmarks=" + tenthmarks + ", twelthmarks=" + twelthmarks
				+ ", degreemarks=" + degreemarks + ", address=" + address + "]";
	}
	
	
	
}
