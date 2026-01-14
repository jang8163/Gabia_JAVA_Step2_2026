package chapter07;

public class Student_03 {
	
	public static int serialNum = 10000;
	//public static int studentID =10000;
	int studentID;
	String StudentName;
	int grade;
	String address;

	//생성자
	public Student_03() {
		serialNum++;
		this.studentID = serialNum;
	}

	public String getStudentName() {
		return StudentName;
	}

	public void setStudentName(String studentName) {
		StudentName = studentName;
	}

	public static int getSerialNum() {
		return serialNum;
	}

}
