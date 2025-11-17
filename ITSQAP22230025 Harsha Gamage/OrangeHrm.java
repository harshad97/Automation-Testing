package TestNGPracticals;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class OrangeHrm {
	
	//Global Variable declaration
	  
	public String baseUrl ="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	  String driverPath ="C:\\Users\\Dell\\eclipse-workspace\\SeleniumTestNG\\ResourceFiles\\ChromeDriver\\V112.exe";
	  public WebDriver driver;
	  
	  
	  @BeforeTest
	  public void lanuchBrowser() {
	  System.out.println("Chrome lauch");
	  System.setProperty("webdriver.chrome.driver", driverPath);
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get(baseUrl);
	}
	  
	 @Test
	 
	 public void OrangeHRMLoginFuntion() throws InterruptedException
	 {
		 //Login to system
		 Thread.sleep(5000);
		 WebElement UserNameTxt = driver.findElement(By.xpath("//input[@name='username']"));
		 UserNameTxt.sendKeys("Admin");
		 
		 WebElement PasswordtextBox = driver.findElement(By.xpath("//input[@name='password']"));
		  PasswordtextBox.sendKeys("admin123");
		  
		  Thread.sleep(2000);
		  
		  
		  WebElement LoginButton = driver.findElement(By.xpath("//button[@type='submit']"));
		  LoginButton.click();
		  
		  System.out.print("Login successfully");
		  
		  //Check the toggle menu
		  Thread.sleep(2000);
		  WebElement Toggle = driver.findElement(By.xpath("//i[@class='oxd-icon bi-chevron-left']"));
		  Toggle.click();
		  
		  //toggle enable
		  Thread.sleep(2000);
		  WebElement Toggle1 = driver.findElement(By.xpath("//i[@class='oxd-icon bi-chevron-right']"));
		  Toggle1.click();
		  
		  
		  //Open time link
		  Thread.sleep(2000);
		  WebElement Timelink = driver.findElement(By.xpath("//a[@href='/web/index.php/time/viewTimeModule']"));
		  Timelink.click();
		  
		  
		  
		//entername
		  
		  Thread.sleep(2000);
		  WebElement EnterName = driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
		  Thread.sleep(2000);
		 
		  EnterName.sendKeys("linda");
		  Thread.sleep(2000);
			 
		  WebElement clickview = driver.findElement(By.xpath("//div[@role='listbox']"));
		  clickview.click();

		  
		  
		//Click view button
		  Thread.sleep(2000);
		  WebElement View = driver.findElement(By.xpath("//button[@type='submit']"));
		  View.click();
		  
		  Thread.sleep(2000);
		  
		  //Check time sheet left arrow
		  WebElement leftA = driver.findElement(By.xpath("//button[@class='oxd-icon-button orangehrm-timeperiod-icon --next']"));
		  Thread.sleep(2000);
		  leftA.click();
		  Thread.sleep(2000);
		  
		  //Check time sheet right arrow
		  WebElement RightA = driver.findElement(By.xpath("//button[@class='oxd-icon-button orangehrm-timeperiod-icon --prev']"));
		  Thread.sleep(2000);
		  RightA.click();
		  Thread.sleep(2000);
		  
		  //Create time sheet 
		  WebElement TimeCr = driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']"));
		  Thread.sleep(2000);
		  TimeCr.click();
		  Thread.sleep(5000);
		  
		 
		  
		  //Create time sheet edit button
		  WebElement TimeShetCreate = driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--ghost']"));
		  Thread.sleep(2000);
		  TimeShetCreate.click();
		  Thread.sleep(2000);
		  
		
		  
		  
		  //Enter project type for hint menu
		  WebElement Project = driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
		
		 
		  
		  Thread.sleep(5000);
		  Project.sendKeys("acme");
		  Thread.sleep(5000);
		 
		  
		  
		  WebElement Auto = driver.findElement(By.xpath("//div[@role='listbox']"));
		  Thread.sleep(2000);
		  Auto.click();
		  
		  //dropdown menu
		  
		  WebElement dropdown = driver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow']"));
		  dropdown.click();
		  Thread.sleep(2000);
		
		  WebElement menu = driver.findElement(By.xpath("//div[@role='listbox']"));
		  Thread.sleep(2000);
		  menu.click();
		  
		  
		  //Enter value to monday
		  
		  WebElement Mon = driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"));
		  Thread.sleep(2000);
		  Mon.sendKeys("4");
		  Thread.sleep(2000);
		  
		  //click and add comment to monday
		  WebElement chaticonMon = driver.findElement(By.xpath("(//button[@class='oxd-icon-button oxd-icon-button--secondary orangehrm-timesheet-icon-comment'])[1]"));
		  Thread.sleep(2000);
		  chaticonMon.click();
		  
		  WebElement Mondycomm = driver.findElement(By.xpath("//textarea[@class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']"));
		  Thread.sleep(2000);
		  Mondycomm.sendKeys("fix login error");
		
		  WebElement Mondaysubmit =driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[4]/div/div/div/form/div[3]/button[2]"));
		  Thread.sleep(2000);
		  Mondaysubmit.click();
		  
		  
         //Enter value to Tuesday
		  
		  WebElement Tue = driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[3]"));
		  Thread.sleep(2000);
		  Tue.sendKeys("8");
		  Thread.sleep(2000);
		  
		  //click and add comment to Tuesday
		  WebElement chaticontuetue = driver.findElement(By.xpath("(//button[@class='oxd-icon-button oxd-icon-button--secondary orangehrm-timesheet-icon-comment'])[2]"));
		  Thread.sleep(2000);
		  chaticontuetue.click();
		  
		  WebElement Tuecomm = driver.findElement(By.xpath("//textarea[@class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']"));
		  Thread.sleep(2000);
		  Tuecomm.sendKeys("fix login button");
		
		  WebElement Tuesubmit =driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[4]/div/div/div/form/div[3]/button[2]"));
		  Thread.sleep(2000);
		  Tuesubmit.click();
		  
          //Enter value to Wed
		  
		  WebElement Wed = driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[4]"));
		  Thread.sleep(2000);
		  Wed.sendKeys("5");
		  Thread.sleep(2000);
		  
		  //click and add comment to wed
		  WebElement chaticontueWed = driver.findElement(By.xpath("(//button[@class='oxd-icon-button oxd-icon-button--secondary orangehrm-timesheet-icon-comment'])[3]"));
		  Thread.sleep(2000);
		  chaticontueWed.click();
		  
		  WebElement Wedcomm = driver.findElement(By.xpath("//textarea[@class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']"));
		  Thread.sleep(2000);
		  Wedcomm.sendKeys("fix compie error");
		
		  WebElement Wedsubmit =driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[4]/div/div/div/form/div[3]/button[2]"));
		  Thread.sleep(2000);
		  Wedsubmit.click();
		  
		  
         //Enter value to Thursday
		  
		  WebElement Thursday = driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[5]"));
		  Thread.sleep(2000);
		  Thursday.sendKeys("8");
		  Thread.sleep(2000);
		  
		  //click and add comment to Thursday
		  WebElement chaticontueThursday = driver.findElement(By.xpath("(//button[@class='oxd-icon-button oxd-icon-button--secondary orangehrm-timesheet-icon-comment'])[4]"));
		  Thread.sleep(2000);
		  chaticontueThursday.click();
		  
		  WebElement Thursdaycomm = driver.findElement(By.xpath("//textarea[@class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']"));
		  Thread.sleep(2000);
		  Thursdaycomm.sendKeys("fix left arrow");
		
		  WebElement Thursdaysubmit =driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[4]/div/div/div/form/div[3]/button[2]"));
		  Thread.sleep(2000);
		  Thursdaysubmit.click();
		  
		  

          //Enter value to Friday
		  
		  WebElement Friday = driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[6]"));
		  Thread.sleep(2000);
		  Friday.sendKeys("3");
		  Thread.sleep(2000);
		  
		  //click and add comment to Friday
		  WebElement chaticontueFriday = driver.findElement(By.xpath("(//button[@class='oxd-icon-button oxd-icon-button--secondary orangehrm-timesheet-icon-comment'])[5]"));
		  Thread.sleep(2000);
		  chaticontueFriday.click();
		  
		  WebElement Fridaycomm = driver.findElement(By.xpath("//textarea[@class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']"));
		  Thread.sleep(2000);
		  Fridaycomm.sendKeys("fix right arrow");
		
		  WebElement Fridaysubmit =driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[4]/div/div/div/form/div[3]/button[2]"));
		  Thread.sleep(2000);
		  Fridaysubmit.click();
		  
		//save
		  Thread.sleep(2000);
		  WebElement save = driver.findElement(By.xpath("//button[@type='submit'][1]"));
		  Thread.sleep(2000);
		  save.click();
		  
		  
		//submit
		  Thread.sleep(2000);
		  WebElement submit = driver.findElement(By.xpath("(//button[@type='button'])[12]"));
		  Thread.sleep(2000);
		  submit.click();
		  
		  
		  
		  
		//Comment
		  Thread.sleep(2000);
		  WebElement comment = driver.findElement(By.xpath("//textarea[@class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']"));
		  comment.sendKeys("Approved");
		  
		  
		 //Approve Button
		  Thread.sleep(2000);
		  WebElement Approve = driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--success orangehrm-left-space']"));
		  Approve.click();
		  


	 }
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	
	
	

	@AfterTest
	 public void AfterTestMethod() throws InterruptedException
	 
	 {
		 System.out.print("bye");
		 
		 Thread.sleep(5000);
		 
	 }
	  
	  
}
