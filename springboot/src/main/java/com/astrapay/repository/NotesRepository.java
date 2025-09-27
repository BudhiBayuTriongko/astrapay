package com.astrapay.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import com.astrapay.dto.notes.NotesDto;
import com.astrapay.entity.notes.Notes;

import lombok.Getter;
import lombok.Setter;

@Repository
@Getter
@Setter
public class NotesRepository {

	private final Map<Long, Notes> notesMap = new ConcurrentHashMap<Long, Notes>(); 
	private final AtomicLong idGenerator = new AtomicLong(0);
	
	public List<Notes> getAll () {
		return new ArrayList<Notes>(notesMap.values());
	}
	
	public Notes save (Notes notes) {
		if(notes.getId() == null) {
			notes.setId(idGenerator.incrementAndGet());
		}
		notesMap.put(notes.getId(), notes);
		return notes;
	}
	
	public void delete (Long id) {
		
		notesMap.remove(id);
		
	}
	
}
