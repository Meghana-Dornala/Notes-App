package com.notes.notesapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.notes.notesapp.model.Note;
import com.notes.notesapp.service.ServiceNotesApp;

@RestController
@RequestMapping("/notes")
@CrossOrigin("*")
public class ControllerNotesApp {
	
	@Autowired
	ServiceNotesApp snp;
	
	@PostMapping
    public Note add(@RequestBody Note note){
        return snp.add(note);
    }

    @GetMapping
    public List<Note> getAll(){
        return snp.getAll();
    }

    @GetMapping("/search")
    public List<Note> search(@RequestParam String keyword){
        return snp.search(keyword);
    }
    
    @PutMapping("/{id}")
    public Note update(@PathVariable int id,
                       @RequestBody Note note){

        return snp.update(id, note);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id){
    	snp.delete(id);
    }
	

}
