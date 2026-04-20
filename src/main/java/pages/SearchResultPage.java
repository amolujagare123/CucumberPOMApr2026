package pages;

import org.openqa.selenium.By;

import java.util.AbstractList;
import java.util.ArrayList;

public class SearchResultPage extends Base{


    By crossBtn = By.xpath("//button[contains(@aria-label,'Dismiss')]");

    public void clickCrossBtn()
    {
        clickOn(crossBtn);
    }

    By hotelListElement = By.xpath("//div[@data-testid='title']");
    
    public ArrayList<String> getHotelList()
    {
        return getElementTextList(hotelListElement);
    }
}
