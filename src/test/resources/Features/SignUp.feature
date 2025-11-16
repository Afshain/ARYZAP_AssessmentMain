Feature: ARYZAP User Sign Up

  Scenario: Successful Sign Up with Valid Email and Password
    Given the user is on the ARYZAP homepage clicks the Create an Account button
    When the user enters a unique email address on the Sign Up page
    And the user enters a valid password into the password field
    And the user selects the age and gender
    And the user selects the genere
    Then Play a video from the currnet page
    # Assertions:
    # - Signup success is verified after genre selection (user is on home dashboard)
    # - Video playback is verified after video is played