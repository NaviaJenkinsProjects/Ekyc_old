Feature: Check the Documents Upload Flow Functionally  

Feature: Documents Verification Flow 


Scenario: Check Already Exist Pan Number
Given User Launch Url
When User enter mobile number "7358302581" and Navigate to Next Page
When Click Continue for All


Scenario: Check Bank Proof Document Upload Flow
    When Last three months' statement is fetched
    And User Click Bank Proof, Select "Latest 3 Month Bank Statement (With IFSC Code)" and Click upload 
    When User uploads a Bank proof more than 3MB in PDF format
    Then Verify popup for size limit Bank Proof
    When User uploads a Bank proof more than 3MB in image format
    Then Verify popup for size limit Bank Proof
    When User uploads a protected PDF Bank proof more than 3MB
    Then Verify popup for size limit Bank Proof
    When User uploads a protected PDF Bank proof less than 3MB
    Then Accept the file Bank Proof
    When User uploads a corrupted PDF Bank proof more than 3MB
    Then Verify popup for size limit Bank Proof
    When User uploads a corrupted PDF Bank proof less than 3MB
    Then Verify message "Your Proof was corrupted"
    When User uploads a Bank proof less than 3MB in PDF format
    