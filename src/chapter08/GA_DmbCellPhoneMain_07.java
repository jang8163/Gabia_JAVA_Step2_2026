package chapter08;

public class GA_DmbCellPhoneMain_07 {

	public static void main(String[] args) {

		//11 JAVA폰 블랙
		
		GB_DmbCellPhone dmbcellphone = new GB_DmbCellPhone(11, "Java 폰", "블랙");

		//상속받은 필드
		System.out.println("모델: " + dmbcellphone.model);
		System.out.println("색상: " + dmbcellphone.color);
		
		//자식 클래스 필드
		System.out.println("채널: " + dmbcellphone.channel);
		System.out.println("--------------------------------");
		
		//전화통화 구현
	
		dmbcellphone.powerOn();
		dmbcellphone.bell();
		dmbcellphone.sendVoice("안녕하세요");
		dmbcellphone.receiveVoice("하이");
		dmbcellphone.powerOff();
		System.out.println("--------------------------------");
		
		//채널
		dmbcellphone.turnOnDmb();
		dmbcellphone.changeChannelDmb(5);
		dmbcellphone.turnOffDmb();
	}

}
