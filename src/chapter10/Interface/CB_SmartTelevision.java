package chapter10.Interface;
                                                                        
public class CB_SmartTelevision implements CD_Remote, CC_Searchable{
//public class SmartTelevision extends a implements Remote, Searchable{
//         이게 약간 관리자 페이지?       모든 뼈대가 다 들어와야 함.            
	private int volume;
	
	@Override
	public void search(String url) {
		System.out.println(url + "을 검색합니다.");
		
	}

	@Override
	public void turnOn() {
		System.out.println("TV를 켭니다.");
		
	}

	@Override
	public void turnOff() {
		System.out.println("TV를 끕니다.");
		
	}

	@Override
	public void setVolume(int volume) {
		           //remote?
		if(volume > CD_Remote.MAX_VOLUME) {
			this.volume = CD_Remote.MAX_VOLUME;
			
		}else if(volume < CD_Remote.MIN_VOLUME) {
			this.volume = CD_Remote.MIN_VOLUME;
		}else{
			this.volume = volume;
		}
		System.out.println("현재 TV 볼륨: " + this.volume);
	 
	}

}
