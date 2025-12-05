@login
Feature: Login Test Suite

  Background:
    Given visit homepage

  @regression
  Scenario: Login
    And click sign up button
    Then verify continue with Google button

