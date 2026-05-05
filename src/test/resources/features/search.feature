Feature: Validate LinkedIn Public Job Search and Filtering Functionality

  @search
  Scenario: Validate LinkedIn job search results with filters
    Given the user opens LinkedIn job search results for "QA Engineer" in "Netherlands"
    When the user closes the sign in pop up if it appears
    And the user accepts cookies if it appears
    And the user selects post date "Past 24 hours"
    Then job results should be displayed