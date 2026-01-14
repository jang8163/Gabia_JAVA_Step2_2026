package chapter10.MultiInterface;

public class Customer implements  Sell, Buy{

	@Override
	public void buy() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void sell() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void order() {
		// TODO Auto-generated method stub
		Sell.super.order();
	}

	


//	@Override
//	public void order() {
//		// TODO Auto-generated method stub
////		Buy.super.order();
////		Sell.super.order();
//		System.out.println("order");
//	}

	
	
	

	
	/*
	 * @Override public void sell() { System.out.println("판매하기");
	 * 
	 * }
	 * 
	 * @Override public void buy() { System.out.println("구매하기");
	 * 
	 * }
	 * 
	 * 
	 * //추상은 아니지만 오버라이드 가능
	 * 
	 * @Override public void order() { System.out.println("고객 판매 주문"); }
	 */


	
	

}
