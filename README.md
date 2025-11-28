# My Personal Project

## A subtitle

A *bulleted* list:
- item 1
- item 2
- item 3

An example of text with **bold** and *italic* fonts.  

I'm thinking of creating a project that allows the user to create music playlists! You'll be able to add or delete songs,
search songs up by artist or song name, check how many songs are in a playlist, check how long (time) the playlist is,
and view your playlists. Songs will have attributes such as name, artist, genre and time. 
This project is meant for people who are music lovers and want an easy way to sort/organize songs into playlists. 
This can also apply to casual listeners who simply want to create playlists for their favorite songs, moods, activities,
and so on. 
I chose this as my term project because music is a personal interest of mine. I love listening to it, finding new artists and songs, 
attending concerts, and also sharing my taste in music with people. I also love organzing, something I do quite often on my own time,
so creating a playlist simulator combines what I enjoy!

## User Stories 

- As a user, I want to be able to add a song to my playlist and specify the name, artist, genre, and time.
- As a user, I want to be able to view my list of songs in my playlist
- As a user, I want to be able to search for songs in my playlist by artist or name
- As a user, I want to be able to view the duration of my playlist
- As a user, I want to be able to save my playlist to file (if I choose to)
- As a user, I want to be able to load my saved playlist from file (if I choose to)


Thu Nov 27 16:47:24 PST 2025
Playlist Playlist 1 created
Thu Nov 27 16:47:37 PST 2025
Song Song1 added to playlist
Thu Nov 27 16:47:59 PST 2025
Song Song2 added to playlist
Thu Nov 27 16:48:19 PST 2025
Song Song3 added to playlist
Thu Nov 27 16:48:26 PST 2025
Song Song3 removed from playlist
PS C:\Users\emmac\OneDrive - UBC\UBC\Software Construction\ProjectStarter>

Phase 4: Task 3

If I had extra time to refactor my project code, I would work on maybe the relationship between my Playlist and Song classes.
Currently, my classes reference eachother directly which increases coupling. To avoid making the relationship more complex, a better design might be creating some superclass responsible for handling changes to songs and playlists. This would make it easier to modify and 
test my project in the future. 
