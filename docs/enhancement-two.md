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

<div class="card indent" markdown="1">
### Narrative | Milestone Three

I believe that this artifact would fit well within my ePortfolio because it shows my ability to handle the creation/modification of algorithms and data structures through the additions of a HashMap and binary switch. The specific component that uses these new features are with how the events first load and get searched. This second phase of enhancements also includes the net-new addition of a search feature that the user can interact with. This was first created within the “enhancement one” portion but failed to give the user an accurate solution to filter. The UI portion of this work lives within (EventListScreen.kt) while the logic is in (EventSearchIndex.kt). The latter will take the user input and search through a created index with a new index only getting created when the event list is modified. In summary, I believe that the “enhancement two” initiative will both give the user a promising, accurate, and efficient search/filtering feature while showing my skills and abilities in algorithms and data structures.

I feel that I hit all the planned course outcomes for this enhancement. The outline I gave myself when planning was to have this enhancement create a search/filtering feature that the end-user can confidently use that involved a HashMap and binary switch algorithm. Although I created net-new features for this week, I do not believe I have to make updates to the outcome-coverage plans as everything went as expected.

The biggest event that was both the most rewarding in terms of learning and was also a challenge would be the inclusion of a binary switch. The creation of it was surprisingly simple for never having created one before. The real issues started to show when I had to decide what to do for events that did not have a formatted date. Since there was nothing to compare on, I decided to add it within the “Upcoming” tab. The reason I added it in this tab instead of the “Past” tab was to ensure the user still saw the events in case it was still needed.

</div>

