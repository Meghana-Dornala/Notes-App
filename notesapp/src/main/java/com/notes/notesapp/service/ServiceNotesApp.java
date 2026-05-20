package com.notes.notesapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.notes.notesapp.model.Note;

@Service
public class ServiceNotesApp {

	
	List<Note> notes=new ArrayList<>();
    int id=1;
    
	public Note add(Note note) {
		  note.setId(id++);
	        notes.add(note);
	        return note;
	}

	public List<Note> getAll() {
		 return notes;
	}

	public List<Note> search(String keyword) {
		 return notes.stream()
			        .filter(n->n.getTitle().toLowerCase().contains(keyword.toLowerCase())
			        || n.getBody().toLowerCase().contains(keyword.toLowerCase()))
			        .collect(Collectors.toList());
	}

	public void delete(int id) {
		notes.removeIf(n->n.getId()==id);
		
	}

	public Note update(int id, Note updatedNote) {

	    for(Note n : notes){

	        if(n.getId() == id){

	            n.setTitle(updatedNote.getTitle());
	            n.setBody(updatedNote.getBody());

	            return n;
	        }
	    }

	    return null;
	}
}
