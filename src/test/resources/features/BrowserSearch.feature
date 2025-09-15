Feature: This feature will search multiple browsers.
Background:
  Given I open a browser

Scenario: I search DuckDuckGo
  When I navigate to "https://duckduckgo.com/"
  Given I Search DuckDuckGo for
    |Jeff The Landshark|
  Then I should see DuckDuckGo results

Scenario: I search Google
  When I navigate to "https://google.com/"
  Given I Search Google for
    |Jeff The Landshark|
  Then I should see Google results

Scenario: I search Yandex
  When I navigate to "https://yandex.com/"
  Given I Search Yandex for
    |Jeff The Landshark|
  Then I should see Yandex results