@ChatFeature
  Feature: Send message

    Background:
      Given visit homepage

    @regression
    Scenario: Send message
      When select ai models
      And write message box with "What is the capital of Turkey?"
      And send message
      Then check the answer

