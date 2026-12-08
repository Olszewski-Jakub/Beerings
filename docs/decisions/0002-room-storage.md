# 0002 Use Room 3 with bundled SQLite

Status — accepted for Phase 1.

Use stable Room 3 for this new shared database. It supports a Kotlin-first KSP workflow and the multiplatform SQLite driver interface. Configure schema export for each compiled target through the Room Gradle plugin. Schema history starts when Phase 2 introduces the first real database. [Room 3 release notes](https://developer.android.com/jetpack/androidx/releases/room3)

Keep cached discovery records and visited-pub snapshots independent. A unique provider-qualified pub key will preserve the first visit timestamp on repeated input, and cache eviction must leave the personal collection intact. Introduce migration tests as soon as multiple schema versions exist. Production migration must preserve visit data.
