package chapter17;

import java.io.BufferedReader;
import java.io.FileReader;

public class BA_ReadFromFileMain_02 {

	//FileReader 얘는 문자로 읽는거지? 바이너리 아니고?
	public static void main(String[] args) {
		try (BufferedReader reader = new BufferedReader(new FileReader("output.txt"))) {
			
			String line;
			
			System.out.println("파일 내용.");
			while((line = reader.readLine()) != null) {
				System.out.println(line);
			}//W
			
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
		}

	}

}
