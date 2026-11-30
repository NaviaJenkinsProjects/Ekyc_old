Feature: Check the Personal Details Functionally 


Scenario: Check Already Exist Pan Number
Given User Launch Url
When User enter mobile number "7358302581" and Navigate to Next Page
When Click Continue for All
Then Check without fill any details click the next button showing error popup
And User enter Mother name "Checked 50 characters only supported............5051"
And User enter Father name/Husband name "Checked 50 characters only supported............5051"
And User Select Eductional Qualification "Graduate"
And User Select Eductional Qualification "PHD"
And User Select Eductional Qualification "Post Graduate"
And User Select Eductional Qualification "Diploma"
And User Select Eductional Qualification "SSLC"
And User Select Occupation "Private Sector"
And User Select Occupation "Public Sector"
And User Select Occupation "Government Service"
And User Select Occupation "Business"
And User Select Occupation "Professional"
And User Select Occupation "Agriculturist"
And User Select Occupation "Retired"
And User Select Occupation "Housewife"
And User Select Occupation "Student"
And User Select Occupation "Others (please specify)"
And User Occupation for others field
And User Select Annual Income "1L-5L"
And User Select Annual Income "5L-10L"
And User Select Annual Income "10L-25L"
And User Select Annual Income "+25L"
And User Select Experienced in Stock Market "0-1 Year"
And User Select Experienced in Stock Market ">1 Year"
And User Select Experienced in Stock Market ">2 Years"
And User Select Experienced in Stock Market ">3 Years"
And User Select Experienced in Stock Market ">4 Years"
And User Select Experienced in Stock Market ">5 Years"
And User Select Source of Income "Salaried"
And User Select Source of Income "Business"
And User Select Source of Income "Others"
And User enter Source of Income for Others Select
And User Select Nationality "Other (please specify)"
And User Click Country of tax other than India
And User Select Country " ALGERIA"
And User Select Tax Identification Number ""
And User Verify the Source of Income and Occupation Text popup
And User Again Select Marital Status "Married"
And User enter Spouse Name "Spouse Name only Allow fifth Characters.........5051"
And User enter Other Specify Occupation "Twenty Characters..."
And User enter Source of Income Others "Twenty Characters..."
And User enter Nationality Other(please Specify) "15 characters.."
And User Select Tax Identification Number "Twenty Characters..."
And User Verify Valid Identification Number Popup
And User Select Nationality Other(please Specify) "15 characters.." and Select Country of Birth "ALGERIA"
And User Check Declaration Link 
And User Select Tax Identification Number "123456789"
And User Click Next for Personal Details
