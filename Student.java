
public class Student {
	int studentId;
	String studentName;
	long mobileNo;
	void displayStudentDetails(){
		System.out.println("Studentid:"+studentId);
		System.out.println("StudentName:"+studentName);
		System.out.println("MobileNumber:"+mobileNo);
		
	}
	static void showStudent() {
		Student s=new Student();
		s.studentId=11;
		s.studentName="nithish kumar";
		s.mobileNo=9434343433l;
		s.displayStudentDetails();
	}


	public static void main(String[] args) {
	showStudent();
		
	}

}
