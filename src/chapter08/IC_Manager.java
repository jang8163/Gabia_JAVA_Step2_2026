package chapter08;

public class IC_Manager extends IB_Employee{
	
	String department;

	public IC_Manager(String department,String name, int salary) {
		super(name, salary);
		this.department = department;
		//this.name = name; 
		//this.salary = salary;
	}

	
	

	@Override
	public void work() {
		System.out.println(name + " 팀장이 " + department + " 부서를 관리하고 있습니다.");
	}


	public void approveLeave(String employeeName) {
		System.out.println(name + " 팀장이 " + employeeName + " 부서의 휴가를 승인했습니다.");
		
	}
	
	
	
	

}
