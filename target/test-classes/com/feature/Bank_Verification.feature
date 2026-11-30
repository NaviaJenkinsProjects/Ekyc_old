Feature: Veirfy the Bank Verification Flow 


#Scenario: Check Scan QR Code and Get the All Data
#Given User Launch Url
#When User enter mobile number "7358302581" and Navigate to Next Page
#When Click Continue for All
#When User Scan the QR Code 
#Then Verify Get all the Data
#And User Click Enter Bank details Manually
#Then Verify the Bank Verification Mandatory Field is Blank


#Scenario: Check enter invalid account number 
#
#Given User Launch Url
#When User enter mobile number "7358302581" and Navigate to Next Page
#When Click Continue for All
#When User Click Enter Bank Details Manually line button
#And User enter Bank Account Number "11111111111111"
#And User enter IFSC Code "HDFC0000500"
#And User enter MICR "600240020"
#And User enter Bank Pincode "600041"
#And User Click Verify & proceed
#And User Select Marital Status "Unmarried" and Spouse Name is not visible
#And User Again Select Marital Status "Unmarried"
#And User enter Mother name "Lalitha"
#And User enter Father name/Husband name "Kuppan"
#And User Select Eductional Qualification "Graduate"
#And User Select Occupation "Private Sector"
#And User Select Annual Income "5L-10L"
#And User Select Experienced in Stock Market "0-1 Year"
#And User Select Source of Income "Salaried"
#And User Select Nationality "Indian"
#And User Click Country of tax other than India
#And User Select Country " ALGERIA"
#And User Select Tax Identification Number "123456789101"
#And User Again Click Country of tax other than India ? and click next
#Then Verify the Statement not Fetch if should not enter Valid account number 

#Scenario: Check Try Another Bank the Data is not repeated
#Given User Launch Url
#When User enter mobile number "7358302581" and Navigate to Next Page
#When Click Continue for All
#When User Click Enter Bank Details Manually line button
#And User enter Bank Account Number "50100390751201"
#And User enter IFSC Code "HDFC0000500"
#And User enter MICR "600240020"
#And User enter Bank Pincode "600041"
#Then Verify Get all the Data
#And User Click Try Another Bank
#And User Click Enter Bank Details Manually Again
#And Verify the All the Text Field is Blank

#Scenario: Check Already Link Bank Account
#Given User Launch Url
#When User enter mobile number "7358302581" and Navigate to Next Page
#When Click Continue for All
#When User Click Enter Bank Details Manually line button
#And User enter Bank Account Number "349722010000485"
#And User enter IFSC Code "UBIN0934976"
#And User enter MICR "636026030"
#And User enter Bank Pincode "636453"
#And User Click Verify & proceed
#And User Select Marital Status "Unmarried" and Spouse Name is not visible
#And User Again Select Marital Status "Unmarried"
#And User enter Mother name "Lalitha"
#And User enter Father name/Husband name "Kuppan"
#And User Select Eductional Qualification "Graduate"
#And User Select Occupation "Private Sector"
#And User Select Annual Income "5L-10L"
#And User Select Experienced in Stock Market "0-1 Year"
#And User Select Source of Income "Salaried"
#And User Select Nationality "Indian"
#And User Click Country of tax other than India
#And User Select Country " ALGERIA"
#And User Select Tax Identification Number "123456789101"
#And User Again Click Country of tax other than India ? and click next
#Then Verify the Statement not Fetch if should not enter Valid account number 


Scenario: Check Non FIP Bank Account
Given User Launch Url
When User enter mobile number "7358302581" and Navigate to Next Page
When Click Continue for All
When User Click Enter Bank Details Manually line button
And User enter Bank Account Number "921010044640892"
##And User enter Bank Account Number "50100390751201"
And User enter IFSC Code "UTIB0003131"
##And User enter IFSC Code "HDFC0000500"
And User enter MICR "620211012"
And User enter Bank Pincode "620020"
And User Check the FIP or Non FIP bank then proceed
##And User Click Verify & proceed
And User Select Marital Status "Unmarried" and Spouse Name is not visible
And User Again Select Marital Status "Unmarried"
And User enter Mother name "Lalitha"
And User enter Father name/Husband name "Kuppan"
And User Select Eductional Qualification "Graduate"
And User Select Occupation "Private Sector"
And User Select Annual Income "5L-10L"
And User Select Experienced in Stock Market "0-1 Year"
And User Select Source of Income "Salaried"
And User Select Nationality "Indian"
And User Click Country of tax other than India
And User Select Country " ALGERIA"
And User Select Tax Identification Number "123456789101"
And User Again Click Country of tax other than India ? and click next
Then Verify the Statement not Fetch if should not enter Valid account number 

