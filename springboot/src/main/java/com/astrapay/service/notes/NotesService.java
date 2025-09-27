package com.astrapay.service.notes;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.astrapay.dto.notes.NotesDto;
import com.astrapay.entity.notes.Notes;
import com.astrapay.repository.NotesRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NotesService {
	
	private final NotesRepository notesRepository;
	
	public NotesService(NotesRepository notesRepository) {
		this.notesRepository = notesRepository;
	}
	
	public List<Notes> getAll() {
		return notesRepository.getAll();
		
	}
	

	public NotesDto add (NotesDto notesDto) {
		Notes notes = new Notes();
		BeanUtils.copyProperties(notesDto, notes);
		notesRepository.save(notes);
		BeanUtils.copyProperties(notes, notesDto);
		return notesDto;
	}
	
	public String delete (Long id) {
		notesRepository.delete(id);
		return "Successfully deleted with id = " + id;
	}
	

}
