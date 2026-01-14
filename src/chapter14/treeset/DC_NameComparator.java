package chapter14.treeset;

import java.util.Comparator;

public class DC_NameComparator implements Comparator<DB_Employee> {

	@Override
	public int compare(DB_Employee e1, DB_Employee e2) {
		
		return e1.name().compareToIgnoreCase(e2.name()); //오름차순
	}

	
}
