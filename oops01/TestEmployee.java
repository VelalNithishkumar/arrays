package oops01;

public class TestEmployee {
public static void main(String []args) {
	
	Employee emp1=new Employee();
//	The field Employee.salary is not visible
emp1.setEid(21);	
emp1.setEname("nithish");
emp1.setMobile(756960144);
emp1.setSalary(100000.00);
emp1.setAge(15);

//emp1.setEname("nithish");
//emp1.setMobile(928383729l);
//emp1.setSalary(100000.00);
System.out.println("employee Id"+emp1.getEid());
System.out.println("employee name"+emp1.getEname());
System.out.println("employee mobile"+emp1.getMobile());
System.out.println("Employee salary"+emp1.getSalary());
System.out.println("Employee age"+emp1.getAge());

}}