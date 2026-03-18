Feature: Search

@Mobile @All
Scenario: Verify the functionality of Search TextBox by proviing product name and submit the data.
Given  launch the chrome browser
And Navigate to flipkart site
And click on cross icon of login option
When user provide "Mobile" in search textbox
And  user submit the data by click on search icon
Then validate user search product successfully by pageTitle is "Mobile- Buy Products Online at Best Price in India - All Categories | Flipkart.com".
Then close the Chrome browser

@Laptop
Scenario: Verify the functionality of Search TextBox by proviing product name and submit the data.
Given  launch the chrome browser
And Navigate to flipkart site
And click on cross icon of login option
When user provide "Laptop" in search textbox
And  user submit the data by click on search icon
Then validate user search product successfully by pageTitle is "Laptop- Buy Products Online at Best Price in India - All Categories | Flipkart.com".
Then close the Chrome browser

@TV
Scenario: Verify the functionality of Search TextBox by proviing product name and submit the data.
Given  launch the chrome browser
And Navigate to flipkart site
And click on cross icon of login option
When user provide "TV" in search textbox
And  user submit the data by click on search icon
Then validate user search product successfully by pageTitle is "TV- Buy Products Online at Best Price in India - All Categories | Flipkart.com".
Then close the Chrome browser