# 50 Daily Selenium Automation Challenges (Basic to Advanced)

Welcome to your 50-day Selenium WebDriver challenge! Each day features a specific problem, an easy-to-understand prompt (step-by-step hints without giving away the exact code), and a live practice URL.

## Phase 1: Basic Interactions & Locators (Days 1–15)

### Day 1: Browser Navigation & Title Verification

* **Problem:** Open a webpage, verify its title, navigate to another page, go back, refresh, and close the browser.

* **URL:** `https://the-internet.herokuapp.com/`

* **How to do it:**

  1. Launch the browser and open the URL.

  2. Fetch the page title and assert that it matches `"The Internet"`.

  3. Click on any link (e.g., "A/B Testing").

  4. Use browser navigation commands to go back, go forward, and refresh the page.

  5. Close the browser session cleanly.

### Day 2: Basic Text Input & Button Click

* **Problem:** Fill out a standard text form with your name, email, and addresses, then submit it and verify the output.

* **URL:** `https://demoqa.com/text-box`

* **How to do it:**

  1. Locate the Full Name, Email, Current Address, and Permanent Address fields using their `ID` attributes.

  2. Send text input to each field.

  3. Scroll down slightly if the Submit button is covered by an ad banner, then click Submit.

  4. Locate the output box that appears below and assert that your entered name is displayed.

### Day 3: Handling Checkboxes

* **Problem:** Check the status of two checkboxes, select the unchecked one, and unselect the already checked one.

* **URL:** `https://the-internet.herokuapp.com/checkboxes`

* **How to do it:**

  1. Find all checkbox elements on the page using XPath or CSS Selectors.

  2. Check if Checkbox 1 is selected; if not, click it.

  3. Check if Checkbox 2 is selected; if it is, click it to uncheck.

  4. Assert the final states of both checkboxes.

### Day 4: Working with Radio Buttons

* **Problem:** Select the "Impressive" radio button, verify the confirmation message, and check if the "No" radio button is disabled.

* **URL:** `https://demoqa.com/radio-button`

* **How to do it:**

  1. Locate the label associated with the "Impressive" radio button and click it.

  2. Verify that the text `"You have selected Impressive"` appears.

  3. Locate the "No" radio button input element and use the method that checks if an element is enabled (`isEnabled()`).

### Day 5: Standard Dropdowns (`<select>` tag)

* **Problem:** Select "Option 2" from a standard HTML dropdown menu and verify that it is currently selected.

* **URL:** `https://the-internet.herokuapp.com/dropdown`

* **How to do it:**

  1. Locate the `<select>` element by its ID.

  2. Wrap the WebElement inside Selenium's `Select` class.

  3. Select the option by visible text, value, or index.

  4. Fetch the first selected option from the `Select` object and assert its text.

### Day 6: Login Form Authentication (Positive & Negative)

* **Problem:** Attempt to log in with invalid credentials to verify the error message, then log in with valid credentials (`tomsmith` / `SuperSecretPassword!`).

* **URL:** `https://the-internet.herokuapp.com/login`

* **How to do it:**

  1. Enter wrong credentials and click Login. Verify the red flash banner appears.

  2. Clear the fields, enter the valid username and password provided on the page, and click Login.

  3. Verify the green success message and click the Logout button.

### Day 7: Finding Broken Images

* **Problem:** Scan all images on a webpage and identify which ones are broken (failed to load properly).

* **URL:** `https://the-internet.herokuapp.com/broken_images`

* **How to do it:**

  1. Find all `<img>` tags on the page and store them in a list.

  2. Loop through each image element.

  3. Check the DOM property `naturalWidth` using `getAttribute("naturalWidth")` or JavaScript Executor.

  4. If `naturalWidth` equals `"0"`, print or log that the image is broken.

### Day 8: Dynamic Element Addition and Removal

* **Problem:** Click a button to add 5 new "Delete" buttons, verify there are 5 of them, and then delete 3 of them.

* **URL:** `https://the-internet.herokuapp.com/add_remove_elements/`

* **How to do it:**

  1. Locate the "Add Element" button and click it 5 times inside a loop.

  2. Find all elements matching the "Delete" button locator and assert the list size is 5.

  3. Click the first 3 "Delete" buttons and assert the remaining list size is 2.

### Day 9: Handling JavaScript Alerts, Confirms, and Prompts

* **Problem:** Trigger and handle a simple JS Alert, dismiss a JS Confirm box, and send text into a JS Prompt box.

* **URL:** `https://the-internet.herokuapp.com/javascript_alerts`

* **How to do it:**

  1. Click the first button, switch focus to the alert (`driver.switchTo().alert()`), and accept it.

  2. Click the second button, switch to the alert, and dismiss it.

  3. Click the third button, switch to the alert, send your name using `sendKeys()`, accept it, and verify the result text on the page.

### Day 10: Basic Web Table Data Extraction

* **Problem:** Read all rows and columns from a static HTML table and print the email address of a specific user ("Frank Bach").

* **URL:** `https://the-internet.herokuapp.com/tables`

* **How to do it:**

  1. Locate Table 1 by its ID.

  2. Find all `<tr>` elements inside `<tbody>`.

  3. Loop through the rows, check if the row text contains `"Bach"`, and extract the text from the 3rd `<td>` (Email column) of that specific row.

### Day 11: Locating Elements by Link Text & Partial Link Text

* **Problem:** Navigate through different HTTP status code pages using exact and partial link texts, then verify the status description.

* **URL:** `https://the-internet.herokuapp.com/status_codes`

* **How to do it:**

  1. Click the link `"200"` using `By.linkText`.

  2. Verify the paragraph text states it returned a 200 status code, then click `"here"` using `By.partialLinkText` to return.

  3. Repeat the process for `"404"`.

### Day 12: Extracting All Links on a Page

* **Problem:** Count the total number of hyperlinks on a page and print the `href` attribute of every link.

* **URL:** `https://www.saucedemo.com/`

* **How to do it:**

  1. Log in using `standard_user` and `secret_sauce`.

  2. Find all elements with the tag name `a`.

  3. Print the total count of elements found.

  4. Loop through the list and print the `href` attribute and visible text of each link.

### Day 13: Working with CSS Values & Colors

* **Problem:** Verify the background color, font size, and text color of a button before and after hovering over it.

* **URL:** `https://demoqa.com/buttons`

* **How to do it:**

  1. Locate the "Click Me" button.

  2. Use `.getCssValue("background-color")` and `.getCssValue("font-size")` to fetch its styling properties.

  3. Print the values and assert that the button is displayed and enabled.

### Day 14: End-to-End Shopping Cart Flow (Basic)

* **Problem:** Log into an e-commerce store, sort products by price (low to high), add the cheapest item to the cart, and complete checkout.

* **URL:** `https://www.saucedemo.com/`

* **How to do it:**

  1. Log in with `standard_user` / `secret_sauce`.

  2. Use the `Select` class on the sorting dropdown to choose `"Price (low to high)"`.

  3. Click "Add to cart" on the first item, open the cart icon, click Checkout, fill in dummy details, and verify the `"Thank you for your order!"` message.

### Day 15: Handling Basic Authentication Popups

* **Problem:** Bypass a browser-level HTTP Basic Authentication dialog using username `admin` and password `admin`.

* **URL:** `https://the-internet.herokuapp.com/basic_auth`

* **How to do it:**

  1. Browser-level auth popups cannot be inspected with DevTools.

  2. Pass the credentials directly inside the URL string format: `https://username:password@the-internet.herokuapp.com/basic_auth`.

  3. Assert that the `"Congratulations!"` text appears on the page.

## Phase 2: Intermediate Waits, Frames, Windows & Actions (Days 16–35)

### Day 16: Explicit Waits for Hidden Elements

* **Problem:** Click a "Start" button, wait for a loading bar to disappear, and extract the hidden `"Hello World!"` text that gets rendered.

* **URL:** `https://the-internet.herokuapp.com/dynamic_loading/1`

* **How to do it:**

  1. Click the Start button.

  2. Initialize `WebDriverWait` with a 10-second timeout.

  3. Use `ExpectedConditions.visibilityOfElementLocated` on the finish text element.

  4. Fetch and assert the text once it becomes visible.

### Day 17: Explicit Waits for Dynamically Rendered Elements

* **Problem:** Handle an element that does not exist in the HTML DOM at all until after an asynchronous loading process finishes.

* **URL:** `https://the-internet.herokuapp.com/dynamic_loading/2`

* **How to do it:**

  1. Do not locate the `"Hello World!"` element before clicking Start (it will throw `NoSuchElementException`).

  2. Click Start, then use `WebDriverWait` with `presenceOfElementLocated` or `visibilityOfElementLocated`.

  3. Assert the text matches `"Hello World!"`.

### Day 18: Dynamic Controls (Enable/Disable & Add/Remove)

* **Problem:** Click "Enable" on a disabled text input box, wait until it becomes clickable, and type text into it.

* **URL:** `https://the-internet.herokuapp.com/dynamic_controls`

* **How to do it:**

  1. Click the "Enable" button.

  2. Use `WebDriverWait` with `elementToBeClickable` targeting the `<input type="text">` field.

  3. Once clickable, use `sendKeys()` to type `"Selenium Ready!"`.

### Day 19: Switching Between Multiple Browser Windows/Tabs

* **Problem:** Click a link that opens a new tab, switch to the new tab, verify its heading, close it, and return to the original tab.

* **URL:** `https://the-internet.herokuapp.com/windows`

* **How to do it:**

  1. Store the current window handle using `driver.getWindowHandle()`.

  2. Click `"Click Here"`.

  3. Get all open handles via `driver.getWindowHandles()`, loop through them, and switch to the handle that doesn't match the original.

  4. Verify `"New Window"`, call `driver.close()`, and switch back to the original handle.

### Day 20: Working with iFrames

* **Problem:** Switch into an embedded rich-text editor (`<iframe>`), clear the default text, type your own sentence, and switch back to the main page.

* **URL:** `https://the-internet.herokuapp.com/iframe`

* **How to do it:**

  1. Close any warning notification if present on the main page.

  2. Switch focus into the iframe using `driver.switchTo().frame("mce_0_ifr")`.

  3. Locate the `<body id="tinymce">` element inside the frame, clear it, and send text.

  4. Call `driver.switchTo().defaultContent()` to return to the main page.

### Day 21: Handling Nested Frames

* **Problem:** Navigate through nested `<frameset>` elements to extract the text `"MIDDLE"` from the center top frame and `"BOTTOM"` from the bottom frame.

* **URL:** `https://the-internet.herokuapp.com/nested_frames`

* **How to do it:**

  1. Switch to `"frame-top"` first.

  2. Inside `"frame-top"`, switch to `"frame-middle"` and print its text.

  3. Use `driver.switchTo().defaultContent()` to reset back to the root HTML.

  4. Switch to `"frame-bottom"` and print its text.

### Day 22: Mouse Hover Actions

* **Problem:** Hover over three user avatar images one by one and verify that each user's hidden profile name and link appear upon hover.

* **URL:** `https://the-internet.herokuapp.com/hovers`

* **How to do it:**

  1. Create an instance of the `Actions` class.

  2. Find all avatar `<div>` elements.

  3. Use `actions.moveToElement(avatar).perform()` on each image.

  4. Assert that the corresponding caption (`name: user1`, etc.) becomes displayed.

### Day 23: Drag and Drop Operations

* **Problem:** Drag Box A and drop it onto Box B, then verify that their labels have swapped.

* **URL:** `https://the-internet.herokuapp.com/drag_and_drop`

* **How to do it:**

  1. Locate Element A (`#column-a`) and Element B (`#column-b`).

  2. Use the `Actions` class method `actions.dragAndDrop(source, target).perform()`.

  3. Assert that `#column-a` now has the header text `"B"`.

### Day 24: Right-Click (Context Click) & Double Click

* **Problem:** Perform a double-click on one button and a right-click on another button, verifying their respective confirmation messages.

* **URL:** `https://demoqa.com/buttons`

* **How to do it:**

  1. Initialize the `Actions` class.

  2. Use `actions.doubleClick(doubleClickBtn).perform()` and assert the message `"You have done a double click"`.

  3. Use `actions.contextClick(rightClickBtn).perform()` and assert the message `"You have done a right click"`.

### Day 25: Keyboard Actions (Key Down, Key Up, Shortcuts)

* **Problem:** Type text into a field, select all text using `CTRL + A` (or `COMMAND + A` on Mac), copy it with `CTRL + C`, and paste it into another field using `CTRL + V`.

* **URL:** `https://demoqa.com/text-box`

* **How to do it:**

  1. Type an address into the Current Address box.

  2. Use `Keys.chord(Keys.CONTROL, "a")` and `Keys.chord(Keys.CONTROL, "c")` inside `sendKeys()`.

  3. Click the Permanent Address box and send `Keys.chord(Keys.CONTROL, "v")`.

  4. Assert that both fields hold identical text.

### Day 26: Working with Sliders

* **Problem:** Move a horizontal range slider from its default position to a target value (e.g., `4.5`).

* **URL:** `https://the-internet.herokuapp.com/horizontal_slider`

* **How to do it:**

  1. Locate the `<input type="range">` element.

  2. Click on it or focus it, then send `Keys.ARROW_RIGHT` repeatedly inside a `while` loop until the `<span id="range">` text equals `"4.5"`.

### Day 27: Uploading Files Without OS Dialogs

* **Problem:** Upload a local `.txt` or `.png` file to a web form and verify that the uploaded file name is displayed.

* **URL:** `https://the-internet.herokuapp.com/upload`

* **How to do it:**

  1. Do **not** click the "Choose File" button (that opens a native OS window Selenium cannot control).

  2. Instead, locate the `<input type="file">` element directly and use `.sendKeys("/absolute/path/to/your/file.txt")`.

  3. Click the Upload button and assert the file name appears on the confirmation page.

### Day 28: Downloading Files and Verifying Locally

* **Problem:** Click a file download link, wait for the download to finish, and verify via code that the file exists in your downloads folder.

* **URL:** `https://the-internet.herokuapp.com/download`

* **How to do it:**

  1. Configure `ChromeOptions` to set a custom `download.default_directory` pointing to a folder in your project.

  2. Click the first downloadable file link on the page.

  3. Poll the directory for a few seconds until the file appears and is not a `.crdownload` temp file.

### Day 29: Handling Auto-Complete / Custom Search Dropdowns

* **Problem:** Type `"Ind"` into a custom auto-suggest input box and select `"India"` from the dynamically generated list.

* **URL:** `https://rahulshettyacademy.com/AutomationPractice/`

* **How to do it:**

  1. Locate the "Suggession Class Example" input box and type `"Ind"`.

  2. Wait for the `<ul>` list items (`li.ui-menu-item`) to appear.

  3. Loop through the options and click the one whose text equals `"India"`.

### Day 30: Handling Custom Date Pickers (Calendars)

* **Problem:** Open a calendar widget, navigate to a specific month and year (e.g., May 2027), and select the 15th day.

* **URL:** `https://demoqa.com/date-picker`

* **How to do it:**

  1. Click the "Select Date" input box.

  2. Use the `Select` class on the month dropdown and year dropdown inside the calendar popup.

  3. Locate the day element matching `"15"` (making sure to exclude days from previous/next months) and click it.

### Day 31: JavaScript Executor Scrolling & Clicking

* **Problem:** Scroll to the bottom of a long page, scroll back to a specific element, and trigger a click using JavaScript.

* **URL:** `https://the-internet.herokuapp.com/large`

* **How to do it:**

  1. Cast your driver to `JavascriptExecutor`.

  2. Run `window.scrollTo(0, document.body.scrollHeight)` to reach the bottom.

  3. Locate an element in the middle of the page and execute `arguments[0].scrollIntoView(true);` on it.

### Day 32: Capturing Full Page & Element-Specific Screenshots

* **Problem:** Capture a screenshot of the entire browser viewport and a separate cropped screenshot of just a single WebElement.

* **URL:** `https://www.saucedemo.com/`

* **How to do it:**

  1. Cast `driver` to `TakesScreenshot` and call `getScreenshotAs(OutputType.FILE)` to save the full page.

  2. Locate the Login button WebElement and call `loginBtn.getScreenshotAs(OutputType.FILE)` directly on the element to capture only the button.

### Day 33: Managing Cookies (Add, Get, Delete)

* **Problem:** Log into a site, capture the session cookie, delete all cookies, refresh the page to confirm you are logged out, and re-add the cookie to log back in without typing credentials.

* **URL:** `https://www.saucedemo.com/`

* **How to do it:**

  1. Log in normally.

  2. Fetch the `session-username` cookie using `driver.manage().getCookieNamed("session-username")`.

  3. Call `driver.manage().deleteAllCookies()` and refresh the page (you will be kicked back to login).

  4. Add the saved cookie back via `driver.manage().addCookie(savedCookie)` and navigate to `/inventory.html`.

### Day 34: Handling StaleElementReferenceException

* **Problem:** Trigger a DOM refresh while holding a reference to an element, catch or prevent `StaleElementReferenceException`, and interact with the refreshed element.

* **URL:** `https://the-internet.herokuapp.com/dynamic_content`

* **How to do it:**

  1. Locate the first paragraph of text on the page.

  2. Click the `"click here"` link to force a static content reload.

  3. Attempt to read the text of your old element reference inside a `try-catch` block, catch `StaleElementReferenceException`, re-locate the element, and print the new text.

### Day 35: Working with Disappearing / Flaky Navigation Menus

* **Problem:** Reload a page repeatedly until a randomly appearing menu tab ("Gallery") renders in the navigation bar, then click it.

* **URL:** `https://the-internet.herokuapp.com/disappearing_elements`

* **How to do it:**

  1. Create a loop (up to 10 attempts) that checks `driver.findElements(By.linkText("Gallery")).size()`.

  2. If the size is `0`, call `driver.navigate().refresh()`.

  3. Once the size is `> 0`, break the loop and click the `"Gallery"` link.

## Phase 3: Advanced Challenges, Shadow DOM, Canvas & Architecture (Days 36–50)

### Day 36: Interacting with Shadow DOM Elements

* **Problem:** Locate and extract text from elements encapsulated inside an open `#shadow-root` tree where standard XPath fails.

* **URL:** `https://the-internet.herokuapp.com/shadowdom`

* **How to do it:**

  1. Standard XPath cannot pierce Shadow DOM boundaries.

  2. Locate the shadow host element (`my-paragraph`) using CSS Selectors.

  3. Call `.getShadowRoot()` on the host WebElement (Selenium 4+ native method) and search inside that `SearchContext` using `By.cssSelector`.

### Day 37: Nested Shadow DOM Input Interaction

* **Problem:** Traverse through multiple layers of nested Shadow Roots to type text into an input field inside a web component.

* **URL:** `https://books-pwakit.appspot.com/`

* **How to do it:**

  1. Locate the outer host `<book-app>` and call `.getShadowRoot()`.

  2. Inside that shadow root, locate `<app-header>` and `<app-toolbar>`, then locate `<book-input-decorator>`.

  3. Access the inner shadow root or input element (`#input`) and type `"Selenium"` followed by `Keys.ENTER`.

### Day 38: Infinite Scrolling Pages

* **Problem:** Scroll down dynamically on an infinite-scroll page until at least 10 new paragraphs of content have been generated.

* **URL:** `https://the-internet.herokuapp.com/infinite_scroll`

* **How to do it:**

  1. Count the initial number of `.jscroll-added` divs.

  2. Inside a `while` loop, execute JavaScript `window.scrollBy(0, 1000)` and wait briefly for new content to load.

  3. Stop scrolling once the count of `.jscroll-added` elements reaches 10.

### Day 39: Pagination & Dynamic Web Table Search

* **Problem:** Search across a multi-page paginated table for a specific employee name ("Zorita Serrano") and extract her salary.

* **URL:** `https://datatables.net/examples/basic_init/zero_configuration.html`

* **How to do it:**

  1. Loop through the table rows on Page 1 checking for `"Zorita Serrano"`.

  2. If not found, check if the `"Next"` pagination button is enabled.

  3. Click `"Next"`, wait for the table to update, and repeat until the row is found and the salary column is extracted.

### Day 40: Table Column Sorting Verification

* **Problem:** Click a table column header to sort the rows alphabetically and verify programmatically that the UI actually sorted the data correctly.

* **URL:** `https://the-internet.herokuapp.com/tables`

* **How to do it:**

  1. Click the `"Last Name"` header in Table 1.

  2. Extract all last names from column 1 into a `List<String> actualList`.

  3. Create a copy `List<String> sortedList`, sort it using `Collections.sort()`, and assert that `actualList.equals(sortedList)`.

### Day 41: Extracting Data from HTML5 `<canvas>` / SVG Charts

* **Problem:** Interact with an interactive SVG or Canvas chart by hovering over specific coordinates/paths to read dynamic tooltip values.

* **URL:** `https://emicalculator.net/`

* **How to do it:**

  1. Scroll down to the pie chart or bar chart section.

  2. Locate the SVG `<path>` or `<rect>` elements inside `.highcharts-series`.

  3. Use `Actions` to move to each SVG slice/bar and extract the text from the `.highcharts-tooltip` element that appears.

### Day 42: Handling Geolocation Permissions & Mocking Location

* **Problem:** Override the browser's GPS coordinates (e.g., set to Tokyo, Japan) and verify that the webpage detects your spoofed latitude and longitude.

* **URL:** `https://the-internet.herokuapp.com/geolocation`

* **How to do it:**

  1. Use Chrome DevTools Protocol (CDP) via `((ChromiumDriver) driver).executeCdpCommand("Emulation.setGeolocationOverride", params)` with latitude `35.6762`, longitude `139.6503`, and accuracy `1`.

  2. Click the `"Where am I?"` button on the page.

  3. Assert that the displayed latitude and longitude match Tokyo's coordinates.

### Day 43: Intercepting & Inspecting Network Traffic (CDP)

* **Problem:** Monitor background XHR/Fetch network requests made by a webpage and log all API endpoints that return a `200` or `404` status code.

* **URL:** `https://demoqa.com/links`

* **How to do it:**

  1. Initialize Selenium 4's `DevTools` session (`driver.getDevTools()`).

  2. Enable the Network domain (`Network.enable`) and add a listener for `Network.responseReceived()`.

  3. Click the API links on the page (like `"Created"`, `"No Content"`, `"Not Found"`) and print the captured URLs and HTTP status codes in your console.

### Day 44: Emulating Slow Network Conditions (3G Throttling)

* **Problem:** Simulate a slow 3G mobile connection using DevTools and verify how your explicit waits behave when assets load slowly.

* **URL:** `https://the-internet.herokuapp.com/slow`

* **How to do it:**

  1. Use `DevTools` to send `Network.emulateNetworkConditions` with high latency (e.g., `500ms`) and low download throughput (`50000` bytes/sec).

  2. Navigate to the URL and measure the total page load time using `System.currentTimeMillis()`.

### Day 45: Handling Relative Locators (Selenium 4)

* **Problem:** Locate an element without using its own ID or XPath by finding it relative to neighboring elements (above, below, toLeftOf, toRightOf).

* **URL:** `https://automationbookstore.dev/`

* **How to do it:**

  1. Import `RelativeLocator.with`.

  2. Find the book element that is `below` "Test Automation in the Real World" and `toLeftOf` "Agile Testing".

  3. Assert that the located book's title is `"Java For Testers"`.

### Day 46: Automating Complex Multi-Step Wizards & Modals

* **Problem:** Complete a comprehensive student registration form containing text inputs, radio buttons, date pickers, subjects auto-complete, hobbies, file upload, state/city cascading dropdowns, and verify the summary modal.

* **URL:** `https://demoqa.com/automation-practice-form`

* **How to do it:**

  1. Fill out every section of the form cleanly (use JavaScript clicks if floating ads intercept standard clicks).

  2. Note that the "City" dropdown remains disabled until a "State" is selected first.

  3. Submit the form and parse the resulting confirmation table modal to assert all submitted values match.

### Day 47: Testing Broken Links Across an Entire Page (HTTP Status Check)

* **Problem:** Extract every URL on a webpage and send an HTTP `HEAD` or `GET` request in the background to identify all links returning status codes `>= 400`.

* **URL:** `https://demoqa.com/broken`

* **How to do it:**

  1. Collect all `<a>` tags and extract their `href` attributes.

  2. Use Java's `HttpURLConnection` (or Python's `requests` library) to ping each URL without opening it in the browser.

  3. Assert that `Valid Link` returns `200` and `Broken Link` returns `500`.

### Day 48: Handling Exit-Intent Popups

* **Problem:** Trigger a modal popup that only appears when the user moves their mouse cursor outside the top viewport boundary of the browser.

* **URL:** `https://the-internet.herokuapp.com/exit_intent`

* **How to do it:**

  1. Standard Selenium `Actions` stays inside the DOM viewport.

  2. Use Java's `Robot` class (`robot.mouseMove(500, 0)`) or dispatch a synthetic `mouseleave` `MouseEvent` via JavaScript on `document.documentElement` with `clientY: -10`.

  3. Wait for the modal window to become visible and click `"Close"`.

### Day 49: Custom FluentWait Implementation

* **Problem:** Build a custom `FluentWait` that polls the DOM every `250 milliseconds` for up to `15 seconds`, ignoring `NoSuchElementException`, until a dynamically changing text element hits a specific value.

* **URL:** `https://the-internet.herokuapp.com/dynamic_content`

* **How to do it:**

  1. Instantiate `new FluentWait<>(driver)` with `.withTimeout(Duration.ofSeconds(15))`, `.pollingEvery(Duration.ofMillis(250))`, and `.ignoring(NoSuchElementException.class)`.

  2. Pass a custom lambda function into `.until(d -> ...)` that checks a condition on the page before returning true.

### Day 50: Page Object Model (POM) Capstone Challenge

* **Problem:** Architect a clean, reusable Page Object Model (POM) test suite covering Login, Product Inventory Sorting, Cart Management, and Checkout without a single locator inside your test script.

* **URL:** `https://www.saucedemo.com/`

* **How to do it:**

  1. Create 4 separate classes: `LoginPage`, `InventoryPage`, `CartPage`, and `CheckoutPage`.

  2. Store all locators as `private` variables inside their respective page classes and expose `public` action methods (e.g., `loginPage.loginAs(user, pass)`).

  3. Write an end-to-end test class that chains these page objects together and verifies the final order confirmation.