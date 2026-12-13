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
