# RAINSTAR — Celebrity Gallery App

A native Android app for browsing and rating celebrities, built by rain.
Developed as part of a 4th-year project in Cyber-Defence Engineering & Telecommunications Systems (GCDSTE) at ENSA Marrakech.

## Features

**Splash screen** — 3-second animated intro (rotation + scale + fade) before landing on the gallery.

**Celebrity gallery** — `RecyclerView` + `ViewHolder` for memory-efficient, smooth scrolling.

**Card-based design** — Each celebrity shown in a `CardView` with a circular avatar (`CircleImageView`) and a star rating bar.

**Live search** — `SearchView` in the action bar filters the list in real time as you type.

**Edit ratings** — Tap any card to open a custom `AlertDialog` and update that celebrity's rating on the spot.

**Share** — One-tap sharing via `ShareCompat` to any platform (WhatsApp, Gmail, etc.).

## Architecture

MVC with strict layer separation:

| Layer | Role |
|---|---|
| `beans` | `Celebrity` data model |
| `dao` | Generic `IDataAccess<T>` interface for CRUD abstraction |
| `service` | `CelebrityService` — Singleton managing in-memory data |
| `adapter` | `CelebrityAdapter` — binds data to views, implements `Filterable` |
| `ui` | Activities handling lifecycle and user events |

## Tech stack

- **Glide** — async image loading with caching
- **CircleImageView** — circular avatar rendering
- **AndroidX RecyclerView / CardView** — modern list UI
- **AppCompat & Material Design** — backward compatibility + Material guidelines

## Getting started

```bash
git clone https://github.com/rain/RAINSTAR.git
```

Open in Android Studio, let Gradle sync, then hit **Run** (Shift + F10).

---

Made by rain — Mobile Development, ENSA Marrakech 2026
