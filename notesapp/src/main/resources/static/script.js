async function addNote() {

    let title = document.getElementById("title").value;
    let body = document.getElementById("body").value;

    if(title.trim() === "" || body.trim() === ""){

        alert("Please fill all fields");

        return;
    }

    await fetch("http://localhost:8080/notes", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify({
            title: title,
            body: body
        })
    });

    document.getElementById("title").value = "";
    document.getElementById("body").value = "";

    loadNotes();
}

async function loadNotes() {

    let response = await fetch(
        "http://localhost:8080/notes"
    );

    let data = await response.json();

    displayNotes(data);
}

async function search() {

    let keyword =
        document.getElementById("search").value;

    let response = await fetch(
        "http://localhost:8080/notes/search?keyword="
        + keyword
    );

    let data = await response.json();

    displayNotes(data);
}

function displayNotes(data) {

    if(data.length === 0){

        document.getElementById("notes").innerHTML =
        "<h3>No Notes Found</h3>";

        return;
    }

    let output = "";

    data.forEach(note => {

        output += `

            <div class="note">

                <h3>${note.title}</h3>

                <p>${note.body}</p>

                <button onclick="deleteNote(${note.id})">
                    Delete
                </button>

            </div>
        `;
    });

    document.getElementById("notes").innerHTML =
    output;
}

async function deleteNote(id) {

    await fetch(
        "http://localhost:8080/notes/" + id,
        {
            method: "DELETE"
        }
    );

    loadNotes();
}

loadNotes();