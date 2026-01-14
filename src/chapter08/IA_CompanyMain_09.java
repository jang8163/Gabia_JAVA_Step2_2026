package chapter08;

public class IA_CompanyMain_09 {

	public static void main(String[] args) {

		//Employee 객체 생성 후 메서드 사용
		IB_Employee employee = new IB_Employee("장원준", 4000);
		
		employee.work();
		employee.getInfo();
		
		System.out.println("----------------------------");
		
		
		
		//Manager 객체 생성 후 메서드 사용
		IC_Manager manager = new IC_Manager("개발2팀", "장투준", 4200);
		manager.work(); //자기꺼
		manager.getInfo();
		manager.approveLeave(manager.department);
				
		System.out.println("----------------------------");
		
		
		
		//상속개념이 보이게 객체 생성 후 메서드 사용
		IB_Employee a = new IC_Manager("개발3팀","장준", 4300);
		//(Employee 와 Manager 교집합 기능만 가능)
		//Employee.work();
		a.getInfo();
		a.work();
		// 다운캐스팅
		if (a instanceof IC_Manager) {
		    IC_Manager m = (IC_Manager) a;
		    m.approveLeave("개발3팀");
		}

	}

}
