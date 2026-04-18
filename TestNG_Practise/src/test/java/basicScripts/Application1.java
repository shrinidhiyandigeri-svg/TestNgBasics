package basicScripts;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Application1 {
@Test
public void signup() {
	System.out.println("signup testcase");
}
@Test(dependsOnMethods="signup")
public void login() {
	Assert.fail();
	System.out.println("login testcase");
}
@Test(dependsOnMethods="login")
public void homrpage() {
	System.out.println("homepage testcase");
}
}
