package chapter17;

import java.io.FileInputStream;

public class DB_FileInputStreamMain_05 {

	public static void main(String[] args) {
		
		// 파일 경로 설정
		String filePath = "outputstream.txt";
		//인코딩 -input output 바이너리 코드를 바꿔서 다시 우리가 볼 수 있게 하는 과정
		
		//문자, 영상, 이미지 등 다 됨
		// FileInputStream : 데이터 읽기
		try(FileInputStream fis = new FileInputStream(filePath)){
			
			int byteData;
			System.out.println("파일 내용");
			
			while((byteData = fis.read()) != -1) { //-1 은 다 읽었음 이란 의미 null과 같음
				System.out.print((char)byteData);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("파일 쓰는 도중 오류 발생: " + e.getMessage());
		}
		
	}

}
