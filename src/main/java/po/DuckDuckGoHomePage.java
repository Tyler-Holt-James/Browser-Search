package po;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;

public class DuckDuckGoHomePage extends DriverManager
{
    private final By SEARCH_ID_HOME = By.id("searchbox_input");

    public void inputSearch(String input)
    {
        WebElement searchBox = webDriver.findElement(SEARCH_ID_HOME);
        searchBox.sendKeys(input);
        searchBox.submit();
    }

    public void retrieveResults()
    {
        WebElement resultsContainer = webDriver.findElement(By.cssSelector("[data-area='mainline']"));
        List<WebElement> results = resultsContainer.findElements(By.tagName("li"));
        Assert.assertFalse(results.isEmpty());
    }
}
