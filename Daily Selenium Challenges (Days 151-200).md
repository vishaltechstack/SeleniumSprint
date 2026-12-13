# 50 More Daily Selenium Automation Challenges (Days 151–200: Real-World Websites)

Welcome to Part 4 of your Selenium WebDriver mastery series! These 50 challenges (Days 151 to 200) introduce another fresh set of **real, everyday websites** across developer utilities, maps, finance, education, e-commerce, and productivity tools—progressing from foundational interactions to advanced browser automation, CDP listeners, and architectural frameworks.

## Phase 1: Basic Real-World Interactions (Days 151–165)

### Day 151: Can I Use Browser Feature Support Lookup

* **Problem:** Search for `"css-grid"` on Can I Use and extract the global browser support percentage displayed at the top right of the feature card.

* **URL:** `https://caniuse.com/`

* **How to do it:**

  1. Locate the main search input (`#feat_search`), type `"css-grid"`, and wait for the live filter results to render.

  2. Locate the first feature result section (`section.feature-block`).

  3. Extract the global support percentage text (`div.support-stats`) and print it.

### Day 152: ColorHunt Palette Hex Code Extraction

* **Problem:** Open ColorHunt's trending color palettes page and extract the 4 hexadecimal color codes from the very first palette card.

* **URL:** `https://colorhunt.co/`

* **How to do it:**

  1. Wait for the palette grid (`.feed .item`) to load.

  2. Locate the first palette card and hover over its 4 color bands (`div.place`).

  3. Extract the `span` hex code text from each of the 4 bands and print them.

### Day 153: Google Fonts Typeface Search & Preview Text Update

* **Problem:** Search Google Fonts for `"Roboto"`, type `"Automated Testing 2026"` into the live preview text box, and verify the font card preview updates.

* **URL:** `https://fonts.google.com/`

* **How to do it:**

  1. Locate the search bar (`input[aria-label='Search fonts']`), type `"Roboto"`, and press Enter.

  2. Locate the `"Preview"` text input field and replace its text with `"Automated Testing 2026"`.

  3. Verify that the `"Roboto"` font card displays your custom preview sentence.

### Day 154: Random.org True Random Integer Generator

* **Problem:** Use Random.org's integer generator to generate 5 random numbers between `1` and `100` and verify that exactly 5 numbers are returned.

* **URL:** `https://www.random.org/integers/`

* **How to do it:**

  1. Locate the `"Generate"` input (`input[name='num']`), clear it, and type `"5"`.

  2. Ensure `min` is `"1"` and `max` is `"100"`, then click `"Get Numbers"`.

  3. Wait for the `<pre class="data">` output block to load, split the text by whitespace/newlines, and assert the count is 5.

### Day 155: Epoch Converter Unix Timestamp Verification

* **Problem:** Open Epoch Converter, capture the live ticking Unix timestamp at the top of the page, and verify it is a 10-digit numeric string.

* **URL:** `https://www.epochconverter.com/`

* **How to do it:**

  1. Locate the live epoch clock element (`#ecclock`).

  2. Fetch its text and assert using a regex (`^\d{10}$`) that it consists of 10 digits.

### Day 156: HTTPBin HTML Form Submission & Response Verification

* **Problem:** Fill out the sample pizza order form on HTTPBin (customer name, telephone, size radio button, toppings checkboxes) and verify the JSON echo response matches your inputs.

* **URL:** `https://httpbin.org/forms/post`

* **How to do it:**

  1. Fill in `custname`, `custtel`, `custemail`, select a pizza `size` radio button, and check two `topping` checkboxes.

  2. Click the `"Submit order"` button.

  3. Read the JSON text inside `<pre>` on the resulting page and assert your customer name and toppings are present.

### Day 157: RubyGems Package Search & Total Downloads Check

* **Problem:** Search RubyGems.org for `"selenium-webdriver"` and extract its total downloads count and latest version number.

* **URL:** `https://rubygems.org/`

* **How to do it:**

  1. Locate the search input (`#home_query`), type `"selenium-webdriver"`, and press Enter.

  2. Click the `selenium-webdriver` gem result link.

  3. Extract the version number (`i.page__subheading`) and total downloads count from the right sidebar.

### Day 158: Maven Central Repository Artifact Lookup

* **Problem:** Search Maven Central (`central.sonatype.com`) for `"selenium-java"` and print the latest version number and published date of `org.seleniumhq.selenium:selenium-java`.

* **URL:** `https://central.sonatype.com/`

* **How to do it:**

  1. Enter `"selenium-java"` in the search input and submit.

  2. Locate the result card matching `org.seleniumhq.selenium` / `selenium-java`.

  3. Extract and print the version tag and updated timestamp.

### Day 159: National Weather Service (weather.gov) Forecast Lookup

* **Problem:** Search for ZIP code `"10001"` (New York, NY) on the US National Weather Service website and extract the current temperature in Fahrenheit.

* **URL:** `https://www.weather.gov/`

* **How to do it:**

  1. Locate the local forecast input box (`#inputstring`), type `"10001"`, wait for the dropdown suggestion, and select it (or click `"Go"`).

  2. Wait for the forecast page to load and extract the temperature from `.myforecast-current-lrg`.

### Day 160: CIA World Factbook Country Profile Extraction

* **Problem:** Open the CIA World Factbook Countries list, navigate to `"Japan"`, and extract its Population figure from the People and Society section.

* **URL:** `https://www.cia.gov/the-world-factbook/countries/`

* **How to do it:**

  1. Search for `"Japan"` in the country filter input or click `"Japan"` from the alphabetical list.

  2. Scroll to the `"People and Society"` heading on Japan's profile page.

  3. Locate the `"Population"` subheading and print the paragraph text immediately below it.

### Day 161: TimeAndDate.com World Clock City Comparison

* **Problem:** Open TimeAndDate's World Clock page and extract the current local times displayed for `"London"`, `"New York"`, and `"Tokyo"`.

* **URL:** `https://www.timeanddate.com/worldclock/`

* **How to do it:**

  1. Locate the world clock table (`table.zebra`).

  2. Loop through the table cells (`<td>`) to find `"London"`, `"New York"`, and `"Tokyo"`.

  3. For each city, extract the adjacent cell containing its live time string and print them.

### Day 162: Project Gutenberg Top 100 E-Books Extraction

* **Problem:** Visit Project Gutenberg's Top 100 E-Books page and print the titles of the top 10 most downloaded books yesterday.

* **URL:** `https://www.gutenberg.org/browse/scores/top`

* **How to do it:**

  1. Locate the `<ol>` ordered list immediately following the `"Top 100 EBooks yesterday"` heading.

  2. Find all `<li>` items inside that first `<ol>` list.

  3. Loop through the first 10 items and print their link text.

### Day 163: Unsplash Topic Navigation & Photographer Credit Check

* **Problem:** Open Unsplash, click on the `"Nature"` topic tab in the top navigation bar, open the first photo modal, and extract the photographer's name.

* **URL:** `https://unsplash.com/`

* **How to do it:**

  1. Click the `"Nature"` link in the horizontal topic bar.

  2. Click the first photo in the masonry grid to open its lightbox modal.

  3. Locate the photographer profile link in the modal header and print their name.

### Day 164: Product Hunt Daily Top Products Extraction

* **Problem:** Visit Product Hunt's homepage and extract the names, taglines, and upvote counts of the top 5 featured products of the day.

* **URL:** `https://www.producthunt.com/`

* **How to do it:**

  1. Wait for the main product feed items to render.

  2. Loop through the first 5 product cards.

  3. Extract the product title, short description, and upvote button number for each.

### Day 165: AlternativeTo Software Alternatives Search

* **Problem:** Search AlternativeTo for `"Photoshop"` and print the top 5 open-source or free alternatives listed on the page.

* **URL:** `https://alternativeto.net/`

* **How to do it:**

  1. Type `"Photoshop"` into the main search bar and select `"Adobe Photoshop"` from the autocomplete dropdown.

  2. Wait for the alternatives list (`ul.app-list li`) to load.

  3. Loop through the first 5 items and print each alternative's name (`h2 a`).

## Phase 2: Intermediate Real-World Workflows (Days 166–185)

### Day 166: GeeksforGeeks Practice Problem Difficulty & Company Tag Filter

* **Problem:** Open GeeksforGeeks Practice portal, filter problems by Difficulty `"Basic"` and Company `"Amazon"`, and print the first 5 problem titles.

* **URL:** `https://www.geeksforgeeks.org/explore`

* **How to do it:**

  1. Dismiss any login/cookie popup if shown.

  2. On the left filter panel, expand `"Difficulty"` and check `"Basic"`, then expand `"Companies"` and check `"Amazon"`.

  3. Wait for the problem list to refresh and print the first 5 problem titles.

### Day 167: MDN Interactive CSS Playground (`interactive-examples`) iFrame Manipulation

* **Problem:** Open MDN's `border-radius` documentation page, switch into the live interactive CSS demo `<iframe>`, click a different preset CSS option, and verify the preview box style updates.

* **URL:** `https://developer.mozilla.org/en-US/docs/Web/CSS/border-radius`

* **How to do it:**

  1. Scroll down to the `"Try it"` interactive example section and switch into `iframe.interactive`.

  2. Click the second CSS preset button (`button.example-choice`).

  3. Locate the preview element (`#example-element`) and verify its computed `border-radius` CSS value matches the selected preset.

### Day 168: JSONLint Live JSON Validator (Valid vs Invalid Syntax)

* **Problem:** Paste malformed JSON into JSONLint, click `"Validate JSON"`, verify the red syntax error banner appears, then fix the JSON and verify the green `"Valid JSON"` message.

* **URL:** `https://jsonlint.com/`

* **How to do it:**

  1. Locate the CodeMirror editor area (or use JavaScript to set the editor value) and input `{"name": "Selenium", "version": 4,}`.

  2. Click `"Validate JSON"` and assert that `#result-container` displays an error message.

  3. Remove the trailing comma, click `"Validate JSON"` again, and assert `#result-container` shows `"Valid JSON"`.

### Day 169: Base64 Encode/Decode Live Conversion Tool

* **Problem:** Enter `"Selenium WebDriver 2026"` into Base64Encode.org, click `"ENCODE"`, and assert that the output textarea equals `"U2VsZW5pdW0gV2ViRHJpdmVyIDIwMjY="`.

* **URL:** `https://www.base64encode.org/`

* **How to do it:**

  1. Locate the top input `<textarea>` (`#input`) and type `"Selenium WebDriver 2026"`.

  2. Click the `"ENCODE"` submit button (`#submit_text`).

  3. Read the value attribute of the output `<textarea>` (`#output`) and assert it matches `"U2VsZW5pdW0gV2ViRHJpdmVyIDIwMjY="`.

### Day 170: OpenLibrary Book Search & Borrow/Preview Availability Check

* **Problem:** Search OpenLibrary for `"Dune Frank Herbert"`, filter by `"Ebooks"` with `"Full text"` availability, and print the first 3 matching editions.

* **URL:** `https://openlibrary.org/`

* **How to do it:**

  1. Type `"Dune Frank Herbert"` in the search input (`input[name='q']`) and press Enter.

  2. On the left sidebar, click `"Ebooks"` under Availability.

  3. Loop through the first 3 `.searchResultItem` cards and print the book title and publish year.

### Day 171: Steam Store Game Search & OS Platform Filtering

* **Problem:** Search the Steam Store for `"Portal"`, filter results by `"macOS"` and `"Special Offers"`, and print the titles and discounted prices of the top 3 games.

* **URL:** `https://store.steampowered.com/search/`

* **How to do it:**

  1. Enter `"Portal"` into the search bar (`#term`) and click Search.

  2. On the right-hand filter sidebar, check `"macOS"` under Narrow by OS and `"Special Offers"`.

  3. Wait for `#search_resultsRows` to update and print the title and discount price of the top 3 rows.

### Day 172: GOG.com DRM-Free Store Genre & Price Filter

* **Problem:** Open GOG.com's game catalog, filter by Genre `"RPG"` and Price `"Under $10"`, and verify the active filter tags appear above the game grid.

* **URL:** `https://www.gog.com/en/games`

* **How to do it:**

  1. Dismiss the cookie banner if visible.

  2. Expand the `"Genres"` filter on the left sidebar and check `"Role-playing"`.

  3. Expand `"Price"` and select `"Under $10"`, then assert both filter chips appear at the top of the catalog.

### Day 173: Wayfair / IKEA Furniture Dimensions & Review Tab Switching

* **Problem:** Search Wayfair for `"Bookshelf"`, open the first product page, and click through the `"Specifications"` and `"Reviews"` accordion/tabs to verify their content panels expand.

* **URL:** `https://www.wayfair.com/`

* **How to do it:**

  1. Search for `"Bookshelf"` and click the first product card.

  2. Scroll to the product details section and click `"Specifications"` (or `"Weights & Dimensions"`).

  3. Assert that the dimensions table becomes visible in the DOM.

### Day 174: Nordstrom / Macy's Apparel Size Matrix Selection

* **Problem:** Search Macy's for `"Men's Jacket"`, open a product detail page, select a color swatch, select size `"L"`, and verify the selected size label updates.

* **URL:** `https://www.macys.com/`

* **How to do it:**

  1. Close any international shipping/promo modal if displayed.

  2. Search `"Men's Jacket"` and click the first product result.

  3. Click an available size swatch button (`L`) and assert the size indicator text updates to `"L"`.

### Day 175: Yahoo Sports NBA / NFL Standings Table Extraction

* **Problem:** Open Yahoo Sports NBA Standings, switch between `"Eastern Conference"` and `"Western Conference"` tabs, and print the #1 seeded team in each conference.

* **URL:** `https://sports.yahoo.com/nba/standings/`

* **How to do it:**

  1. Locate the first table on the standings page and extract the team name in row 1.

  2. Click the `"Western"` conference tab (or scroll to the second standings table) and extract its #1 ranked team.

### Day 176: Reuters / Bloomberg Economic Calendar or Market Movers Table

* **Problem:** Open MarketWatch's US Markets overview page and extract the top 3 `"Gainers"` and top 3 `"Decliners"` from the market movers tables.

* **URL:** `https://www.marketwatch.com/markets/us`

* **How to do it:**

  1. Scroll to the `"Market Movers"` section on the page.

  2. Extract the ticker symbol and percentage change for the first 3 rows in the Gainers table.

  3. Switch to or locate the Decliners table and extract the top 3 losing tickers.

### Day 177: Diffchecker Text Comparison Tool Automation

* **Problem:** Paste two slightly different multi-line code snippets into Diffchecker's Original and Changed text editors, click `"Find Difference"`, and verify that the diff viewer highlights the added and removed lines.

* **URL:** `https://www.diffchecker.com/`

* **How to do it:**

  1. Close any sign-up or cookie modal if prompted.

  2. Locate the left editor (`Original text`) and type `"line 1\nline 2\nline 3"`; locate the right editor (`Changed text`) and type `"line 1\nline 2 modified\nline 3"`.

  3. Click `"Find Difference"` and assert that the diff output panel shows `1 removal` and `1 addition`.

### Day 178: Draw.io / Excalidraw Browser Diagramming Canvas Check

* **Problem:** Open Excalidraw (the open-source whiteboard web app), dismiss the welcome overlay, select the Rectangle tool (`R`), draw a rectangle on the canvas, and verify the undo button becomes enabled.

* **URL:** `https://excalidraw.com/`

* **How to do it:**

  1. Navigate to `https://excalidraw.com/` and click anywhere on the canvas to dismiss the welcome overlay.

  2. Send key `"r"` (or click the Rectangle tool icon in the top toolbar).

  3. Use `Actions` (`moveToElement`, `clickAndHold`, `moveByOffset(120, 80)`, `release`) on the `<canvas>` element and verify the Undo button is no longer disabled.

### Day 179: Crunchbase / AngelList (Wellfound) Startup Directory Search

* **Problem:** Visit Wellfound's public startup directory, filter startups by location `"San Francisco"` or market `"Artificial Intelligence"`, and print the first 5 company names.

* **URL:** `https://wellfound.com/discover/startups`

* **How to do it:**

  1. Dismiss any cookie banner if visible.

  2. Click on `"Artificial Intelligence"` under featured markets/collections.

  3. Wait for the startup cards to render and print the company titles of the first 5 listings.

### Day 180: Zillow Real Estate Map & List Split-View Filtering

* **Problem:** Search Zillow for homes for sale in `"Austin, TX"`, open the `"Beds & Baths"` filter dropdown, select `"3+"` bedrooms, and verify the listing count updates.

* **URL:** `https://www.zillow.com/`

* **How to do it:**

  1. Type `"Austin, TX"` into the homepage search bar and press Enter.

  2. Click the `"Beds & Baths"` filter button (`#beds`) in the top filter bar.

  3. Click `"3+"` under Bedrooms, click `"Apply"`, and verify the search results list refreshes.

### Day 181: Best Buy Store Pickup & Price Filter Workflow

* **Problem:** Search Best Buy for `"4K Monitor"`, check the `"Free Shipping"` or `"On Sale"` filter checkbox on the left sidebar, and print the top 3 product titles and SKU numbers.

* **URL:** `https://www.bestbuy.com/`

* **How to do it:**

  1. Select `"United States"` if prompted by the country selector splash page.

  2. Search `"4K Monitor"` in `#gh-search-input`.

  3. Check `"On Sale"` in the left sidebar facets and extract the title and price of the first 3 `.sku-item` cards.

### Day 182: Coursera Guided Projects Duration & Skill Filter

* **Problem:** Open Coursera's Guided Projects catalog, filter by `"Under 2 hours"` duration and `"Beginner"` level, and print the first 5 project titles.

* **URL:** `https://www.coursera.org/projects`

* **How to do it:**

  1. Locate the filter sidebar on the left and check `"Beginner"` under Level and `"Less Than 2 Hours"` under Duration.

  2. Wait for the search results grid to refresh.

  3. Loop through the first 5 project cards and print their titles.

### Day 183: HackerRank Dashboard Track Navigation & Subdomain Filtering

* **Problem:** Open HackerRank's public Practice/Prepare page, click on the `"Java"` or `"Python"` domain card, check the `"Easy"` difficulty filter, and print the first 5 challenge names.

* **URL:** `https://www.hackerrank.com/domains/python`

* **How to do it:**

  1. Navigate directly to the Python domain URL.

  2. Check the `"Easy"` checkbox under Difficulty on the right-hand filter sidebar.

  3. Wait for the challenge list to update and print the `<h4>` titles of the first 5 challenges.

### Day 184: NASA Mars Rover Photos API Explorer / Public Gallery

* **Problem:** Open NASA's Mars Exploration Program gallery, filter images by Rover `"Curiosity"` or `"Perseverance"`, open the first image details page, and extract the Earth Date and Camera used.

* **URL:** `https://mars.nasa.gov/mars2020/multimedia/raw-images/`

* **How to do it:**

  1. Wait for the raw image gallery grid to load.

  2. Click the first raw image thumbnail to open its detail view.

  3. Extract the `"Date Taken"` and `"Camera"` metadata fields from the image details panel.

### Day 185: Web.dev Lighthouse / Performance Articles Search & Tag Filter

* **Problem:** Visit Google's `web.dev` portal, navigate to `"Learn"` or `"Blog"`, filter by `"Performance"`, and verify that every displayed article card has a `"Performance"` category tag.

* **URL:** `https://web.dev/blog`

* **How to do it:**

  1. Click the `"Performance"` filter chip/tag at the top of the blog feed.

  2. Wait for the article cards to filter.

  3. Loop through the first 6 visible cards and assert each contains the `"Performance"` tag badge.

## Phase 3: Advanced Real-World Automation & Architecture (Days 186–200)

### Day 186: Automating Multi-Layer Shadow DOM on Polymer Shop Demo

* **Problem:** Navigate to Google's Polymer Shop progressive web app (`shop.polymer-project.org`), pierce nested Shadow DOM boundaries (`shop-app` -> `shop-home` / `shop-list` -> `shop-detail`), and add a `"Men's Tech Shell Full-Zip"` jacket to the cart.

* **URL:** `https://shop.polymer-project.org/`

* **How to do it:**

  1. Locate `<shop-app>` and call `.getShadowRoot()`.

  2. Pierce `<shop-home>`'s shadow root and click `"Shop Now"` under `"Men's Outerwear"`.

  3. Pierce `<shop-list>`'s shadow root to click the first product, then pierce `<shop-detail>`'s shadow root to click `"Add to Cart"`.

### Day 187: Capturing Console Errors & JavaScript Exceptions via CDP (`Log` & `Runtime`)

* **Problem:** Attach a Selenium 4 `DevTools` listener for `Runtime.exceptionThrown` and `Log.entryAdded`, visit a complex web page, and fail the test if any `SEVERE` JavaScript console error occurs.

* **URL:** `https://www.bbc.com/`

* **How to do it:**

  1. Enable `Log.enable` and `Runtime.enable` on your `DevTools` session.

  2. Register listeners that append any `LogEntry` with level `"error"` or any uncaught `ExceptionDetails` to a `List<String> jsErrors`.

  3. Load the page, scroll down to trigger lazy scripts, and assert `jsErrors.isEmpty()`.

### Day 188: Modifying HTTP Request Headers via CDP (`Network.setExtraHTTPHeaders`)

* **Problem:** Inject a custom HTTP header (`X-Automated-By: Selenium-4-Test`) into every outgoing browser request via Chrome DevTools Protocol and verify on `httpbin.org/headers` that the server received it.

* **URL:** `https://httpbin.org/headers`

* **How to do it:**

  1. Enable `Network.enable` on `DevTools`.

  2. Call `Network.setExtraHTTPHeaders` passing a map containing `"X-Automated-By": "Selenium-4-Test"`.

  3. Navigate to `https://httpbin.org/headers` and assert the JSON response echoes `"X-Automated-By": "Selenium-4-Test"`.

### Day 189: Mocking API Responses via CDP (`Fetch.enable` & `Fetch.fulfillRequest`)

* **Problem:** Intercept an outgoing REST API call on JSONPlaceholder (`/todos/1`) using Selenium 4's `NetworkInterceptor` or CDP `Fetch` domain and return a mocked JSON payload (`{"title": "Mocked by Selenium!", "completed": true}`).

* **URL:** `https://jsonplaceholder.typicode.com/`

* **How to do it:**

  1. Set up a Selenium 4 `NetworkInterceptor` (or CDP `Fetch.requestPaused` listener) matching URLs ending in `/todos/1`.

  2. Return a custom `HttpResponse` with status `200`, `Content-Type: application/json`, and your mocked JSON string.

  3. Click the `"Run script"` button on JSONPlaceholder's homepage and verify `#output` displays `"Mocked by Selenium!"`.

### Day 190: Testing Dark Mode (`prefers-color-scheme: dark`) Emulation via CDP

* **Problem:** Emulate OS-level Dark Mode (`Emulation.setEmulatedMedia` with `features: [{name: "prefers-color-scheme", value: "dark"}]`) on MDN Web Docs and verify the `<body>` background CSS color switches to dark gray/black.

* **URL:** `https://developer.mozilla.org/`

* **How to do it:**

  1. First load MDN in `"light"` mode and record `body.getCssValue("background-color")`.

  2. Send CDP `Emulation.setEmulatedMedia` overriding `prefers-color-scheme` to `"dark"`.

  3. Re-read `body.getCssValue("background-color")` and assert the RGB color values changed to a dark theme.

### Day 191: Automating Drag-and-Drop File Upload onto a Dropzone Web App

* **Problem:** Upload a file onto a JavaScript drag-and-drop dropzone (like ImgBB or SVGOMG) where the `<input type="file">` is hidden (`display: none` or `opacity: 0`).

* **URL:** `https://jakearchibald.github.io/svgomg/`

* **How to do it:**

  1. Locate the hidden `input[type='file']` element inside the DOM (do not wait for visibility—use `presenceOfElementLocated`).

  2. If `sendKeys` fails due to element state, use `JavascriptExecutor` to set `arguments[0].style.display = 'block';` first, then send the local `.svg` file path.

  3. Verify the SVG optimizer workspace loads the uploaded graphic.

### Day 192: Visual Layout & Overlapping Element Detection Across Viewports

* **Problem:** Write a bounding-box (`getRect()`) geometric audit script on Python.org that verifies none of the top navigation bar `<li>` items overlap horizontally with each other.

* **URL:** `https://www.python.org/`

* **How to do it:**

  1. Fetch all visible `<li>` items inside `#mainnav ul.navigation`.

  2. Loop through adjacent pairs (`item[i]` and `item[i+1]`) and call `.getRect()`.

  3. Assert that `item[i].x + item[i].width <= item[i+1].x` for every pair in the navbar.

### Day 193: Handling Browser Permission Prompts (Camera/Microphone/Clipboard) via CDP

* **Problem:** Programmatically grant `"clipboardReadWrite"` permission via CDP (`Browser.grantPermissions`) on a web app, click a `"Copy to Clipboard"` button (such as on Bootstrap Docs), and read the clipboard contents via JavaScript `navigator.clipboard.readText()`.

* **URL:** `https://getbootstrap.com/docs/5.3/getting-started/introduction/`

* **How to do it:**

  1. Grant `clipboardReadWrite` and `clipboardSanitizedWrite` permissions via `executeCdpCommand("Browser.grantPermissions", ...)`.

  2. Click the `"Copy to clipboard"` button (`button.btn-clipboard`) on the first HTML code block.

  3. Execute async JavaScript `navigator.clipboard.readText().then(arguments[0])` and assert it contains `<!doctype html>`.

### Day 194: Auditing Web Vitals & Page Performance Timing Metrics via Navigation Timing API

* **Problem:** Load Wikipedia or GitHub and execute `window.performance.getEntriesByType('navigation')[0]` via `JavascriptExecutor` to extract DNS lookup time, TCP connection time, TTFB (Time to First Byte), and DOMContentLoaded duration.

* **URL:** `https://github.com/`

* **How to do it:**

  1. Navigate to `https://github.com/` and wait for `document.readyState === 'complete'`.

  2. Run JavaScript returning `responseStart - requestStart` (TTFB) and `domContentLoadedEventEnd - startTime`.

  3. Print the performance metrics in milliseconds and assert TTFB is under `3000ms`.

### Day 195: Automating Multi-Step Cookie & LocalStorage State Persistence

* **Problem:** Configure custom settings on a web app that saves preferences to `localStorage` (such as Excalidraw dark theme or MDN theme), inspect `window.localStorage` via `JavascriptExecutor`, clear it, reload, and verify the app resets to default.

* **URL:** `https://developer.mozilla.org/`

* **How to do it:**

  1. Click the `"Theme"` switcher button in MDN's top header and select `"Dark"`.

  2. Execute JavaScript `return JSON.stringify(window.localStorage);` and assert the theme key is stored.

  3. Execute `window.localStorage.clear();`, refresh the page, and assert the theme reverts to default.

### Day 196: Crawling & Validating OpenGraph / SEO Meta Tags Across 5 Pages

* **Problem:** Navigate across 5 internal pages of a live documentation site (e.g., Playwright Docs or Selenium Docs) and assert every page has a unique `<title>`, non-empty `<meta name="description">`, and valid `og:title`.

* **URL:** `https://www.selenium.dev/documentation/`

* **How to do it:**

  1. Collect the first 5 sidebar documentation links (`nav.td-sidebar-nav a`).

  2. Visit each URL, extract `driver.getTitle()` and `document.querySelector("meta[name='description']").content`.

  3. Store titles in a `Set<String>` and assert `titles.size() == 5` (no duplicate page titles).

### Day 197: Handling Canvas-Based ReCAPTCHA / Bot-Detection Graceful Fallback

* **Problem:** Build a resilient automation helper that detects if a live site serves a CAPTCHA or Cloudflare challenge (`iframe[title*='reCAPTCHA']` or `#challenge-running`), logs a structured warning, and cleanly aborts or retries with a fresh session instead of hanging until timeout.

* **URL:** `https://www.google.com/recaptcha/api2/demo`

* **How to do it:**

  1. Navigate to the reCAPTCHA demo page.

  2. Implement a `checkForBotChallenge()` utility method that checks `findElements` (zero implicit wait) for `iframe[src*='recaptcha']`.

  3. Assert that your detector accurately identifies the presence of the reCAPTCHA iframe within 1 second.

### Day 198: Concurrent Multi-Browser Grid Execution (Chrome + Firefox / Edge)

* **Problem:** Execute the exact same live search and extraction test on DuckDuckGo concurrently across two different browser drivers (`ChromeDriver` and `FirefoxDriver` or `EdgeDriver`) using parallel test threads and compare execution times.

* **URL:** `https://duckduckgo.com/`

* **How to do it:**

  1. Configure a `ThreadLocal<WebDriver>` factory so parallel threads never collide.

  2. Run a parameterized test with `"chrome"` and `"edge"` (or `"firefox"`) that searches `"Selenium Grid 4"` and verifies the first result.

  3. Log the thread ID, browser name, and elapsed execution time for each thread.

### Day 199: Building a Self-Healing Locator Fallback Engine

* **Problem:** Implement a custom `findElementWithFallback(By primary, By secondary, By tertiary)` wrapper that automatically recovers when a primary ID/CSS locator breaks on a live site by falling back to a semantic ARIA label or text XPath, logging a deprecation warning for the broken primary locator.

* **URL:** `https://www.wikipedia.org/`

* **How to do it:**

  1. Create a helper method accepting a list of `By` locators in priority order.

  2. Pass an intentionally broken primary locator (`By.id("non_existent_search_999")`) alongside a valid secondary locator (`By.cssSelector("input[name='search']")`).

  3. Verify your wrapper catches `NoSuchElementException` on the first locator, logs a warning, locates the element via the second locator, and completes the search.

### Day 200: Enterprise-Grade Live News & Market Intelligence Aggregator (Final Capstone)

* **Problem:** Architect a full, production-style Selenium 4 framework using Page Object Model, `ThreadLocal<WebDriver>`, CDP console error auditing, custom `FluentWait` utilities, and HTML/JSON reporting that scrapes live headlines from **BBC News**, live top tech stories from **Hacker News**, and live crypto prices from **CoinGecko** in a single test run, outputting a unified `daily_briefing.html` dashboard.

* **URLs:** `https://www.bbc.com/news` | `https://news.ycombinator.com/` | `https://www.coingecko.com/`

* **How to do it:**

  1. Design 3 clean Page Objects (`BbcNewsPage`, `HackerNewsPage`, `CoinGeckoPage`) inheriting from a thread-safe `BasePage`.

  2. Attach a CDP listener to record any network failures (`status >= 500`) across all 3 sites.

  3. Collect the top 5 headlines from BBC, top 5 stories from Hacker News, and top 5 coins from CoinGecko, then generate a clean, styled `daily_briefing.html` report file summarizing all extracted data and test health metrics.