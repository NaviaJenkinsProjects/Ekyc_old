Feature: Check the Documents Upload Flow Functionally  

Feature: Documents Verification Flow 

Scenario: Check Already Exist Pan Number
Given User Launch Url
When User enter mobile number "7358302581" and Navigate to Next Page
When Click Continue for All

#Scenario: Check Without Submitting Documents and Verify Popup
    #When User does not upload documents and clicks the "submitform" button
    #Then Verify popups for:
      #| Please upload pan card      |
      #| Please upload signature     |

#Scenario: Check Bank Proof Document Upload Flow
    #When Last three months' statement is fetched
    #And User Click Bank Proof, Select "Latest 3 Month Bank Statement (With IFSC Code)" and Click upload 
    #When User uploads a Bank proof more than 3MB in PDF format
    #Then Verify popup for size limit Bank Proof
    #When User uploads a Bank proof more than 3MB in image format
    #Then Verify popup for size limit Bank Proof
    #When User uploads a protected PDF Bank proof more than 3MB
    #Then Verify popup for size limit Bank Proof
    #When User uploads a protected PDF Bank proof less than 3MB
    #Then Accept the file Bank Proof
    #When User uploads a corrupted PDF Bank proof more than 3MB
    #Then Verify popup for size limit Bank Proof
    #When User uploads a corrupted PDF Bank proof less than 3MB
    #Then Verify message "Your Proof was corrupted"
    #When User uploads a Bank proof less than 3MB in PDF format
#
  #Scenario: Check PAN Card Upload Flow
    #When User uploads a PAN card more than 3MB in PDF format
    #Then Verify popup for size limit
    #When User uploads a PAN card more than 3MB in image format
    #Then Verify popup for size limit
    #When User uploads a protected PDF PAN card more than 3MB
    #Then Verify popup for size limit
    #When User uploads a protected PDF PAN card less than 3MB
    #Then Accept the file
    #When User uploads a corrupted PDF PAN card more than 3MB
    #Then Verify popup for size limit  
    #When User uploads a corrupted PDF PAN card less than 3MB
    #Then Verify message "Your Proof was corrupted"
    #When User uploads a PAN card less than 3MB in PDF format

#Scenario: Check Signature Upload Flow
   #When User uploads a signature image more than 3MB
    #When User uploads a signature image less than 3MB
    #When User draws a signature and submits it
    #Then Verify successful submission
    

#Scenario: Check Financial Statements
#When Last three months' statement is fetched for Financial Statements
#And User Click Financial Statements, Select "6 Month Bank Statement ( Jul2024 - Jan2025 )" and Click upload 
    #When User uploads a Financial Statements more than 3MB in PDF format
    #Then Verify popup for size limit Financial Proof
    #When User uploads a Financial Statements more than 3MB in image format
    #When User uploads a protected PDF Financial Statements more than 3MB
    #Then Verify popup for size limit Financial Proof
    #When User uploads a protected PDF Financial Statements less than 3MB
    #Then Accept the file Financial Proof
    #When User uploads a corrupted PDF Financial Statements more than 3MB
    #Then Verify popup for size limit Financial Proof
    #When User uploads a corrupted PDF Financial Statements less than 3MB
    #Then Verify message "Your Proof was corrupted" for Financial Statements
    #When User uploads a Financial Statements less than 3MB in PDF format

  Scenario: Check Derivative Segments Toggle
    Then Verify the segment is always ticked
    When User disables "Tick to enable the derivative segments"
    When User enables "Tick to enable the derivative segments"
    When User selects "F & O"
    And User selects "CURRENCY"
    When User deselects "F & O"
    And User deselects "CURRENCY"
     When User deselects "F & O"
    And User deselects "CURRENCY"
    And User deselects all three options and clicks "Next"

  Scenario: Check Nominee One Details
    When User clicks Add Nominee Button
    When User does not enter nominee details
    Then Verify all error popups
    And Verify popup message for "!" icon
    When User enters details for Nominee 1:
      | Field              | Value                                         |
      | PAN/Aadhaar Number | BQOPV3374A                                    |
      | Name               | Sandeep Vaga Reddy                           |
      | Mobile             | 7358302580                                   |
      | Address            | No. 8 Bar 3 Amsa Garden 2nd Street Nungambakkam |
      | Pin Code           | 600034                                       |
      | Relation           | brother                                      |
      | Date of Birth      | 20051994                                     |
      | Email ID           | sandeepsandy@gmail.com                       |

  Scenario: Check Nominee Two Details
    When User does not enter nominee 2 details
    Then Verify all error popups
    And Verify popup message for "!" icon
    When User enters details for Nominee 2:
      | Field              | Value                                          |
      | PAN/Aadhaar Number | BQOPV3374X                                     |
      | Name               | Punith Raj Parama Sivam                        |
      | Mobile             | 7358302573                                    |
      | Address            | Thiruvallur Gangster Road 49 Gang Street       |
      | Pin Code           | 602001                                        |
      | Relation           | Cousin                                        |
      | Date of Birth      | 20051998                                      |
      | Email ID           | [Empty]                                       |

  Scenario: Check Nominee Three Details
    When User does not enter nominee 3 details
    Then Verify all error popups
    And Verify popup message for "!" icon
    When User enters details for Nominee 3:
      | Field              | Value                                          |
      | PAN/Aadhaar Number | MIOPV7898E                                     |
      | Name               | Kiruthika VeeraKumar                           |
      | Mobile             | 7589476865                                    |
      | Address            | Rowdy TL Road 100 Street Arumbakkam Chennai    |
      | Pin Code           | 600106                                        |
      | Relation           | Sister                                        |
      | Date of Birth      | 15051999                                      |
      | Email ID           | kiruthikaveerakumar15@gmail.com               |
    And User verifies that share percentage is equally distributed
    When User removes a nominee and clicks "Next" on the document upload page
    Then Verify functionality and spelling