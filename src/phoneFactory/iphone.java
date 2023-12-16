package phoneFactory;

public class iphone extends PhoneFactory{

	@Override
	protected void setPhoneName(String phoneName) {
		super.phoneName = phoneName;
		
	}

	@Override
	protected String getPhoneName() {
		return super.phoneName;
	}

}
