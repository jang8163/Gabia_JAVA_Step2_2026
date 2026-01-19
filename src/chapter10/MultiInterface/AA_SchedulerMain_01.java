package chapter10.MultiInterface;

import java.util.Scanner;

public class AA_SchedulerMain_01 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		boolean run = true;
		while(run) {
			System.out.println();
			System.out.println("R or r : 한명씩 차례로 할당");
			System.out.println("L or l : 쉬고 있거나 대기가 가장 적은 상담원에게 할당");
			System.out.println("P or p : 업무 skill 값이 높은 상담원에게 할당");
			System.out.println("S or s : 종료");
			System.out.print("전화 상담 방식을 선택하세요 : ");
			
		//방법1(char)
		char input = scan.next().toUpperCase().charAt(0);
		int ch = (int)input;
		
		switch (ch) {
		case 'R', 'r' : {
            a(new AE_RoundRobin());
            break;
        }

        case 'L', 'l' : {
            a(new AD_LeastJob());
            break;
        }

        case 'P', 'p' : {
            a(new AC_PriorityAllocation());
            break;
        }

        case 'S', 's' : {
            System.out.println("시스템을 종료합니다.");
            run = false;
            break;
        } default :{ 
        	System.out.println("지원하지 않는 서비스 입니다.");
        	break;
        
        }
        }//switch
		}//while
 
		
		
	}
	public static void a(AB_Schedular scheduler) {
		scheduler.getNextCall();
		scheduler.sendCallToAgent();

	}

 }




