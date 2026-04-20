Feature: All bookings.com scenarios


  https://www.booking.com/searchresults.en-gb.html?label=gen173nr-1FCAEoggI46AdIM1gEaGyIAQGYAQm4ARfIAQzYAQHoAQH4AQuIAgGoAgO4Asyv4rIGwAIB0gIkZmY5ZTBjY2YtMThkMC00ZDY5LWE0ZmUtODkxNDA4NGU0NGRl2AIG4AIB&sid=8918bb74d902fb87b582710b0a1c8fc6&aid=356980&checkin=2026-08-14&checkout=2026-08-16&dest_id=4127&dest_type=region&group_adults=1&req_adults=1&no_rooms=1&broad_search_to_sr=1

# 1
  @starverify
  Scenario Outline: Verify user can only view the result by selected property class
    Given I am on default locations search result screen
    When I select option for stars as <stars>
    Then I verify system displays only <stars> hotels on search result
    Examples:
      | stars    |
      | 5 stars |
      | 4 stars |
      | 3 stars |


#2
  @maxAmount
  Scenario: check the hotel prices are below a certain amount
    Given I am on default locations search result screen
    Then I verify system displays all hotels within "15000" amount


#3
  @hotelsSearch
  Scenario: verify given hotel is present in the list
    Given I am on default locations search result screen
    Then I verify "Wonderville " is within the search result