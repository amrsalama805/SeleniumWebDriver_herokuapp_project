package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.sql.Driver;

public class HoversPage {
   private WebDriver driver;
   private By figureBox = By.className("figure");
   private By figureCaption = By.className("figcaption");
   
   public HoversPage(WebDriver driver){

       this.driver=driver;
   }

   public FigureCaption hoverOverFigure(int index){
       WebElement figure = driver.findElements(figureBox).get(index-1);
       Actions actions = new Actions(driver);
       actions.moveToElement(figure).perform();
       return new FigureCaption(figure.findElement(figureCaption));
   }

   public class FigureCaption {
       private WebElement caption;
       private By header = By.tagName("h5");
       private By link = By.tagName("a");

       public FigureCaption(WebElement caption){
           this.caption = caption;
       }

       public boolean isCaptionDisplayed(){
        // return driver.findElement(figureCaption).isDisplayed();
          return caption.isDisplayed();
       }

       public String GetName(){
          return caption.findElement(header).getText();

       }

       public String GetLinkText(){
          return caption.findElement(link).getText();
       }

       public String GetLink(){
          return caption.findElement(link).getAttribute("href");
       }

   }

}
