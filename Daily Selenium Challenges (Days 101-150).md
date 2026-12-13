# 50 More Daily Selenium Automation Challenges (Days 101–150: Real-World Websites)

Welcome to Part 3 of your Selenium WebDriver mastery series! These 50 challenges (Days 101 to 150) introduce a brand-new set of **real, daily-use websites** across package tracking, developer utilities, news, travel, education, and enterprise tools—progressing from foundational interactions to complex multi-window, API-intercepting, and architectural challenges.

## Phase 1: Basic Real-World Interactions (Days 101–115)

### Day 101: PyPI Package Search & Latest Version Verification

* **Problem:** Search for `"selenium"` on the Python Package Index (PyPI) and extract the latest released version number displayed at the top of the project page.

* **URL:** `https://pypi.org/`

* **How to do it:**

  1. Locate the search bar (`#search`), type `"selenium"`, and press `Keys.ENTER`.

  2. Click the first exact match (`a.package-snippet`) for `selenium`.

  3. Locate the main version header (`h1.package-header__name`) and print the version string.

### Day 102: npm Registry Package Weekly Downloads Check

* **Problem:** Look up `"playwright"` or `"webdriverio"` on npmjs.com and extract its weekly downloads count and license type from the sidebar.

* **URL:** `https://www.npmjs.com/`

* **How to do it:**

  1. Type `"webdriverio"` into the top search input (`input[type='search']`) and submit.

  2. Click the matching package from the search results.

  3. Locate the weekly downloads counter and license section in the right-hand metadata panel and print both values.

### Day 103: W3Schools HTML Table Data Extraction

* **Problem:** Open the W3Schools HTML Tables reference page and extract all Company names and Countries from the example customer table.

* **URL:** `https://www.w3schools.com/html/html_tables.asp`

* **How to do it:**

  1. Dismiss the cookie consent banner if displayed.

  2. Locate the `#customers` table element.

  3. Loop through every `<tr>` row (skipping the `<th>` header row) and print column 1 (Company) and column 3 (Country).

### Day 104: DuckDuckGo Instant Answer Calculator Verification

* **Problem:** Use DuckDuckGo's built-in calculator by searching `"125 * 48"` and verify that the interactive calculator widget displays `"6,000"`.

* **URL:** `https://duckduckgo.com/`

* **How to do it:**

  1. Type `"125 * 48"` into the search input and press Enter.

  2. Wait for the calculator display element (`#display`) to render above the organic search results.

  3. Fetch the text inside the calculator display and assert it equals `"6,000"`.

### Day 105: GitLab Public Explore Projects Search

* **Problem:** Navigate to GitLab's public project directory, search for `"gitlab"`, and print the names and star counts of the top 5 repositories.

* **URL:** `https://gitlab.com/explore/projects`

* **How to do it:**

  1. Locate the project filter search input (`#project-filter-form-field`), type `"gitlab"`, and press Enter.

  2. Wait for the project list (`ul.projects-list`) to refresh.

  3. Loop through the first 5 `li.project-row` elements and extract the project title and star count.

### Day 106: Reuters / AP News Section Navigation & Article Count

* **Problem:** Visit AP News, click on the `"Technology"` section in the navigation menu, and count how many article headlines appear on the landing page.

* **URL:** `https://apnews.com/`

* **How to do it:**

  1. Accept or close any privacy consent modal if prompted.

  2. Locate and click the `"Technology"` navigation link.

  3. Wait for the Technology section URL to load and count all `PagePromo-title` elements on the page.

### Day 107: Merriam-Webster Dictionary Word Lookup

* **Problem:** Search for the word `"ephemeral"` on Merriam-Webster and extract its part of speech (e.g., *adjective*) and first definition.

* **URL:** `https://www.merriam-webster.com/`

* **How to do it:**

  1. Locate the search bar (`#search-term`), type `"ephemeral"`, and press Enter.

  2. Wait for the dictionary entry page to load.

  3. Extract the text from the part-of-speech header (`h2.parts-of-speech`) and the first definition block (`.dtText`).

### Day 108: Archive.org (Wayback Machine) Domain Snapshot Check

* **Problem:** Enter `"example.com"` into the Wayback Machine search bar on Internet Archive and verify that the calendar timeline of historical snapshots loads.

* **URL:** `https://web.archive.org/`

* **How to do it:**

  1. Locate the URL input box (`input.rbt-input-main`), type `"example.com"`, and press Enter.

  2. Wait for the snapshot calendar view (`div.calendar-layout`) to become visible.

  3. Assert that the summary text shows total times saved.

### Day 109: Docker Hub Official Image Tag Lookup

* **Problem:** Search Docker Hub for `"selenium/standalone-chrome"` and verify that the `"latest"` tag is listed under the Tags tab.

* **URL:** `https://hub.docker.com/`

* **How to do it:**

  1. Locate the top search bar, enter `"selenium/standalone-chrome"`, and press Enter.

  2. Click on the official `selenium/standalone-chrome` repository card.

  3. Click the `"Tags"` tab and verify that `"latest"` appears in the tag list.

### Day 110: Nike / Adidas Store Product Search & Result Verification

* **Problem:** Visit Nike's store website, search for `"Running Shoes"`, and print the product title and price of the first 3 shoes displayed.

* **URL:** `https://www.nike.com/in/`

* **How to do it:**

  1. Close any region/cookie popup if shown.

  2. Locate the search input (`#gn-search-input`), type `"Running Shoes"`, and press Enter.

  3. Wait for `.product-card` items to load and extract `.product-card__title` and `.product-price` for the first 3 cards.

### Day 111: TED Talks Topic Filtering

* **Problem:** Open TED Talks browse page, filter talks by the topic `"Technology"`, and print the speaker name and title of the first 5 talks.

* **URL:** `https://www.ted.com/talks`

* **How to do it:**

  1. Dismiss any cookie banner if visible.

  2. Locate the `"Topics"` filter dropdown or tag bar and select `"Technology"`.

  3. Wait for the filtered grid to update and print the titles of the first 5 talk cards.

### Day 112: National Geographic / NASA Image of the Day Extraction

* **Problem:** Visit NASA's Astronomy Picture of the Day (APOD) archive, click the most recent entry link, and extract the image title and explanation paragraph.

* **URL:** `https://apod.nasa.gov/apod/archivepix.html`

* **How to do it:**

  1. Locate the very first `<a>` link inside the main archive list and click it.

  2. Verify the new page displays an `<img>` or `<iframe>` media element.

  3. Extract the bold title text and print the first 150 characters of the explanation.

### Day 113: Crontab.guru Interactive Cron Expression Parser

* **Problem:** Enter `"0 9 * * 1-5"` into Crontab.guru and verify that the human-readable schedule description says `"At 09:00 on every day-of-week from Monday through Friday."`

* **URL:** `https://crontab.guru/`

* **How to do it:**

  1. Locate the cron input box (`#cron-input`), clear it, and type `"0 9 * * 1-5"`.

  2. Wait for the human-readable output (`#hr`) to update dynamically.

  3. Assert that the output text matches the expected weekday morning schedule.

### Day 114: JSONPlaceholder Live REST Endpoint Viewer

* **Problem:** Open JSONPlaceholder's `/users` endpoint directly in the browser, extract the raw JSON text from the page body, and verify that `"Leanne Graham"` exists in the response.

* **URL:** `https://jsonplaceholder.typicode.com/users`

* **How to do it:**

  1. Navigate directly to the URL.

  2. Locate the `<pre>` tag containing the formatted JSON response.

  3. Fetch its text and assert it contains `"Leanne Graham"` and `"Sincere@april.biz"`.

### Day 115: Speedtest / Fast.com Live Bandwidth Measurement Wait

* **Problem:** Open Fast.com and use an explicit wait to pause execution until the live internet download speed test finishes measuring and displays the final Mbps reading.

* **URL:** `https://fast.com/`

* **How to do it:**

  1. Navigate to `https://fast.com/` (the test starts automatically).

  2. Notice that `#speed-value` has the class `succeeded` only after the test completes.

  3. Use `WebDriverWait` (up to 45 seconds) waiting for `#speed-value.succeeded` to be present, then print the speed value and unit (`#speed-units`).

## Phase 2: Intermediate Real-World Workflows (Days 116–135)

### Day 116: RedBus / Bus Ticket Search with Auto-Complete Cities

* **Problem:** Search for buses from `"Bangalore"` to `"Chennai"` on RedBus for tomorrow's date and verify the search results page displays available operators.

* **URL:** `https://www.redbus.in/`

* **How to do it:**

  1. Click the `"From"` input (`#src`), type `"Bangalore"`, and click the first auto-suggest city option.

  2. Click the `"To"` input (`#dest`), type `"Chennai"`, and click the first auto-suggest option.

  3. Open the date picker, select tomorrow's date, and click `"SEARCH BUSES"`.

### Day 117: IRCTC Train Search & Class Dropdown Filter

* **Problem:** Fill out a train search from `NEW DELHI - NDLS` to `MUMBAI CENTRAL - MMCT` on IRCTC, select `"AC 3 Tier (3A)"` from the class dropdown, and click Search.

* **URL:** `https://www.irctc.co.in/nget/train-search`

* **How to do it:**

  1. Dismiss any alert/announcement dialog if present.

  2. Enter `"NDLS"` in the `"From"` autocomplete field and select `NEW DELHI - NDLS`; do the same for `"MMCT"` in `"To"`.

  3. Open the `"All Classes"` PrimeNG custom dropdown, select `"AC 3 Tier (3A)"`, and click `"Search"`.

### Day 118: Canva / Photopea Web App Canvas Initialization

* **Problem:** Open Photopea (the browser-based image editor), dismiss the welcome overlay, click `"New Project"`, select a social media preset, and click `"Create"`.

* **URL:** `https://www.photopea.com/`

* **How to do it:**

  1. Wait for the initial splash screen to load and click `"Start using Photopea"` if shown.

  2. Click `"New Project"` on the workspace home screen.

  3. Select a template size from the right panel, click `"Create"`, and verify a `<canvas>` element renders in the workspace.

### Day 119: W3Schools TryIt Editor (Split-Pane iFrame Execution)

* **Problem:** Open a W3Schools `"Try it Yourself"` HTML editor, edit the code or click the `"Run"` button, switch to the right-hand output `<iframe>`, and verify the rendered button/text.

* **URL:** `https://www.w3schools.com/html/tryit.asp?filename=tryhtml_default`

* **How to do it:**

  1. Click the green `"Run ❯"` button (`#runbtn`) in the top toolbar.

  2. Switch focus into the preview iframe (`driver.switchTo().frame("iframeResult")`).

  3. Locate the `<h1>` element inside the iframe and assert its text equals `"This is a Heading"`.

### Day 120: Regex101 Live Regular Expression Testing

* **Problem:** Enter a regular expression `\b[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Z|a-z]{2,}\b` and a sample test string containing two emails on Regex101, and verify the match counter shows `2 matches`.

* **URL:** `https://regex101.com/`

* **How to do it:**

  1. Close any welcome tour modal if displayed.

  2. Locate the regular expression CodeMirror input area and send the email regex pattern.

  3. Locate the test string editor area, type `"Contact us at support@example.com or sales@domain.org"`, and assert the match indicator badge shows `"2 matches"`.

### Day 121: Decathlon Sports Store Multi-Filter & Size Selection

* **Problem:** Search Decathlon for `"Backpack"`, filter by `"Price: Low to High"`, open the first product, and extract its customer review rating and warranty details.

* **URL:** `https://www.decathlon.in/`

* **How to do it:**

  1. Enter `"Backpack"` in the search bar and submit.

  2. Open the `"Sort by"` dropdown and select `"Price: Low to High"`.

  3. Click the first product card and extract the rating score on the product detail page.

### Day 122: Postman Public API Network Search & Collection View

* **Problem:** Search Postman's Public API Network for `"Stripe"`, open the official Stripe workspace/collection, and verify the list of API endpoints loads in the left tree.

* **URL:** `https://www.postman.com/explore`

* **How to do it:**

  1. Locate the search bar on Postman Explore, type `"Stripe"`, and press Enter.

  2. Click on the `"Stripe Developers"` public workspace or collection result.

  3. Wait for the left sidebar collection tree to load and print the names of the top 3 API folders.

### Day 123: Kayak / Skyscanner Multi-Filter Flight Duration Slider

* **Problem:** Perform a one-way flight search on Kayak, wait for results to load, and filter by `"Nonstop"` flights only using the left sidebar checkboxes.

* **URL:** `https://www.kayak.com/flights`

* **How to do it:**

  1. Fill in Origin (`NYC`), Destination (`LON`), and a future departure date, then click Search.

  2. Wait for the flight search results list and filter sidebar to finish loading.

  3. Check the `"Nonstop"` checkbox under the Stops filter section and verify the result count updates.

### Day 124: Notion Public Page Toggle List & Table of Contents Navigation

* **Problem:** Open a public Notion documentation/template page, expand all collapsed toggle headings (`▸`), and verify hidden nested bullet points become visible.

* **URL:** `https://www.notion.so/help`

* **How to do it:**

  1. Navigate to the Notion Help Center and click on `"Getting started"`.

  2. Locate collapsible sidebar sections or page toggle buttons (`div[role='button']`).

  3. Click a collapsed section and verify the nested child links appear in the DOM.

### Day 125: Myntra / Ajio Apparel Filter by Color & Discount

* **Problem:** Search Myntra for `"Men T-shirts"`, apply the `"Black"` color filter and `"30% and above"` discount radio filter, and verify the active filter pills appear at the top.

* **URL:** `https://www.myntra.com/`

* **How to do it:**

  1. Type `"Men T-shirts"` into `.desktop-searchBar` and press Enter.

  2. On the left filter sidebar, click the `"Black"` checkbox under Color and `"30% and above"` under Discount Range.

  3. Wait for the `.filter-summary-filterList` tags at the top of the grid to render and assert both filters are listed.

### Day 126: LeetCode Public Problemset Filtering by Difficulty & Tag

* **Problem:** Open LeetCode's public problem list, filter by Difficulty `"Easy"` and Status `"Todo"`, and print the titles and acceptance rates of the first 5 problems.

* **URL:** `https://leetcode.com/problemset/`

* **How to do it:**

  1. Wait for the problem table rows (`div[role='row']`) to render.

  2. Click the `"Difficulty"` dropdown button and select `"Easy"`.

  3. Wait for the table to refresh and print the problem title and acceptance percentage of the first 5 rows.

### Day 127: Kaggle Datasets Search & File Size Verification

* **Problem:** Search Kaggle Datasets for `"Credit Card Fraud"`, filter by file type `"CSV"`, open the top dataset, and extract its total file size and usability score.

* **URL:** `https://www.kaggle.com/datasets`

* **How to do it:**

  1. Locate the dataset search input, type `"Credit Card Fraud"`, and press Enter.

  2. Click the `"Filters"` button and select `"CSV"` under File Types.

  3. Click the first dataset result and print the Usability rating and file size shown on the dataset page.

### Day 128: Figma Community File Search & Preview Interaction

* **Problem:** Search Figma Community for `"Mobile App Wireframe"`, filter by `"Free"`, open a community file page, and verify the interactive preview frame loads.

* **URL:** `https://www.figma.com/community`

* **How to do it:**

  1. Type `"Mobile App Wireframe"` into the community search bar and press Enter.

  2. Click the `"Free"` filter pill.

  3. Click the first template card and verify the preview container renders on the details page.

### Day 129: TripAdvisor Restaurant Search & Cuisine Checkbox Filtering

* **Problem:** Search TripAdvisor for restaurants in `"Rome"`, check the `"Italian"` cuisine filter and `"Vegetarian Friendly"` dietary restriction checkbox, and verify the results update.

* **URL:** `https://www.tripadvisor.com/`

* **How to do it:**

  1. Click `"Restaurants"` or type `"Rome restaurants"` into the main search bar and submit.

  2. Scroll down the left filter panel to check `"Italian"` and `"Vegetarian Friendly"`.

  3. Wait for the restaurant list to refresh and print the top-ranked restaurant name.

### Day 130: DuckDuckGo Maps / Bing Maps Driving Directions Route Calculation

* **Problem:** Open Bing Maps, click `"Directions"`, enter `"Seattle, WA"` as start and `"Portland, OR"` as destination, and extract the estimated driving distance and travel time.

* **URL:** `https://www.bing.com/maps`

* **How to do it:**

  1. Click the `"Directions"` icon on the left panel.

  2. Type `"Seattle, WA"` into the starting point input (`input[title='From']`) and `"Portland, OR"` into the destination input (`input[title='To']`), then press Enter.

  3. Wait for the route summary card to render and print the miles/km and hours/minutes.

### Day 131: GitHub Pull Requests Tab & Label Filtering

* **Problem:** Open the `microsoft/playwright` GitHub repository, navigate to `"Pull requests"`, filter by `is:open label:browser-chromium`, and count the matching PRs.

* **URL:** `https://github.com/microsoft/playwright/pulls`

* **How to do it:**

  1. Locate the Pull Requests filter bar (`#js-issues-search`).

  2. Clear the existing text, enter `"is:pr is:open"`, and press Enter.

  3. Extract the open PR count from the table header (`a[data-ga-click*='Open']`).

### Day 132: Hugging Face Models Hub Task Filtering

* **Problem:** Visit Hugging Face Models, filter by the `"Text Generation"` task on the left sidebar, sort by `"Most Downloads"`, and print the top 5 model IDs.

* **URL:** `https://huggingface.co/models`

* **How to do it:**

  1. Click `"Text Generation"` under the Natural Language Processing tasks on the left panel.

  2. Open the `"Sort:"` dropdown at the top right and select `"Most Downloads"`.

  3. Loop through the first 5 `article` model cards and print their repository names.

### Day 133: Coursera / edX Free Course Audit Filter

* **Problem:** Search edX for `"Data Science"`, apply the `"Free"` availability filter, and print the university/institution name offering the top 3 courses.

* **URL:** `https://www.edx.org/`

* **How to do it:**

  1. Enter `"Data Science"` in the search bar and submit.

  2. Locate the filter sidebar and check `"Free"` (or `"Audit"`).

  3. Extract the course title and partner university name from the first 3 result cards.

### Day 134: Worldometers Live Population Counter Real-Time Change Check

* **Problem:** Open Worldometers, capture the live Current World Population number, wait 3 seconds, capture it again, and assert that the second number is strictly greater than the first.

* **URL:** `https://www.worldometers.info/world-population/`

* **How to do it:**

  1. Locate the main live population counter (`div.maincounter-number`).

  2. Read its text, strip all commas `,`, and parse it into a `long` integer `count1`.

  3. Wait 3 seconds, re-read and parse `count2`, and assert `count2 > count1`.

### Day 135: BookMyShow Movie City Selection & Language Filter

* **Problem:** Open BookMyShow, select `"Mumbai"` as your city, navigate to `"Movies"`, filter by `"Hindi"` or `"English"`, and print the currently running movie titles.

* **URL:** `https://in.bookmyshow.com/`

* **How to do it:**

  1. Click `"Mumbai"` in the city selection modal.

  2. Click the `"Movies"` tab in the top navigation bar.

  3. Click a language filter chip (e.g., `"English"`) and print the displayed movie card titles.

## Phase 3: Advanced Real-World Automation & Architecture (Days 136–150)

### Day 136: Chrome Internal Shadow DOM Traversal (`chrome://settings`)

* **Problem:** Navigate to `chrome://settings/appearance` and pierce through 4+ nested Shadow Roots (`settings-ui` -> `settings-main` -> `settings-basic-page` -> `settings-appearance-page`) to toggle `"Show home button"`.

* **URL:** `chrome://settings/appearance`

* **How to do it:**

  1. Note that `chrome://` pages are built entirely with nested Polymer Web Components.

  2. Chain `.getShadowRoot()` calls step-by-step from `settings-ui` down to `settings-appearance-page`.

  3. Locate the `cr-toggle` element for `"Show home button"` and click it.

### Day 137: Intercepting GraphQL Requests on GitHub / LeetCode via CDP

* **Problem:** Attach a Selenium 4 `DevTools` network listener on LeetCode's problemset page and intercept the `POST /graphql` request payload and response status.

* **URL:** `https://leetcode.com/problemset/`

* **How to do it:**

  1. Initialize `DevTools`, send `Network.enable`, and attach listeners for `Network.requestWillBeSent` and `Network.responseReceived`.

  2. Filter for requests where the URL ends with `/graphql` and the HTTP method is `POST`.

  3. Print the GraphQL operation name from `postData` and its HTTP status code.

### Day 138: Blocking Third-Party Ads & Tracking Scripts via CDP (`Network.setBlockedURLs`)

* **Problem:** Use Chrome DevTools Protocol to block analytics and ad domains (e.g., `*doubleclick.net*`, `*google-analytics.com*`) before loading a heavy news site, and measure the page load speed improvement.

* **URL:** `https://www.cnn.com/`

* **How to do it:**

  1. Enable `Network.enable` on `DevTools`.

  2. Send `Network.setBlockedURLs` with wildcard patterns for common ad/tracker scripts.

  3. Navigate to `https://www.cnn.com/` and verify in `Network.loadingFailed` events that those requests were blocked (`BlockedReason.INSPECTOR`).

### Day 139: Mocking Browser Timezone & Locale via CDP on Time.is

* **Problem:** Override the browser's timezone to `"America/New_York"` using CDP (`Emulation.setTimezoneOverride`) and verify that `Time.is` detects your location/clock as New York time.

* **URL:** `https://time.is/`

* **How to do it:**

  1. Execute CDP command `Emulation.setTimezoneOverride` with `timezoneId: "America/New_York"`.

  2. Navigate to `https://time.is/`.

  3. Assert that the main location header (`#msgdiv`) or clock matches New York / EDT/EST.

### Day 140: Automating Multi-Tab Comparison Across 3 Live Job Portals

* **Problem:** Open LinkedIn Jobs, Indeed, and Glassdoor in 3 separate browser tabs within the same session, search for `"SDET"` in each tab, and print the top job title from each portal.

* **URLs:** `https://www.linkedin.com/jobs/search` | `https://in.indeed.com/` | `https://www.glassdoor.co.in/Job/index.htm`

* **How to do it:**

  1. Open Tab 1 and search `"SDET"`.

  2. Use `driver.switchTo().newWindow(WindowType.TAB)` twice to open Tabs 2 and 3, searching `"SDET"` in each.

  3. Loop through `driver.getWindowHandles()`, switch to each tab, and print the page title and top result.

### Day 141: Canvas-Based Signature / Drawing Pad Automation

* **Problem:** Open a live HTML5 `<canvas>` drawing web app (like Kleki or Signature Pad demo), draw a square or your initials using `Actions` (`moveToElement`, `clickAndHold`, `moveByOffset`), and verify the canvas data URL changes.

* **URL:** `https://szimek.github.io/signature_pad/`

* **How to do it:**

  1. Locate the `<canvas>` element and execute JavaScript `return arguments[0].toDataURL();` to save the blank canvas Base64 string.

  2. Use `Actions` to click and drag across 4 connected points inside the canvas boundaries.

  3. Re-run `toDataURL()` and assert the Base64 string is now different from the blank state.

### Day 142: Handling Dynamic Sticky Headers Intercepting Element Clicks

* **Problem:** On a documentation site with a fixed sticky top navbar (like MDN or Bootstrap Docs), scroll past an element and programmatically handle `ElementClickInterceptedException` by scrolling with a vertical offset.

* **URL:** `https://getbootstrap.com/docs/5.3/components/buttons/`

* **How to do it:**

  1. Scroll down to the bottom of the page, then scroll up to a mid-page link using `scrollIntoView(true)` (which aligns the element right behind the sticky header).

  2. Adjust scroll position with `window.scrollBy(0, -100)` via `JavascriptExecutor` so the sticky header clears the element, then click it cleanly.

### Day 143: Exporting Live HTML Financial Tables to CSV via Custom Parser

* **Problem:** Scrape the cryptocurrency market cap table (Top 25 coins: Rank, Name, Symbol, Price, 24h %, Market Cap) from CoinGecko or CoinMarketCap and write it cleanly to a local `.csv` file.

* **URL:** `https://www.coingecko.com/`

* **How to do it:**

  1. Locate the main market table rows (`table tbody tr`).

  2. Loop through the first 25 rows and extract text from each `<td>` cell, stripping newlines and extra spaces.

  3. Write the rows into `crypto_prices.csv` and assert the file contains 26 lines (1 header + 25 data rows).

### Day 144: Testing Print Media CSS Emulation (`Emulation.setEmulatedMedia`)

* **Problem:** Emulate `"print"` CSS media mode via Chrome DevTools on a Wikipedia article and verify that navigation sidebars and edit links are hidden (`display: none`) in print view.

* **URL:** `https://en.wikipedia.org/wiki/Software_testing`

* **How to do it:**

  1. Navigate to the article and verify `#mw-panel` or `.vector-column-start` is visible in `"screen"` mode.

  2. Execute CDP command `Emulation.setEmulatedMedia` with `media: "print"`.

  3. Assert that the navigation sidebar element is no longer displayed (`!element.isDisplayed()`).

### Day 145: Automating Keyboard-Only Accessibility & Tab Order Audit

* **Problem:** Press `Keys.TAB` 15 consecutive times on GitHub's homepage, logging `driver.switchTo().activeElement()` after each press to verify focus indicators and `"Skip to content"` accessibility links work.

* **URL:** `https://github.com/`

* **How to do it:**

  1. Start from `<body>` and send `Keys.TAB` using `Actions`.

  2. After each `TAB`, call `WebElement active = driver.switchTo().activeElement()` and print its tag name, text, and `aria-label`.

  3. Assert that the very first tab stop is the `"Skip to content"` accessibility link.

### Day 146: Handling Real-Time WebSocket / Live Ticker Updates (TradingView / Binance)

* **Problem:** Open Binance's public BTC/USDT spot trading page, monitor the live order book or ticker price element, and verify that at least 3 distinct price ticks occur within 10 seconds without any page refresh.

* **URL:** `https://www.binance.com/en/trade/BTC_USDT`

* **How to do it:**

  1. Dismiss any cookie or region popup if displayed.

  2. Locate the live ticker price element (`div.showPrice`).

  3. Poll the element every 500ms for 10 seconds, storing unique price strings in a `Set<String>`, and assert `uniquePrices.size() >= 3`.

### Day 147: Offline Mode Error Handling & Recovery via CDP

* **Problem:** Load a page on MDN Web Docs, switch the browser to `offline: true` via CDP (`Network.emulateNetworkConditions`), click a link to verify the browser offline dinosaur/error state, then restore `offline: false` and reload.

* **URL:** `https://developer.mozilla.org/en-US/docs/Web/API`

* **How to do it:**

  1. Load the initial URL normally.

  2. Send `Network.emulateNetworkConditions` with `offline: true`, `latency: 0`, `downloadThroughput: 0`, `uploadThroughput: 0`.

  3. Click any documentation link and catch the `WebDriverException` (`ERR_INTERNET_DISCONNECTED`), then restore `offline: false` and call `driver.navigate().refresh()`.

### Day 148: Auditing All External Links & SSL/HTTP Status on a Live Site

* **Problem:** Extract all external outbound links (`href` not matching the current domain) on Python.org's homepage and check their HTTP status codes concurrently using multi-threading.

* **URL:** `https://www.python.org/`

* **How to do it:**

  1. Collect all `<a>` tags where `href` starts with `http` and does not contain `python.org`.

  2. Deduplicate the URLs using a `Set<String>`.

  3. Use a thread pool (`ExecutorService` in Java or `ThreadPoolExecutor` in Python) to send HTTP `HEAD` requests in parallel and log any broken links.

### Day 149: Generating a Self-Contained HTML Failure Report with Base64 Screenshots

* **Problem:** Intentionally run an assertion that fails on a live website (e.g., asserting an incorrect price or title on Wikipedia), catch the `AssertionError` in a test listener/hook, capture a Base64 screenshot, and embed it into an HTML report file.

* **URL:** `https://www.wikipedia.org/`

* **How to do it:**

  1. Wrap your test assertion inside a `try-catch (AssertionError e)` block.

  2. Inside the `catch` block, call `((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64)`.

  3. Write an HTML file containing `<img src="data:image/png;base64,..." />` alongside the stack trace and failing URL.

### Day 150: Cross-Portal Flight Fare Aggregator Framework (Grand Capstone)

* **Problem:** Architect a complete Page Object Model (POM) test suite with a reusable `BasePage` class, custom `FluentWait` utilities, and CDP network logging that searches the **same flight route and date** across two live travel portals (e.g., EaseMyTrip and Kayak), extracts the cheapest fare from each, and outputs a formatted comparison table.

* **URLs:** `https://www.easemytrip.com/` & `https://www.kayak.com/flights`

* **How to do it:**

  1. Build a `BasePage` class containing smart `safeClick()`, `typeAndSelectAutocomplete()`, and `waitForLoaderToDisappear()` helper methods.

  2. Implement `EaseMyTripPage` and `KayakPage` extending `BasePage`, encapsulating all site-specific locators and currency-parsing logic.

  3. Execute both searches in a parameterized test runner, log any failed XHR calls via CDP, and print a side-by-side fare comparison summary.