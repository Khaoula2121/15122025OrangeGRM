Feature: verif menu homepage 


Scenario Outline: acceder a chaque menu de la page daccueil 
Given admin is connected with valid credentials 
When admin clic on menu "<menu>" 
Then menu page is displayed "<menu>" 

Examples:

|menu |
|Admin |
|PIM |
