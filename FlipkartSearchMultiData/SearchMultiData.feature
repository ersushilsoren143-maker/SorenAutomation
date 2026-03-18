Feature: Search

@multi @smoke @regression
Scenario Outline:  Verify the functionality of Search TextBox by proviing product name and submit the data.
Given  launch the chrome browser
And Navigate to flipkart site
And click on cross icon of login option
When user provide <Search> in search textbox
And  user submit the data by click on search icon
Then validate user search product successfully by pageTitle is <Expected_Titles>.
Then close the Chrome browser


Examples:
     |  Search   | Expected_Titles  |
     |  "AC"   | "AC- Buy Products Online at Best Price in India - All Categories \| Flipkart.com"   |
     |  "Fan"   | "Fan- Buy Products Online at Best Price in India - All Categories \| Flipkart.com"   |
     |  "Bottle"   | "Bottle- Buy Products Online at Best Price in India - All Categories \| Flipkart.com"   |
     
     