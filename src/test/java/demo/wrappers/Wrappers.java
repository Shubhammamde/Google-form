package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    public void sendkeys(WebElement ele, String key)
    {
        try {
            ele.sendKeys(key);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e);
        }
    }

    public void clickAction(WebElement ele)
    {
        try {
            ele.click();
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e);
        }
    }

    public String localdate()
    {
        String Formatteddate=null;
        LocalDate obj = LocalDate.now();
        DateTimeFormatter myformatobj = DateTimeFormatter.ofPattern("MM/DD/YYYY");
        Formatteddate = obj.format(myformatobj);
        return Formatteddate;
    }

}
