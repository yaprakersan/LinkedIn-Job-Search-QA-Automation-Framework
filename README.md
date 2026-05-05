Tamam, sana daha sade, net ve recruiter-friendly bir README yazıyorum. Bunu direkt kullan 👇

📌 LinkedIn Job Search QA Automation

This project is a simple UI test automation framework built with:

Java
Selenium
Cucumber (BDD)
JUnit

It tests the basic job search functionality on LinkedIn.

🚀 What this test does
Opens LinkedIn job search page
Searches for a job (e.g. QA Engineer) in a location
Applies "Past 24 hours" filter
Verifies that job results are displayed
🧪 Example Scenario
Scenario: Validate LinkedIn job search results
Given the user opens LinkedIn job search results for "QA Engineer" in "Netherlands"
When the user closes the sign in pop up if it appears
And the user accepts cookies if it appears
And the user selects post date "Past 24 hours"
Then job results should be displayed
⚙️ How to run
mvn test

Or run the Cucumber Runner in IntelliJ.

🧱 Project Structure
pages → Page elements
stepdefinitions → Test steps
utilities → Reusable methods
features → Test scenarios
💡 Notes
Dynamic UI elements (like location dropdown) were avoided for stability
Test uses direct URL navigation for more reliable execution
Pop-ups are handled automatically

👩‍💻 Author
Yaprak Ersan
