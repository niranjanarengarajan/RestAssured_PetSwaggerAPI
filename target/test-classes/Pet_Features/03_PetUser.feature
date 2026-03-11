@UserOperationsInPetStore
Feature: User operations in Pet Store

Scenario: create new user
Given Create user with valid user Payload
When  Send HTTP request "POST" with "EndPoint_CreateUser" to create User
Then  Verify statuscode as 200


Scenario: Retrieve user by UserName
Given Sets Get request for user with valid UserName
When  Send HTTP request "GET" with "EndPoint_GetUser" 
Then  Verify statuscode as 200 

Scenario: Update user by UserName
Given Sets Put request to update UserName
When  Send HTTP request "PUT" with "EndPoint_UpdateUser" to update User
Then  Verify statuscode as 200

#Scenario: Delete user by UserName
#Given Sets delete request to delete user
#When  Send HTTP request "Delete" with "EndPoint_DeleteUser" to delete User
#Then  Verify statuscode as 200 
