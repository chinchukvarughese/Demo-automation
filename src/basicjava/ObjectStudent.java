package basicjava;

public class ObjectStudent {
	int studentId;
	String studentName;
	String studentCourse;
	
	public void printDetails() {
		System.out.println(studentId);
		System.out.println(studentName);
		System.out.println(studentCourse);
	}

	public static void main(String[] args) {
		ObjectStudent student1=new ObjectStudent();
		student1.studentId=101;
		student1.studentName="Annakutty";
		student1.studentCourse="bca";
		student1.printDetails();
		
		ObjectStudent student2=new ObjectStudent();
		student2.studentId=102;
		student2.studentName="Hezlin";
		student2.studentCourse="bpharm";
		student2.printDetails();

	}

}
