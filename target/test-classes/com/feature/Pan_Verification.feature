Feature: Check the Pan Verification Functionality

#Scenario: Check Enter Invalid Pan number
#Given User Launch Url
#When User enter mobile number "7358302581" and Navigate to Next Page
#When Click Continue for All
#When User enter invalid Pan Number "YUUDSHUSF"
#Then Verify the Popup

Scenario: Check Already Exist Pan Number
Given User Launch Url
When User enter mobile number "7358302581" and Navigate to Next Page
When Click Continue for All
When User Click Aadhar Verified Successfully (Click Here) button
When User enter Already Exist Pan Number "HBAPS9984R"
Then Verify the Popup
When User enter invalid Pan Number "UHDHDHDHDH"
Then Verify the Invalid Popup
Then User Leave Empty Space in Enter your Pan No Field Click Next and Verify the Enter pan number Popup
And User enter Pan Card no "BQOPV3374B" and click Next






