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

<div class="card indent" markdown="1">
### Narrative | Milestone Four

I believe that this artifact can effectively demonstrate the skills of working with databases that I have learned throughout the SNHU computer science program. I chose this artifact for both this exact reason and because it is built on the last two sets of enhancements. The specific components that were worked on for this involved the inclusion of Room for the database while managing a migration path for users that were on the third version when Room was going to release on the fourth. This created the work of planning for both the “happy” path and the off chance the migration failed. The artifact improved with the inclusion of hashing passwords, data safety in the event a failed upgrade occurred, and general stability.

I would say that I exceeded the outcomes for the third set of enhancements as the changes provided take care of the database work in an effortless and safe manner from the user perspective. The passwords being hashed now provides an additional level of security with the raw credentials never saving in the database. I also improved the user management within the application by ensuring the events saved never leak to another user.

A challenge I learned from involved the enhancement for hashing the user passwords. The biggest challenge within this is that it took time for me to understand what salt is regarding hashing. The process I learned was that the user will “give” a password when signing up that we then encrypt via PBKDF2. To encrypt it with PBKDF2, the app will have to generate salt on user creation. If we failed to do this, basic hashing would still show the same string if multiple users have the same password. Salt will then mix with the encrypted password that will result in a unique string in which we save to the database. When the user signs in again, we will again take their password, encrypt it, add salt to it, and compare that value to what we have saved to the database. Thankfully there is a lot of implementations of this on Stack Overflow but was still a challenge trusting that the values were really hashed.

</div>
