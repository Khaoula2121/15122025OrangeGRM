Feature: OrangeHRM Login Page

Background:
Given admin is on login page

Scenario: Login with valid credential
When admin enter correct username is "Admin" and correct Passeword is "admin123"
Then admin is directed to Home page that contains "Dashboard"

Scenario: login with invalid credentials
When admin enter wrong username "khaoula" and wrong password "test123"
Then admin is stil on login page that contains message "Invalid credentials"
