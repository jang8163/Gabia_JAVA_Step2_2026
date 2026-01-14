package chapter14.hashSet;

import java.util.HashSet;
import java.util.Random;
import java.util.TreeSet;

public class LottohasMain_01 {

	public static void main(String[] args) {
		
		//중복허용 x 
		HashSet<Integer> lotto = new HashSet<Integer>();
		
		//Treeset은 중복x + 정렬됨
		//TreeSet<Integer> lotto = new TreeSet<Integer>();
		
		
		while(true) {
			
			int v = new Random().nextInt(45)+1;
			
			lotto.add(v); //오토박싱
			
			if(lotto.size() >= 6) {
				break;
			}//if
			
		}//while
		
		System.out.println(lotto);

	}

}
