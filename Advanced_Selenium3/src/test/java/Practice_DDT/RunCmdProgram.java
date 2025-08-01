package Practice_DDT;

import org.testng.annotations.Test;


public class RunCmdProgram {
	@Test

	public void CmdSimpleProgram()
	{
		String Url=System.getProperty("url");
		String Browser=System.getProperty("browser");
		String Username=System.getProperty("username");
		String Password=System.getProperty("password");
		System.out.println(Url);
		System.out.println(Browser);
		System.out.println(Username);
		System.out.println(Password);
	}

}
