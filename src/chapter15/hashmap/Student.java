package chapter15.hashmap;

public class Student {
	
	public int sno; 
	public String name;
	
	public Student(int sno, String name) {
		this.sno = sno;
		this.name = name;
	}

	@Override //가상의 주소 (논리적인 주소)
	public int hashCode() {
		return sno + name.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if(obj instanceof Student) {
		Student student = (Student)obj;
		return (sno == student.sno) && (name.equals(student.name));
		}
		
		return false;
	}

	@Override
	public String toString() {
		return "Student [sno=" + sno + ", name=" + name + "]";
	}
	
	
	
	

}
