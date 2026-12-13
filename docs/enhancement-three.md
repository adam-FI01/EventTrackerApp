---
layout: default
title: "Enhancement Three: Databases"
heading: "Enhancement Three: Databases"
subtitle: Moving to Room with hashed passwords and a safe upgrade
---

<div class="card" markdown="1">
### What changed

- Moved from a hand-written SQLite helper to Room (database version 3 → 4).
- Passwords are now stored as salted PBKDF2 hashes instead of plain text.
- The upgrade copies all users and events, checks the row counts, and rolls back if anything fails.
- The old tables are kept as a backup.
- Each event now belongs to a user, so each account only sees its own events.
- Database work runs in the background with coroutines.
- Added tests for the upgrade, password hashing, and event ownership.

<div class="buttons">
  <a class="button" href="{{ site.repo }}/tree/enhancement-three" target="_blank">View branch</a>
</div>
</div>

## Screenshots

<div class="shots wide">
  {% include screenshot.html file="Enhancement Three/db-structure.png" caption="New User table stores a hash and salt, old tables kept as a backup" %}
  {% include screenshot.html file="Enhancement Three/unit-tests.png" caption="Database tests passing" full=true %}
</div>
