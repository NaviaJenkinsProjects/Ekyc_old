Feature: Veirfy the Aadhar Flow Verification 

Scenario: Check Registered Mobile Verification

Given User Launch Url
When User enter mobile number "7358302581" and Navigate to Next Page
When Click Continue for All
When User Enter Mobile Number in Enter Your Registered Mobile Number Field "7358302581"
When User Select one to sign in
When User Enter Six Digit Security PIN "200698"
When User Click Signin button



#Scenario: Check Username Verification
#Given User Launch Url
#When User enter mobile number "7358302581" and Navigate to Next Page
#When Click Continue for All
#When User click Username for Digi Verification
#When User Enter Username "venkat_200698"
#When User Enter Six Digit Security PIN "200698"
#When User Click Signin button


#Scenario: Check Aadhar Verification
#Given User Launch Url
#When User enter mobile number "7358302581" and Navigate to Next Page
#And User click Aadhaar Enter Aadhaar number "921406545658" and click next
#And User Verify Aadhaar Otp 
#And User Verify Security pin "200698"
#


