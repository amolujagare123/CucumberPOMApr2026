package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

import static stepdefinitions.SharedSD.getDriver;

public class Base {

    WebElement webAction(By locator)
    {
        return getDriver().findElement(locator);
    }

    // click
    public void clickOn(By locator)
    {
        webAction(locator).click();
    }


    // type

    public void setValue(By locator,String value)
    {
        webAction(locator).sendKeys(value);
    }

    // get Text
    public String getElementText(By locator)
    {
        return  webAction(locator).getText();
    }

    // get element text list

    public ArrayList<String> getElementTextList(By locator)
    {

        List<WebElement> wbList = getDriver().findElements(locator);
        ArrayList<String> elementTextList = new ArrayList<>();

        for (WebElement element:wbList)
        {
            elementTextList.add(element.getText());
        }

        return elementTextList;
    }
}
