Feature: Navia Web Ekyc Automation

Scenario: Login with Valid Credentials in Navia Ekyc Web

Given User Launch Url
When User enter mobile number "7358302581" and Navigate to Next Page
#And User click Aadhaar Enter Aadhaar number "921406545658" and click next
#And User Verify Aadhaar Otp 
#And User Verify Security pin "200698"
#And User enter Pan Card no "BQOPV3374B" and click Next
#And User click Bank Details Manually 
##And User enter Bank Account Number "6649479479" and IFSC Code "IDIB000K040" and click Verify & Proceed
##And User enter Bank Account Number "603601544713" and IFSC Code "ICIC0006036" and click Verify & Proceed
#And User enter Bank Account Number "50100390751201" and IFSC Code "HDFC0000500" and click Verify & Proceed
#And User enter mail id "ekycautomationtesting@gmail.com" and navigate to gmail and get the otp and back to contact details verify the otp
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
##And User Select Country of Birth "101"
#And User Click Country of tax other than India
#And User Select Country " ALGERIA"
#And User Select Tax Identification Number "123456789101"
##And User Uncheck all Textbox and click Next
#And User Again Click Country of tax other than India ? and click next
#And User Click all the check box 
#And User Click Bank Proof, Select "Latest 3 Month Bank Statement (With IFSC Code)" and Click upload or capture button
#And User upload more than Three Mb File , Verify the Popup 
#And User Again Click upload or capture button for Bank Proof Upload a Document
And User Upload Pan Card Two Page and Verify Pan PDF must be single page POP up
And User Again Click pan upload or capture button upload a Document
And User Click Upload Signature Upload a Signature Document More than Three Mb
And User Cancel the Signature and again click a upload Signature
And User draw a Signature and click Submit 
#And User Click Tick to enable the derivative segments
#And User Click "F & O" 
#And User Click "CURRENCY"
#And User Click "COMMODITY"
And User Select Financial Statements "Salary Slip - Last three months"
And User click next
And User click Proceed without Nominees
And User Allow Cameras Access and proceed to esign
And User Click Proceed to Esign
And User Click the Checkbox and enter VID/Aadhaar number "921406545658" and click send otp
And User Verify the OTP  
