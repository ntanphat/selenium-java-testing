package testNG;

import org.testng.Assert;

public class Topic_01_Assert {
	public static void main(String[] args) {
		String fullName = "Automation Testing";
		//Assert true, expected true
		Assert.assertTrue(fullName.contains("automation"));
		
		//Assert false, expected false
		Assert.assertFalse(fullName.contains("manual"));
		
		//Assert Equal, actual result = expected result
		Assert.assertEquals(fullName, "Manual Testing");
	}
}
