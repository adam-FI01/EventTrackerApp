package com.example.adamfineeventtrackerapp.data

// Saves and searches events
class EventRepository(
    private val eventDao: EventDao,
    private val now: () -> Long = System::currentTimeMillis
) {

    private var index = EventSearchIndex(emptyList())

    suspend fun loadEvents(username: String) {
        eventDao.claimOldEvents(username)
        index = EventSearchIndex(eventDao.getForUser(username))
    }

    fun search(query: String, upcoming: Boolean): List<EventListItem> =
        index.search(query, upcoming, now())

    // null if it didn't save
    suspend fun addEvent(username: String, name: String, date: String, time: String, location: String): Int? {
        val newId = eventDao.insert(Event(eventName = name, eventDate = date, eventTime = time, eventLocation = location, username = username))
        loadEvents(username)
        return if (newId == -1L) null else newId.toInt()
    }

    suspend fun updateEvent(username: String, id: Int, name: String, date: String, time: String, location: String) {
        eventDao.update(Event(id, name, date, time, location, username))
        loadEvents(username)
    }

    suspend fun deleteEvent(username: String, id: Int) {
        eventDao.delete(id)
        loadEvents(username)
    }
}
