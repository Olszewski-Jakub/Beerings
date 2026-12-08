# Pub discovery

Phase 1 configures an HTTPS client. The app has no configured discovery endpoint, requests no location permission, and sends no coordinates. Phase 2 defines the provider contract and supplies a deterministic fake for development and tests.

Live discovery is a later phase. Evaluate OpenStreetMap via Overpass behind the shared provider contract. Map provider records to domain pubs using provider-qualified identifiers. Record source attribution and freshness, coordinates, names, categories, opening hours and addresses when present.

Before enabling a live endpoint, verify its HTTPS access and usage limits, document its operator and location disclosure in the app, and display the required OpenStreetMap attribution. A live search sends the search coordinates and radius to the configured endpoint. Do not send visited records or enable request URL, body, header or exception logging.

Throttle discovery independently of heading, refresh on meaningful movement, and bring recently cached results forward when a request fails. Cache freshness and opening status are distinct. Evaluate hours in the venue's local time zone, including overnight periods and daylight-saving transitions. Missing or unsupported hours yield `UNKNOWN`. Only `OPEN` pubs qualify as compass targets.

See [OSM attribution guidance](https://www.openstreetmap.org/copyright) and [Overpass public instance usage guidance](https://dev.overpass-api.de/overpass-doc/en/preface/commons.html).
