# RAINSTAR — Celebrity Gallery App

A native Android app for browsing and rating celebrities, built by **rain**.

Developed as part of a 4th-year project in Cyber-Defence Engineering & Telecommunications Systems (GCDSTE) at ENSA Marrakech — demonstrating clean Android architecture and smooth UI interactions.

---

## Features

**Splash screen** — A 3-second animated intro combining rotation, scale, and fade effects before landing on the gallery.

**Celebrity gallery** — A `RecyclerView` + `ViewHolder` pattern for memory-efficient, smooth scrolling through a list of stars.

**Card-based design** — Each celebrity is displayed in a `CardView` with a circular avatar (via `CircleImageView`) and a star rating bar.

**Live search** — A `SearchView` in the action bar filters the list in real time as you type.

**Edit ratings** — Tap any card to open a custom `AlertDialog` popup and update that celebrity's rating on the spot.

**Share** — One-tap sharing via `ShareCompat` to send the app to friends on any platform (WhatsApp, Gmail, etc.).

---

## Architecture

The app follows an **MVC** structure with strict layer separation:

| Layer | Role |
|---|---|
| `beans` | `Celebrity` data model |
| `dao` | Generic `IDataAccess<T>` interface abstracting CRUD operations |
| `service` | `CelebrityService` — Singleton managing in-memory data |
| `adapter` | `CelebrityAdapter` — binds data to views, implements `Filterable` |
| `ui` | Activity classes handling lifecycle and user events |

---

## Tech Stack

- **Glide** — async remote image loading with caching
- **CircleImageView** — circular avatar rendering
- **AndroidX RecyclerView / CardView** — modern list UI
- **AppCompat & Material** — Material Design guidelines & backward compatibility

---

## Screenshots

<img width="574" height="623" alt="App screenshot 1" src="https://github.com/user-attachments/assets/bc1bd5de-969c-4618-b1fd-770da3698484" />
<img width="606" height="832" alt="App screenshot 2" src="https://github.com/user-attachments/assets/30c76595-92d2-4729-9642-ed9e65bfea2d" />

https://github.com/user-attachments/assets/a5f0cf3e-2d7a-427d-ae83-a27fd0b839a7

---

> Built for learning purposes — practising complex list management, in-memory data patterns, and animation under Android.
