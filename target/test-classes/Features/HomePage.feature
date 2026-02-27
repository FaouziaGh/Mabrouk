#Faouzia Gharbi

Feature: Check the menu on the home page. 

Scenario: Access each menu on the home page

Given User is on Home Page

When user clic on menu "SOLDES" then choose the submenu "Jupes & Pantalons"

Then user is in the Page "Jupes & Pantalons"