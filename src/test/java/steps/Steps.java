package steps;

import io.cucumber.java.en.*;
import po.*;

public class Steps {

    DriverManager driverManager;
    DuckDuckGoHomePage duckDuckGoHomePage;
    GoogleHomePage googleHomePage;
    YandexHomePage yandexHomePage;

    @Given("I open a browser")
    public void iOpenABrowser()
    {
        driverManager = new DriverManager();
        duckDuckGoHomePage = new DuckDuckGoHomePage();
        googleHomePage = new GoogleHomePage();
        yandexHomePage = new YandexHomePage();
    }

    @When("I navigate to {string}")
    public void iNavigateTo(String url)
    {
        driverManager.get(url);
    }

    @Given("I Search DuckDuckGo for")
    public void iSearchDuckDuckGoFor(String input)
    {
        duckDuckGoHomePage.inputSearch(input);
    }

    @Then("I should see DuckDuckGo results")
    public void iShouldSeeDuckDuckGoResults()
    {
        duckDuckGoHomePage.retrieveResults();
    }

    @Given("I Search Google for")
    public void iSearchGoogleFor(String input)
    {
        googleHomePage.inputSearch(input);
    }

    @Then("I should see Google results")
    public void iShouldSeeGoogleResults()
    {
        googleHomePage.retrieveResults();
    }

    @Given("I Search Yandex for")
    public void iSearchYandexFor(String input)
    {
        yandexHomePage.inputSearch(input);
    }

    @Then("I should see Yandex results")
    public void iShouldSeeYandexResults()
    {
        yandexHomePage.retrieveResults();
    }
}