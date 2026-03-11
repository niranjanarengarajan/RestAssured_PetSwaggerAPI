@PetStoreOrder
Feature: Access to PetStore to place Order

Scenario: Place an order for Pet
Given create order with following details
      |id|petId|Quantity|shipDate|status|complete|
      | - |  -   | -       | -       |placed|true|
When sends http request "POST" with endpoint "Post_Order" to create order
Then  Verify statuscode as 200

Scenario: Find purchase order by orderId
Given Get purchase order with valid orderId
When  Sends HTTP request "GET" with "Get_OrderId" to get order
Then  Verify statuscode as 200 

#Scenario: Delete purchase order by orderId
#Given Delete purchase order for created orderId
#When  Sends HTTP request "GET" with "Delete_OrderId" to delete
#Then  Verify statuscode as 200