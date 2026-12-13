---
layout: default
title: "Enhancement Two: Algorithms"
heading: "Enhancement Two: Algorithms and Data Structures"
subtitle: Faster search and an Upcoming/Past switch
---

<div class="card" markdown="1">
### What changed

- Added a HashMap search index, so events are found by word without scanning the whole list.
- Added an Upcoming/Past switch that splits events by date.
- The list moves to the other tab on its own when only that tab has matches.
- Added unit tests for the search index.

<div class="buttons">
  <a class="button" href="{{ site.repo }}/tree/enhancement-two" target="_blank">View branch</a>
</div>
</div>

## Screenshots

<div class="shots">
  {% include screenshot.html file="Enhancement Two/search-future.png" caption="Searching upcoming events" %}
  {% include screenshot.html file="Enhancement Two/search-past.png" caption="Searching past events" %}
</div>

