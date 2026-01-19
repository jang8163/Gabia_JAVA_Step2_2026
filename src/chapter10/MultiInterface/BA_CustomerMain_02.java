package chapter10.MultiInterface;

public class BA_CustomerMain_02 {

	public static void main(String[] args) {

		BB_Customer customer = new BB_Customer();
		System.out.println("-------Buy--------");
		BC_Buy buyer = customer;
		buyer.buy();
		buyer.order();
		
		System.out.println("-------Sell--------");
		BD_Sell seller = customer;
	    seller.sell();
		seller.sellorder();
		seller.order();

		// seller 부모 | Customer 자식
		//다운캐스팅
		if (seller instanceof BB_Customer) {
			BB_Customer customer2 = (BB_Customer) seller;
			System.out.println("-------Down Chasting-------");
			customer2.buy();
			customer2.sell();
			customer2.sellorder();
			customer2.order();
		} // if
	}

}
