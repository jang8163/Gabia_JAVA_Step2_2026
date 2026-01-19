package chapter15.hashmap;

public class FA_MemberHashMapMain_06 {

	public static void main(String[] args) {
		
		FC_MemberHashMap memberHashMap = new FC_MemberHashMap();

		memberHashMap.addMember(new FB_Member(1001, "이수정"));
		memberHashMap.addMember(new FB_Member(1002, "박진영"));
		memberHashMap.addMember(new FB_Member(1003, "김우진"));

		FB_Member memberJung = new FB_Member(1004, "정하나");
		memberHashMap.addMember(memberJung);

		
		memberHashMap.showAllMember();

		memberHashMap.removeMember(1002);
		// 중복이 안됨
		memberHashMap.addMember(new FB_Member(1003, "김우진"));
		memberHashMap.showAllMember();

	}

}
