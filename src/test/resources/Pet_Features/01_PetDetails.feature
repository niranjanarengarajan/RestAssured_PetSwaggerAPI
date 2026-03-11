@PetDetails
Feature: Everything about your pets

Scenario: Add a new pet to the store

Given Add new pet with details to store
When Sends Post request "POST" with endpoint "Post_Order" to add new pet
Then  Verify statuscode as 200

