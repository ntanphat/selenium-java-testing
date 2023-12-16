package phoneFactory;

public class endUser {

	public static void main(String[] args) {
		PhoneFactory phone;
		phone = getPhone("iphone");
		phone.setPhoneName("iPhone 14 Pro");
		System.out.println(phone.getPhoneName());
		
		phone = getPhone("samsung");
		phone.setPhoneName("Samsung Flip 5G");
		System.out.println(phone.getPhoneName());
	}
	
	public static PhoneFactory getPhone(String phoneType) {
		PhoneFactory phone = null;
		if(phoneType.equals("iphone")) {
			phone = new iphone();
		} else if (phoneType.equals("samsung")){
			phone = new samsung();
		}
		
		return phone;
	}
}
