------------------------------------------------------------------------------------------------------------------------------------------------------
                                                             Notes App with Search
------------------------------------------------------------------------------------------------------------------------------------------------------
A lightweight Notes Application built using Java Spring Boot, HTML, CSS, and JavaScript. This application allows users to create, view, search, update 
and delete notes with a simple and clean user interface.

##Features:
•	Create new notes.
•	View all notes.
•	Search notes by title or body and Case-insensitive search.
•	Update notes.
•	Delete notes.
•	Responsive and clean UI.
•	In-memory storage using ArrayList.
•	REST API based backend.

##Technologies Used:
1.	Backend    : Java, Spring Boot, REST APIs
2.	Frontend    : HTML, CSS, JavaScript
3.	Tools          : Eclipse IDE, Maven

##Functionalities:
1.	Create Notes   : Users can create notes by entering Title and Description/Body.
2.	View Notes     : All notes are displayed dynamically on the homepage.
3.	Search Notes   : Users can search notes using keywords. Matches substrings, 
                     is case-insensitive, Searches both title and body.
4.	Update Notes   : Users can update existing notes using the Update API.
5.	Delete Notes   : Users can delete notes instantly.

##API Endpoints:
      1.Add Note => Post  : http://localhost:8080/notes
                    Request Body  :  json
                                                         {
                                                         "title": "HTML",
                                                        "body": "Hypertext markup language concepts"
                                                         }
      2. Get All Notes => Get : http://localhost:8080/notes
      3. Search Notes => Get  : http://localhost:8080/notes/search?keyword=html
                                      RequestParams  :  Key-keyword  && value: html
      4.Delete Note =>   Delete : http://localhost:8080/notes/{id}
                                      PathVariable : {id}
      5.Update Note =>   Put  :  http://localhost:8080/notes/{id}
                                      PathVariable : {id}

##How to Run the Project: 
  Step 1: Open the project using: Eclipse IDE
  Step 2: Install Dependencies, Maven automatically downloads dependencies from `pom.xml`.
  Step 3: Run NotesappApplication.java Application then Server starts on:  http://localhost:8080
  Step 4: Open browser and visit:  http://localhost:8080/index.html

##Storage: 
 I am using ArrayList<Note> for temporary in-memory storage. No external database is used.
