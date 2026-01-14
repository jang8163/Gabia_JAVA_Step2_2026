package chapter13;


//제네릭 <>
public class General <T>{ //<> 안은 오브젝트를 의미 <>는 Object 타입이다
	
	public void printArr(T[] arr) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print(" " + arr[i]);
		}
		System.out.println();
	}

}
