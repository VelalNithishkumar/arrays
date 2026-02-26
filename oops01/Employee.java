package oops01;

public class Employee {
private int eid;
private String ename;
private long mobile;
private double salary;
private int age;
public int getEid() {
	return eid;
}
public void setEid(int eid) {
	this.eid = eid;
}
public String getEname() {
	return ename;
}
public void setEname(String ename) {
	this.ename = ename;
}
public long getMobile() {
	return mobile;
}
public void setMobile(long mobile) {
	this.mobile = mobile;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}
public int getAge() {
	return age;
}
public void setAge(int age) {
	if(age>18) {
	this.age = age;
	}
	else {
		System.out.println("you are not eligible ");
	}
}
}