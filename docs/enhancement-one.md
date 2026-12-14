---
layout: default
title: "Enhancement One: Software Design"
heading: "Enhancement One: Software Design and Engineering"
subtitle: Refactoring the app into a cleaner structure
---

<div class="card" markdown="1">
### What changed

- Split the large MainActivity into separate screens (login, events, settings).
- Added ViewModels to hold each screen's state and logic.
- Added repositories so screens no longer touch the database directly.
- Moved helpers, such as reminders, into their own files.

<div class="buttons">
  <a class="button" href="{{ site.repo }}/tree/enhancement-one" target="_blank">View branch</a>
</div>
</div>

## Screenshots

<div class="shots wide">
  {% include screenshot.html file="Enhancement One/before.png" caption="Before: one big MainActivity" %}
  {% include screenshot.html file="Enhancement One/after.png" caption="After: split into data, reminders and ui" %}
</div>

<div class="card indent" markdown="1">
### Narrative | Milestone Two

I believe that this artifact would fit well with my ePortfolio because it shows my ability to both refactor the largest file within a repository and create net-new files to house the incoming logic from said refactor. The focus is with the (MainActivity.kt) file and how much smaller it is now. Features like the SMS notifications, create/delete events, etc. are now wrapped within their own files. These improvements make it both readable for future developers and me while also setting the project up for the next two phases of enhancements. Not only this, but with the everchanging world of software development, one package upgrade can take a complete feature down so knowing each function is within its own file can make it easier when debugging. These are just some of the reasons that I selected this build out for the first phase of the enhancements.

I feel as if I hit all the planned course outcomes with this enhancement. The reason I say that is I can already see the difference in the way the code reads. Everything is organized with each functionality reading better than before. I do not believe that there are any updates to the outcome-coverage plans due to this first enhancement not including net-new features the end user would see.

The biggest lesson I learned from the work I did for the first phase of enhancements had to of been that this was not just a copy/paste task; just because most of the work involved was breaking the (MainActivity.kt) file up did not mean that pasting the code into new files would make everything work. I had to import and call different files which created new code while making sure that the application itself both compiled and ran as if nothing changed. The challenge I did not think of were the mental effects of constantly checking that the app performed in the same manner as before. There were times it did not, but I quickly recovered it to ensure a snowball effect did not occur.

</div>
