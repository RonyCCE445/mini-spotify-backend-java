# Mini Spotify Backend (Java)

A console-based Spotify-inspired backend application built in Java to practice Object-Oriented Programming (OOP) and Java Collections Framework.

This project was developed as a hands-on learning exercise to understand how real-world applications manage songs, playlists, users, and analytics using data structures such as ArrayList, HashSet, and HashMap.

---

## Features

### Song Management

* Add songs to the music library
* Display all songs
* Search songs by title
* Remove songs by ID

### Playlist Management

* Create playlists
* Add songs to playlists
* Remove songs from playlists
* Display playlist contents
* Calculate total playlist duration

### User Management

* Create users
* Manage user playlists
* Display user information

### Favorite Artists

* Store favorite artists using HashSet
* Automatically prevent duplicate entries

### Song Analytics

* Track song play counts using HashMap
* Play songs by ID
* Determine the most played song in the library

---

## Technologies Used

* Java
* Object-Oriented Programming (OOP)
* ArrayList
* HashSet
* HashMap
* Collections Framework

---

## Project Structure

```text
Song.java
MusicLibrary.java
PlayList.java
User.java
Main.java
```

### Song

Represents a song with:

* Song ID
* Title
* Artist
* Genre
* Duration

### MusicLibrary

Responsible for:

* Storing songs
* Searching songs
* Removing songs
* Tracking play counts
* Finding the most played song

### PlayList

Responsible for:

* Managing playlist songs
* Playlist duration calculations

### User

Responsible for:

* User details
* User playlists
* Favorite artists

---

## Concepts Practiced

### Object-Oriented Programming

* Classes and Objects
* Constructors
* Encapsulation
* Method Overriding
* Static Variables
* Final Variables

### Collections Framework

#### ArrayList

Used for:

* Song storage
* Playlist storage
* Playlist song management

#### HashSet

Used for:

* Favorite artists
* Duplicate prevention

#### HashMap

Used for:

* Song play tracking
* Analytics and statistics

---

## Sample Workflow

1. Create songs
2. Add songs to the library
3. Create playlists
4. Add songs to playlists
5. Create users
6. Add favorite artists
7. Play songs
8. View most played song

---

## Future Enhancements

* Recently Played Songs
* Song Recommendations
* Trending Songs
* Search by Artist
* Search by Genre
* File Handling for Data Persistence
* Exception Handling
* Console Menu Interface
* User-specific Listening Statistics

---

## Learning Goals

This project was built to strengthen understanding of:

* Java Fundamentals
* OOP Design
* Collections Framework
* Data Structure Selection
* Backend Application Design
* Refactoring and Code Reusability

---

## Author

Koustav Chakraborty

B.Tech Computer Science & Engineering

Java | Backend Development | NLP & AI
