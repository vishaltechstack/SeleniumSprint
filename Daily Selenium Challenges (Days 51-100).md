# 50 More Daily Selenium Automation Challenges (Days 51–100: Real-World Websites)

Welcome to Part 2 of your Selenium WebDriver journey! These 50 challenges (Days 51 to 100) move away from sandbox test sites and use **real, everyday websites** across e-commerce, travel, media, finance, and productivity platforms. 

> **Pro Tip for Real-World Sites:** Live websites frequently update their UI, load dynamic ads, or show cookie banners. Use resilient CSS Selectors/XPath (avoiding auto-generated dynamic IDs) and always rely on Explicit Waits!

---

## Phase 1: Basic Real-World Interactions (Days 51–65)

### Day 51: Wikipedia Article Search & Heading Verification
* **Problem:** Open Wikipedia, search for `"Selenium (software)"`, and verify that the main article heading matches your search query.
* **URL:** `https://www.wikipedia.org/`
* **How to do it:**
  1. Locate the main search input box (`#searchInput`).
  2. Type `"Selenium (software)"` and submit the form (either click the search button or send `Keys.ENTER`).
  3. Wait for the article page to load and assert that the `<h1>` heading (`#firstHeading`) equals `"Selenium (software)"`.

### Day 52: DuckDuckGo Search & First Result Extraction
* **Problem:** Perform a privacy-focused web search on DuckDuckGo and print the title and URL of the top organic search result.
* **URL:** `https://duckduckgo.com/`
* **How to do it:**
  1. Locate the search bar (`input[name='q']`), enter `"WebDriver architecture"`, and press `Keys.ENTER`.
  2. Wait for the search results container to become visible.
  3. Locate the first organic result link (`article h2 a`) and print its text and `href` attribute.

### Day 53: Amazon Product Search & Result Count
* **Problem:** Search for `"Wireless Mechanical Keyboard"` on Amazon and extract the search summary banner text (e.g., `"1-16 of over 2,000 results"`).
* **URL:** `https://www.amazon.in/`
* **How to do it:**
  1. Locate the top search bar (`#twotabsearchtextbox`), type `"Wireless Mechanical Keyboard"`, and click the search icon (`#nav-search-submit-button`).
  2. Wait for the results toolbar to load.
  3. Locate the result count `<span>` element at the top left and print its text.

### Day 54: Flipkart Category Navigation via Hover/Click
* **Problem:** Close any initial login popup on Flipkart, navigate to the `"Mobiles"` or `"Electronics"` section, and verify the page title updates accordingly.
* **URL:** `https://www.flipkart.com/`
* **How to do it:**
  1. Check if a login modal appears; if present, locate the `✕` close button and click it.
  2. Locate the `"Mobiles"` category link/image in the top navigation bar and click it.
  3. Wait for the URL to contain `"mobile"` and print the new page title.

### Day 55: IMDb Top 250 Movies Extraction
* **Problem:** Navigate to IMDb's Top 250 Movies chart and print the titles and release years of the top 10 rated movies.
* **URL:** `https://www.imdb.com/chart/top/`
* **How to do it:**
  1. Wait for the movie list items (`ul.ipc-metadata-list li`) to load on the page.
  2. Loop through the first 10 list items.
  3. Inside each item, extract the movie title (`h3.ipc-title__text`) and the metadata span containing the release year.

### Day 56: GitHub Public Repository Search & Star Count
* **Problem:** Open the official SeleniumHQ GitHub repository page and extract the live count of Stars and Forks.
* **URL:** `https://github.com/SeleniumHQ/selenium`
* **How to do it:**
  1. Navigate directly to the repository URL.
  2. Locate the Star counter element (`#repo-stars-counter-star`) and Fork counter element (`#repo-network-counter`).
  3. Print both values to the console and assert they are not empty.

### Day 57: BBC News Top Headline Scraper
* **Problem:** Visit BBC News and extract the main lead headline text along with the top 5 news headlines on the homepage.
* **URL:** `https://www.bbc.com/news`
* **How to do it:**
  1. Wait for the homepage articles to render (dismiss any cookie/consent banner if prompted).
  2. Find all headline elements (`h2[data-testid='card-headline']`).
  3. Loop through the first 5 elements and print their text.

### Day 58: Stack Overflow Tag Filtering
* **Problem:** Go to Stack Overflow's Questions page, filter questions by the `[selenium-webdriver]` tag, and verify the page header updates.
* **URL:** `https://stackoverflow.com/questions`
* **How to do it:**
  1. Dismiss the cookie consent banner if visible.
  2. Click the `"Filter"` button or use the top search bar to search `[selenium-webdriver]`.
  3. Wait for the tagged questions list to appear and assert that the `<h1>` header reflects the selected tag.

### Day 59: Craigslist Location & Keyword Search
* **Problem:** Search for `"bicycle"` on Craigslist under the `"for sale"` section and verify that every displayed listing card contains a price tag.
* **URL:** `https://newyork.craigslist.org/`
* **How to do it:**
  1. Locate the search input box on the homepage, type `"bicycle"`, and press Enter.
  2. Wait for the gallery/list view results to load.
  3. Fetch the first 10 result cards and check if each card displays a `.priceinfo` element.

### Day 60: MDN Web Docs Search & Navigation
* **Problem:** Search MDN Web Docs for `"CSS Grid"` and click the first documentation result to verify the reference guide loads.
* **URL:** `https://developer.mozilla.org/`
* **How to do it:**
  1. Locate the search input (`#hp-search-input` or top nav search), type `"CSS Grid"`, and press Enter.
  2. Wait for the search results page to load.
  3. Click the first result link and assert that the article `<h1>` contains `"CSS grid layout"`.

### Day 61: ESPN Cricinfo / Sports Live Scoreboard Check
* **Problem:** Open ESPN Cricinfo's live scores page and print the teams and current match status of the first featured match card.
* **URL:** `https://www.espncricinfo.com/live-cricket-score`
* **How to do it:**
  1. Wait for the match cards container to load (handle any notification prompt if shown).
  2. Locate the first match card block.
  3. Extract the team names and the match status/summary text below them.

### Day 62: Goodreads Book Search & Rating Check
* **Problem:** Search for `"Clean Code"` on Goodreads and extract the average star rating of the book on its details page.
* **URL:** `https://www.goodreads.com/`
* **How to do it:**
  1. Enter `"Clean Code"` in the search bar and submit.
  2. Close any sign-up modal overlay if it pops up.
  3. Click the first book title (`Clean Code: A Handbook of Agile Software Craftsmanship`) and extract the rating score (`div.RatingStatistics__rating`).

### Day 63: Yahoo Finance Stock Ticker Lookup
* **Problem:** Look up Apple Inc. (`AAPL`) on Yahoo Finance and extract its live market price and daily percentage change.
* **URL:** `https://finance.yahoo.com/quote/AAPL/`
* **How to do it:**
  1. Navigate to the quote URL (accept cookie terms if redirected to a consent page).
  2. Wait for the live price header (`fin-streamer[data-field='regularMarketPrice']`) to render.
  3. Extract and print both the price and the price change percentage.

### Day 64: YouTube Video Search & Duration Extraction
* **Problem:** Search YouTube for `"Selenium 4 Tutorial"` and print the title and channel name of the first 3 non-ad video results.
* **URL:** `https://www.youtube.com/`
* **How to do it:**
  1. Locate the YouTube search input (`input[name='search_query']`), type `"Selenium 4 Tutorial"`, and press Enter.
  2. Wait for `ytd-video-renderer` elements to load.
  3. Loop through the first 3 `ytd-video-renderer` cards and print `#video-title` and `#channel-name`.

### Day 65: OpenStreetMap Location Search & Coordinates Check
* **Problem:** Search for `"Taj Mahal, Agra"` on OpenStreetMap and verify that the map sidebar displays the address details.
* **URL:** `https://www.openstreetmap.org/`
* **How to do it:**
  1. Locate the search input (`#query`), type `"Taj Mahal, Agra"`, and click `"Go"`.
  2. Wait for the left sidebar search results (`#sidebar_content ul li`) to appear.
  3. Click the first result and verify that the location details panel opens.

---

## Phase 2: Intermediate Real-World Workflows (Days 66–85)

### Day 66: MakeMyTrip / EaseMyTrip Flight Search Form
* **Problem:** Fill out a one-way flight search from `New Delhi (DEL)` to `Mumbai (BOM)` for a future date and verify the search results page loads.
* **URL:** `https://www.easemytrip.com/`
* **How to do it:**
  1. Click the `"From"` input box, type `"Delhi"`, and select `New Delhi (DEL)` from the auto-suggest dropdown.
  2. Click the `"To"` input box, type `"Mumbai"`, and select `Mumbai (BOM)`.
  3. Open the departure calendar, select any date in the next month, and click `"Search"`.

### Day 67: Booking.com Hotel Search with Guest Counter
* **Problem:** Search for hotels in `"Goa"` for 2 adults and 1 child, and verify the property search results list displays.
* **URL:** `https://www.booking.com/`
* **How to do it:**
  1. Dismiss any sign-in popup if displayed.
  2. Enter `"Goa"` in the destination input (`input[name='ss']`) and select the top suggestion.
  3. Open the check-in/out calendar to pick two dates, open the guests menu to add 1 child (select child age), and click `"Search"`.

### Day 68: Amazon Product Filtering (Brand & Price Range)
* **Problem:** Search for `"Smartwatch"` on Amazon, apply a brand filter checkbox on the left sidebar, and verify all displayed products update.
* **URL:** `https://www.amazon.in/`
* **How to do it:**
  1. Search for `"Smartwatch"`.
  2. Scroll down the left sidebar (`#s-refinements`) to the `"Brands"` section and click the first brand checkbox (e.g., Noise, boAt, or Samsung).
  3. Wait for the page to reload/refresh and assert that the URL or active filter tag reflects the chosen brand.

### Day 69: Flipkart Product Price Comparison (Add to Compare)
* **Problem:** Search for `"iPhone 15"` on Flipkart, check the `"Add to Compare"` checkbox on the first two products, and open the comparison table.
* **URL:** `https://www.flipkart.com/`
* **How to do it:**
  1. Search for `"iPhone 15"`.
  2. Locate the `"Add to Compare"` checkboxes on the first two product cards and click both.
  3. Click the floating `"COMPARE"` button at the bottom right and verify the side-by-side specification table loads.

### Day 70: Wikipedia Language Switcher & Multi-Tab Handling
* **Problem:** Open a Wikipedia article in English, switch the article language to Spanish (`Español`) or Hindi (`हिन्दी`), and verify the heading changes.
* **URL:** `https://en.wikipedia.org/wiki/India`
* **How to do it:**
  1. Locate the language switcher dropdown button (`#p-lang-btn-checkbox`) at the top right of the article.
  2. Click it to open the languages popup, search for `"Hindi"` or `"Spanish"`, and click the language link.
  3. Wait for the subdomain to change (e.g., `hi.wikipedia.org` or `es.wikipedia.org`) and print the translated `<h1>` title.

### Day 71: Google Translate Real-Time Translation Verification
* **Problem:** Enter an English paragraph into Google Translate, select `"French"` as the target language, and verify the translated output appears dynamically without a page reload.
* **URL:** `https://translate.google.com/`
* **How to do it:**
  1. Locate the source `<textarea>` (`textarea[aria-label='Source text']`) and type `"Automation testing saves time and improves software quality."`.
  2. Click the target language dropdown arrow and select `"French"`.
  3. Use `WebDriverWait` to wait for the output span (`span[jsname='W297wb']`) to populate and print the French text.

### Day 72: XE Currency Converter Live Calculation
* **Problem:** Convert `100 USD` to `INR` (or `EUR`) on XE.com and extract the live converted amount.
* **URL:** `https://www.xe.com/currencyconverter/`
* **How to do it:**
  1. Locate the Amount input field, clear it, and enter `"100"`.
  2. Ensure `"From"` is set to USD and change `"To"` to INR using the custom searchable dropdowns.
  3. Click `"Convert"` (if required) and extract the large converted result text.

### Day 73: Weather.com / AccuWeather City Forecast Search
* **Problem:** Search for `"London, UK"` on Weather.com and extract today's current temperature and weather condition (e.g., Cloudy/Rain).
* **URL:** `https://weather.com/`
* **How to do it:**
  1. Accept privacy/cookie banner if shown.
  2. Locate the top search input (`#LocationSearch_input`), type `"London"`, and wait for the dropdown suggestions.
  3. Click `"London, United Kingdom"` and extract the current temperature (`span[data-testid='TemperatureValue']`).

### Day 74: LinkedIn Public Job Search (No Login Required)
* **Problem:** Open LinkedIn's public job search portal, search for `"QA Automation Engineer"` in `"Bengaluru"` (or `"United States"`), and print the first 5 job titles and company names.
* **URL:** `https://www.linkedin.com/jobs/search`
* **How to do it:**
  1. Dismiss any sign-in modal if it appears.
  2. Clear and fill the job title input (`input[name='keywords']`) and location input (`input[name='location']`), then press Enter.
  3. Loop through the first 5 job cards (`ul.jobs-search__results-list li`) and print `.base-search-card__title` and `.base-search-card__subtitle`.

### Day 75: Airbnb Custom Date & Filter Modal Interaction
* **Problem:** Search for stays in `"Paris"` on Airbnb, open the `"Filters"` modal dialog, set a maximum price, and apply the filter.
* **URL:** `https://www.airbnb.com/`
* **How to do it:**
  1. Click the `"Where"` search field, type `"Paris"`, and click Search.
  2. Click the `"Filters"` button (`button[data-testid='category-bar-filter-button']`) to open the modal.
  3. Locate the max price input (`#price_filter_max`), clear it, type `"200"`, and click the `"Show places"` button inside the modal.

### Day 76: Spotify Web Player Public Playlist Track Scraper
* **Problem:** Open Spotify's public `"Top 50 - Global"` playlist page in the browser (without logging in) and extract the names of the top 10 songs.
* **URL:** `https://open.spotify.com/playlist/37i9dQZEVXbMDoHDwVN2tF`
* **How to do it:**
  1. Wait for the tracklist rows (`div[data-testid='tracklist-row']`) to render.
  2. Loop through the first 10 rows.
  3. Extract the song title link inside each row and print them in order.

### Day 77: Medium / Dev.to Tag Filtering & Article Reading Time
* **Problem:** Go to DEV Community (`dev.to`), search for `"selenium"`, filter by `"Top"`, and print the titles and reading times of the top 5 articles.
* **URL:** `https://dev.to/`
* **How to do it:**
  1. Locate the search bar (`input[name='q']`), type `"selenium"`, and press Enter.
  2. Click the `"Top"` filter tab on the search results page.
  3. Loop through the first 5 `.crayons-story` cards and extract the `<h2>` title and `.crayons-story__tertiary` reading time.

### Day 78: Hacker News Multi-Page Pagination Traversal
* **Problem:** Navigate through Pages 1, 2, and 3 of Hacker News by clicking the `"More"` link at the bottom, printing the #1 ranked story on each page.
* **URL:** `https://news.ycombinator.com/`
* **How to do it:**
  1. Extract the text of the first `.titleline > a` element on Page 1.
  2. Scroll to the bottom and click the `"More"` link (`a.morelink`).
  3. Repeat the extraction for Page 2 and Page 3, verifying the URL changes to `?p=2` and `?p=3`.

### Day 79: Reddit Subreddit Post Extraction & Sorting
* **Problem:** Visit `r/selenium` on Old/New Reddit, switch the post sorting order from `"Hot"` to `"Top"`, and print the titles of the top 5 posts.
* **URL:** `https://www.reddit.com/r/selenium/`
* **How to do it:**
  1. Navigate to the subreddit URL.
  2. Locate the sort dropdown (`Hot` / `Best`) and select `Top`.
  3. Wait for the feed to update and extract the titles of the first 5 post containers (`shreddit-post` or `article`).

### Day 80: Amazon Add to Cart & Cart Subtotal Verification
* **Problem:** Open an Amazon product page, select a size/color variant (if available), click `"Add to Cart"`, open the cart page, and verify the item appears with quantity `1`.
* **URL:** `https://www.amazon.in/`
* **How to do it:**
  1. Search for `"USB-C Cable"`, click the first non-sponsored product result.
  2. If it opens in a new browser tab, switch to the new window handle!
  3. Click `#add-to-cart-button`, navigate to the cart (`#nav-cart`), and assert the item title is present.

### Day 81: Coursera Course Search & Syllabus Accordion Expansion
* **Problem:** Search Coursera for `"Software Testing"`, open a course details page, and expand all collapsed syllabus module accordions.
* **URL:** `https://www.coursera.org/`
* **How to do it:**
  1. Type `"Software Testing"` in the search bar and press Enter.
  2. Click the first course card to open the course landing page.
  3. Scroll to the Syllabus section, find all `"Show more"` or accordion toggle buttons, click them, and verify hidden module descriptions become visible.

### Day 82: Trello Public Board Column & Card Extraction
* **Problem:** Open a public Trello board (e.g., Trello's official Public Roadmap), count the number of lists/columns, and print all card titles under the first column.
* **URL:** `https://trello.com/b/nC8QJJoZ/trello-development-roadmap`
* **How to do it:**
  1. Wait for the board lists (`div[data-testid='list']`) to render horizontally.
  2. Print the total number of columns found on the board.
  3. Locate all card links (`a[data-testid='card-name']`) inside the first column and print their text.

### Day 83: CodePen Live Editor iFrame Interaction
* **Problem:** Open a public Pen on CodePen, switch into the live preview `<iframe>`, and verify that the rendered HTML/CSS output elements exist inside the frame.
* **URL:** `https://codepen.io/trending`
* **How to do it:**
  1. Click any trending Pen card on the homepage to open the editor/details view.
  2. Wait for the result iframe (`iframe#result`) to load and switch focus into it (`driver.switchTo().frame("result")`).
  3. Verify that `<body>` inside the iframe is non-empty and switch back to `defaultContent()`.

### Day 84: Zomato / Swiggy Restaurant Search & Menu Filtering
* **Problem:** Open Zomato, select a city (e.g., `Bengaluru` or `Delhi NCR`), search for `"Biryani"`, and apply the `"Rating: 4.0+"` filter chip.
* **URL:** `https://www.zomato.com/`
* **How to do it:**
  1. Locate the location selector input, type `"Bengaluru"`, and pick the first location suggestion.
  2. Type `"Biryani"` into the restaurant/dish search bar and select the dish option.
  3. Click the `"Rating: 4.0+"` filter button and verify the displayed restaurant cards update.

### Day 85: IKEA Furniture Search & Store Availability Drawer
* **Problem:** Search IKEA for `"Desk"`, open a product page, and open the `"Check in-store stock"` side drawer to search for a local store.
* **URL:** `https://www.ikea.com/in/en/`
* **How to do it:**
  1. Accept cookies if prompted, type `"Desk"` in the search bar (`input[type='search']`), and press Enter.
  2. Click the first product card.
  3. Click the store availability button to open the slide-over drawer and verify the store list renders inside the drawer.

---

## Phase 3: Advanced Real-World Automation & Edge Cases (Days 86–100)

### Day 86: Handling Nested Shadow DOM on Polymer / Web Component Sites (YouTube / Reddit)
* **Problem:** Interact with elements encapsulated inside Shadow DOM trees on modern web apps like Reddit (`shreddit-app`) or Chrome Downloads (`chrome://downloads`).
* **URL:** `https://www.reddit.com/`
* **How to do it:**
  1. Inspect elements on Reddit's modern UI to identify custom tags with `#shadow-root (open)` (such as `shreddit-app` or `faceplate-search-input`).
  2. Locate the shadow host element using CSS Selectors and call `.getShadowRoot()`.
  3. Query elements inside the shadow root using CSS Selectors (since XPath does not work inside shadow trees).

### Day 87: Infinite Scroll Product Loading on E-Commerce / Media Sites
* **Problem:** Scroll dynamically on Pinterest's public explore feed or Unsplash until at least 30 distinct high-resolution images are loaded into the DOM.
* **URL:** `https://unsplash.com/`
* **How to do it:**
  1. Locate all `figure img` elements currently loaded.
  2. Use a `while` loop that executes `window.scrollBy(0, 1200)` via `JavascriptExecutor` and waits briefly for lazy-loaded images to attach.
  3. Break the loop once the count of unique `src` URLs exceeds 30.

### Day 88: TradingView / Yahoo Finance Interactive SVG Chart Hover
* **Problem:** Hover across different points on an interactive stock chart (SVG/Canvas) on Yahoo Finance to read dynamic historical price tooltips.
* **URL:** `https://finance.yahoo.com/quote/MSFT/`
* **How to do it:**
  1. Locate the interactive chart container element (`div[data-testid='chart-container']` or canvas element).
  2. Use `Actions` with `moveToElement(chartElement, xOffset, yOffset)` to move the cursor across multiple X-coordinates along the chart.
  3. Capture and print the dynamically changing tooltip/legend price readout at each coordinate.

### Day 89: Intercepting Live Search Autocomplete APIs via Chrome DevTools (CDP)
* **Problem:** Attach a Selenium 4 `DevTools` network listener before typing into Wikipedia's search bar, and capture the JSON response from Wikipedia's `opensearch` XHR API.
* **URL:** `https://www.wikipedia.org/`
* **How to do it:**
  1. Initialize `DevTools` and enable `Network.enable`.
  2. Add a listener on `Network.responseReceived` filtering for URLs containing `"api.php"` or `"opensearch"`.
  3. Type `"Automation"` into `#searchInput` and print the captured API endpoint URL and HTTP `200` status code.

### Day 90: Spoofing GPS Geolocation on Google Maps / OpenStreetMap
* **Problem:** Override browser geolocation via Chrome DevTools Protocol (`Emulation.setGeolocationOverride`) to `Times Square, New York (40.7580, -73.9855)` and click `"Show My Location"` on OpenStreetMap.
* **URL:** `https://www.openstreetmap.org/`
* **How to do it:**
  1. Grant geolocation permission via `Browser.grantPermissions` and set coordinates to `40.7580`, `-73.9855` using `executeCdpCommand`.
  2. Click the `"Show My Location"` control icon on the right side of the map.
  3. Assert that the browser URL hash updates to reflect coordinates near `40.7580/-73.9855`.

### Day 91: Testing Responsive Mobile Viewports on Live News Portals
* **Problem:** Emulate an `iPhone 14 Pro` (`393 x 852`) using Chrome DevTools (`Emulation.setDeviceMetricsOverride`) on BBC News and verify the desktop nav collapses into a mobile hamburger menu.
* **URL:** `https://www.bbc.com/`
* **How to do it:**
  1. Use CDP `Emulation.setDeviceMetricsOverride` (or `ChromeOptions` mobile emulation) to set width `393`, height `852`, deviceScaleFactor `3`, and `mobile: true`.
  2. Load BBC News and assert that the mobile hamburger menu button is displayed while desktop top-level links are hidden.

### Day 92: Automating Complex Multi-Filter E-Commerce URL State & Back Button
* **Problem:** Apply 3 sequential filters (Category, Price Range, Customer Rating) on Amazon, click Browser Back twice, and verify the UI state matches the exact filter history.
* **URL:** `https://www.amazon.in/`
* **How to do it:**
  1. Search for `"Headphones"`.
  2. Click a `"4 Stars & Up"` rating filter, then click a price range filter, waiting for the page to update after each.
  3. Call `driver.navigate().back()` once and verify the price filter is unselected while the 4-star filter remains active.

### Day 93: Detecting Broken Images & Broken Links on a Live Blog Page
* **Problem:** Crawl all `<img>` tags and `<a>` links on a live W3C or Mozilla documentation page, verifying that all images have `naturalWidth > 0` and all internal links return HTTP `< 400`.
* **URL:** `https://www.w3.org/WAI/standards-guidelines/wcag/`
* **How to do it:**
  1. Collect all `<img>` elements and check their `naturalWidth` DOM property.
  2. Collect all `<a>` tags starting with `https://www.w3.org/`, send parallel HTTP `HEAD` requests, and log any URL that fails with `404` or `500`.

### Day 94: Handling Browser Notification Popups & Cookie Consent Managers
* **Problem:** Configure browser profile preferences to block native push notification popups while programmatically accepting a GDPR cookie banner on a European news site (e.g., The Guardian).
* **URL:** `https://www.theguardian.com/international`
* **How to do it:**
  1. Pass `profile.default_content_setting_values.notifications: 2` in `ChromeOptions` to block native prompts.
  2. Navigate to The Guardian, check if the consent iframe (`iframe[id^='sp_message_iframe']`) appears, switch into it, and click `"Yes, I'm happy"`.

### Day 95: Extracting Structured Data from Multi-Page Financial/Sports Tables
* **Problem:** Scrape the Premier League or ICC Cricket rankings table on ESPN/BBC, convert all rows into a structured list of objects/maps, and find the team with the highest net run rate or goal difference.
* **URL:** `https://www.bbc.com/sport/football/premier-league/table`
* **How to do it:**
  1. Locate the standings `<table>` and iterate through all `<tbody> tr` rows.
  2. Extract Team Name, Played, Won, Drawn, Lost, Goal Difference, and Points for each row.
  3. Programmatically verify that the table rows are sorted in descending order by Points.

### Day 96: Automating Keyboard-Driven Web Apps (DuckDuckGo / GitHub Shortcuts)
* **Problem:** Navigate GitHub using only keyboard shortcuts (`/` to focus search, `g` then `i` to open Issues) without clicking any mouse buttons.
* **URL:** `https://github.com/SeleniumHQ/selenium`
* **How to do it:**
  1. Focus the page `<body>` and send `"/"` via `Actions` to verify the GitHub search modal opens.
  2. Press `Keys.ESCAPE` to close it, then send `"g"` followed by `"i"` to navigate directly to the Issues tab.

### Day 97: Handling Dynamic Canvas/WebGL Maps (Zoom & Pan Gestures)
* **Problem:** Use Selenium `Actions` (`clickAndHold`, `moveByOffset`, `release`) to pan across an interactive map on OpenStreetMap and click the `+` zoom button 3 times.
* **URL:** `https://www.openstreetmap.org/`
* **How to do it:**
  1. Locate the map viewport container (`#map`).
  2. Perform `actions.moveToElement(map).clickAndHold().moveByOffset(150, 100).release().perform()` to drag the map.
  3. Click the zoom-in button (`a.leaflet-control-zoom-in`) 3 times and assert the zoom level in the URL hash increases by 3.

### Day 98: Testing Slow 3G Throttling & Skeleton Loader States on E-Commerce
* **Problem:** Throttle network bandwidth to 3G speeds via CDP (`Network.emulateNetworkConditions`) on Flipkart/Amazon and assert that placeholder skeleton loaders appear before real product images load.
* **URL:** `https://www.flipkart.com/`
* **How to do it:**
  1. Enable CDP Network throttling with `downloadThroughput: 40000` bytes/sec and `latency: 400` ms.
  2. Navigate to the URL and immediately check for placeholder/shimmer elements before full page load completes.

### Day 99: Cross-Domain SSO / OAuth Redirect Flow Verification
* **Problem:** Click `"Sign in with GitHub"` on a developer tool site (like Stack Overflow or CodePen) and verify that the browser safely redirects to `github.com/login` with valid `client_id` query parameters.
* **URL:** `https://stackoverflow.com/users/login`
* **How to do it:**
  1. Click the `"Log in with GitHub"` button (`button[data-provider='github']`).
  2. Wait for the browser URL to change domains to `https://github.com/login`.
  3. Parse the URL query parameters and assert that `client_id` and `redirect_uri` are present.

### Day 100: Real-World E-Commerce Price Tracker Framework (Capstone)
* **Problem:** Build a Page Object Model (POM) price-monitoring suite that checks the live price of the same product across **two different real-world websites** (e.g., Amazon vs. Flipkart), compares them, captures a screenshot of the cheaper listing, and outputs a summary report.
* **URLs:** `https://www.amazon.in/` & `https://www.flipkart.com/`
* **How to do it:**
  1. Create separate Page Objects (`AmazonSearchPage`, `FlipkartSearchPage`) that encapsulate search input, dynamic locator waits, and price string parsing (stripping currency symbols `₹` and commas `,` into numeric `double`/`float` values).
  2. Search for the exact same product model (e.g., `"Apple AirPods Pro (2nd Generation)"`) on both sites.
  3. Compare the numeric prices, capture an element screenshot of the winning product card, and print which store offers the better deal.