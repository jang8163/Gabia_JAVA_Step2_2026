package chapter14.treeset;

import java.util.Comparator;

public class DD_AgeComparator implements Comparator<DB_Employee>{

	@Override
	public int compare(DB_Employee e1, DB_Employee e2) {

		
		return Integer.compare(e1.age(), e2.age());
	}

}
