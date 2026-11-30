Feature: Navia Web Ekyc Automation

Scenario: Login with Valid Credentials in URL

Given User Launch Url

#When User enter mobile number "9597848530" and Navigate to Next Page
#And User Click The Continue button

Scenario: Login with Valid Credentials in Aadhaar and Bank

When User enter mobile number "9597848530" and Navigate to Next Page
And User click Aadhaar Enter Aadhaar number "926493371769" and click next
And User Verify Aadhaar Otp 
And User Verify Security pin "160799"
And User enter Pan Card no "FDLPM5138J" and click Next
And User click Bank Details Manually 
And User enter Bank Account Number "349722010000485" and IFSC Code "UBIN0934976" and click Verify & Proceed
And User enter Bank MICR "636026030" and Bank Pincode "636453" and click Verify & Proceed

Scenario: Login with Valid Credentials in Aggregator and Email

When User Enter The mobile number "9597848530" and Navigate Page
And User Click The Continue button
And User Click The Account Aggregator "Proceed" button
And User Click The "naviaautomationntp@yopmail.com" Mail Id

Scenario: Login with Valid Credentials in Personal Deatils

And User Select Marital Status "Unmarried" and Spouse Name is not visible
And User Again Select Marital Status "Unmarried"
And User enter Mother name "Vasnthi"
And User enter Father name/Husband name "Murugavel"
And User Select Eductional Qualification "Graduate"
And User Select Occupation "Private Sector"
And User Select Annual Income "5L-10L"
And User Select Experienced in Stock Market "0-1 Year"
And User Select Source of Income "Salaried"
And User Select Nationality "Indian"
And User Select The Next button


Scenario: Login with Valid Credentials in Documents

When User enter mobile number "9597848530" and Navigate to Next Page
And User Click The Continue button
And User Again Click pan upload or capture button upload a Document
And User Click Upload Signature Upload a Signature Document
And User Select The "6 Month Bank Statement ( Sep2024 - Mar2025 )" Financial Statement
And User Select The Next button


Scenario: Login with Valid Credentials in Proceed to Esign

And User Click The "Agree" button
#And User click Proceed without Nominees
And User Allow Cameras Access and proceed to esign
And User Click Proceed to Esign
And User Click the Checkbox and enter VID/Aadhaar number "926493371769" and click send otp
And User Verify the OTP  
