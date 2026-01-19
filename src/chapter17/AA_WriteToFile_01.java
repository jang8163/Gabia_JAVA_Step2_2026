package chapter17;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.Scanner;

public class AA_WriteToFile_01 {

	public static void main(String[] args) {
	
		Scanner scan = new Scanner(System.in);

		System.out.print("파일에 저장할 내용을 입력하세요: ");
		String content = scan.nextLine();
		//보조입출력장치
		//BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"));
		//이런식으로 밖에서 쓸거면 main 옆에 throw IOException 써야 돼 -> 너 이 파일 없으면 어떡할래?
		try(BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"))) {
			//FileWriter -> 파일을 읽어옴
			//workspace에 파일이 저장됨 -> 무슨 원리로 생성됨? 객체가 힙말고 어떻게 저장됨?
			writer.write(content);
			System.out.println("내용이 파일에 저장되었습니다.");
			//FileWriter에서 쓸때 시간이 너무 오래 걸림 
			//BufferedWriter ->보조 입출력 방지
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("파일을 쓰는 도중 오류 발생" + e.getMessage());
		} finally {
			scan.close();  //->외부에서 끌어올때는 close를 해줘야 함..?
		}
		
		
//		[ OS 파일 시스템 ]
//		        ↑
//		    FileWriter   ← 실제 파일 생성 + 파일 핸들
//		        ↑
//		  BufferedWriter ← 메모리 버퍼
//		        ↑
//		   writer.write()
	}

}
