package phoneFactory;

public class samsung extends PhoneFactory {
	@Override
	protected void setPhoneName(String phoneName) {
		super.phoneName = phoneName;

	}

	@Override
	protected String getPhoneName() {
		return super.phoneName;
	}
}
