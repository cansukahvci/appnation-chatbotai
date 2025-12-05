@changeAiModels
Feature: Change ai models

Background:
  Given visit homepage

  @regression
  Scenario: Change ai model
    When choose DeepSeek Model
    Then verify that the ai model has changed

