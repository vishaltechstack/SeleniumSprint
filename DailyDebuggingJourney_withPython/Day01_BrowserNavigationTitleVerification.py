from selenium import webdriver
from selenium.webdriver.common.by import By
import time

driver = webdriver.Edge()  # Initialize the Edge WebDriver

driver.get("https://the-internet.herokuapp.com/")  # Navigate to the specified URL
title = driver.title  # Get the title of the current page
print(title)  # Print the title to the console

driver.find_element(By.LINK_TEXT, "A/B Testing").click()  # Click on the "A/B Testing" link
time.sleep(1)  # Wait for 2 seconds to allow the page to load

driver.back()  # Navigate back to the previous page
time.sleep(1)

driver.forward()  # Navigate forward to the next page
time.sleep(1)

driver.refresh()  # Refresh the current page

time.sleep(2)  # Wait for 2 seconds to observe the result
driver.quit()  # Close the browser window