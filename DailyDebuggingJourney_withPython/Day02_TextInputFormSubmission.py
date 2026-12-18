from selenium import webdriver
import time

driver = webdriver.Edge()  # Initialize the Edge WebDriver
driver.maximize_window()  # Maximize the browser window

driver.get("https://demoqa.com/text-box")  # Navigate to the specified URL

username = driver.find_element("id", "userName")  # Locate the "Full Name" input field by its ID
username.send_keys("John Doe")  # Fill out the "Full Name" field
userEmail = driver.find_element("id", "userEmail")
userEmail.send_keys("johnDoe@gmail.com")  # Fill out the "Email" field
currentAddress = driver.find_element("id", "currentAddress")
currentAddress.send_keys("123 Main St, Anytown, USA")  # Fill out the "Current Address" field
permanentAddress = driver.find_element("id", "permanentAddress")
permanentAddress.send_keys("456 Elm St, Othertown, USA")  # Fill out the "Permanent Address" field
driver.find_element("id", "submit").click()  # Click the "Submit" button

displayed_name = username.text # Get the text of the "Full Name" field after submission

assert displayed_name == "John Doe", f"Expected 'John Doe', but got '{displayed_name}'"  # Verify that the displayed name matches the expected value
time.sleep(2)  # Wait for 2 seconds to allow the page to load
driver.quit()  # Close the browser window