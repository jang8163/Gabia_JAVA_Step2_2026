package chapter14.stack;

import java.util.Stack;

public class CoinMain_03 {

	public static void main(String[] args) {
		
		Stack<Coin> coinBox = new Stack<Coin>();
		
		coinBox.push(new Coin(20000));
		coinBox.push(new Coin(500000));
		coinBox.push(new Coin(100000));
		coinBox.push(new Coin(50000));
		coinBox.push(new Coin(300000));

		System.out.println(!coinBox.isEmpty()); //데이터 있지? 
		
		while(!coinBox.isEmpty()) {
			Coin coin = coinBox.pop();
			System.out.println("꺼내온 돈: " + coin.getValue());
		}
	}

}
