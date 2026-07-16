package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
ChromeDriver driver;
WebDriverWait wait;

   public Wrappers(ChromeDriver driver){
    this.driver= driver;
   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    wait = new WebDriverWait(driver, Duration.ofSeconds(10));
   }

 public boolean searchResults(String products) throws InterruptedException{
    boolean status= false;
    driver.get("http://www.flipkart.com/");
    
    Thread.sleep(2000);    
    wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("(//input[contains(@title,'Search')])[1]"))); 
    Actions actions = new Actions(driver);
actions.sendKeys(Keys.ESCAPE).perform();
driver.findElement(By.xpath("(//input[contains(@title,'Search')])[1]")).sendKeys(products);
actions.sendKeys(Keys.ENTER).perform();
wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//div[contains(@class,'MKiFS6')]")));
status=true;
return status;
 }


public boolean SortProducts()throws InterruptedException{
     boolean status= false;
     driver.findElement(By.xpath("//div[text()='Popularity']")).click();
     wait.until(ExpectedConditions.elementToBeClickable(
        By.xpath("//div[text()='Popularity']")));
            Thread.sleep(2000);    

     status=true;
    return status;
}

public boolean printcount()throws InterruptedException{
      boolean status= false;
      List<WebElement> searchResults = driver.findElements(By.xpath("//div[contains(@class, 'MKiFS6')]"));
        int count=0;
       
        for(WebElement result:searchResults){
            String star= result.getText();
            double num = Double.parseDouble(star);
           // int num= Integer.parseInt(star);
            if(num<=4){
                count++;
              status=true; 
            }
        }
     System.out.println("The count is "+ count);
     
       return status;

}

public boolean clickdiscount()throws InterruptedException{
       boolean status= false;
     driver.findElement(By.xpath("(//div[@class='ybaCDx'])[5]")).click();
   Thread.sleep(3000);
     status=true;
       return status;
}


public boolean printTitleDiscount()throws InterruptedException{
       boolean status= false;
         List<WebElement> searchResults = driver.findElements(By.xpath("//div[contains(@class, 'ZFwe')]"));
        for(WebElement ele:searchResults){
            try {
         String title= ele.findElement(By.xpath(".//div[contains(@class, 'Slk')]")).getText();
        String discountText= ele.findElement(By.xpath(".//span[contains(text(), 'off')]")).getText();
        //System.out.println(title);
        //System.out.println(discountText);
        int discount = Integer.parseInt(discountText.replaceAll("[^0-9]", ""));
       // System.out.println(discount);
        if(discount>17){
            System.out.println("Title: "+title+"Discount: "+discount);
            status=true;

        }
} catch (Exception e) {
            System.out.println("Skipping one product");
        }

        }
       return true;

}

public boolean click4stars()throws InterruptedException{
       boolean status= false;
     driver.findElement(By.xpath("(//div[@class='ybaCDx'])[1]")).click();
        Thread.sleep(3000);

     wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
        By.xpath("//div[contains(@class,'RGLWAk')]")));
     status=true;
       return status;

}
public boolean printTitleImg()throws InterruptedException{
       
       Map<Integer, String> products =new TreeMap<>(Collections.reverseOrder());
         List<WebElement> searchResults = driver.findElements(By.xpath("//div[contains(@class, 'RGLWAk')]"));
        for(WebElement ele:searchResults){
            try {
         String title= ele.findElement(By.xpath(".//a[contains(@class, 'pIpigb')]")).getText();
         String reviewsText= ele.findElement(By.xpath(".//span[contains(@class, 'PvbNMB')]")).getText();
         int reviews= Integer.parseInt(reviewsText.replaceAll("[^0-9]", ""));
         WebElement img=ele.findElement(By.xpath(".//img[contains(@loading, 'eager')]"));
         String src= img.getAttribute("src");
         products.put(reviews, "Title : " + title + "\nImage : " + src);

}
catch(Exception e){
System.out.println("Skipping product");
}
        }
        int count= 0;
         for (Map.Entry<Integer, String> entry : products.entrySet()) {

        if (count == 5)
            break;

        System.out.println("Reviews : " + entry.getKey());
        System.out.println(entry.getValue());
        System.out.println("-------------------");

        count++;
    }

    return true;
    }
}

