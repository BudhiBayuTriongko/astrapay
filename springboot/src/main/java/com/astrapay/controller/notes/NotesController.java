package com.astrapay.controller.notes;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.astrapay.dto.notes.NotesDto;
import com.astrapay.entity.notes.Notes;
import com.astrapay.exception.ExampleException;
import com.astrapay.exception.NotesException;
import com.astrapay.response.BaseResponse;
import com.astrapay.service.notes.NotesService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import lombok.extern.slf4j.Slf4j;

@RestController
@Api(value = "NotesController")
@Slf4j
public class NotesController {

	private final NotesService notesService;

	@Autowired
	public NotesController(NotesService notesService) {
		this.notesService = notesService;
	}

	@SuppressWarnings("unchecked")
	@GetMapping("/notes")
	@ApiOperation(value = "Get All Notes")
	@ApiResponses(value = { @ApiResponse(code = 200, message = "OK", response = List.class) })
	public ResponseEntity<List<Notes>> getAll() {

		try {

			return ResponseEntity.ok(notesService.getAll());
		} catch (NotesException e) {
			return (ResponseEntity<List<Notes>>) ResponseEntity.status(HttpStatus.BAD_REQUEST);
		}

	}
	
	@SuppressWarnings("unchecked")
	@PostMapping("/notes")
	@ApiOperation(value = "Add Notes")
	@ApiResponses(value = { @ApiResponse(code = 201, message = "OK", response = NotesDto.class) })
	public ResponseEntity<NotesDto> add(@Valid @RequestBody NotesDto notesDto) {

		try {

			return ResponseEntity.ok(notesService.add(notesDto));
		} catch (ExampleException e) {
			return (ResponseEntity<NotesDto>) ResponseEntity.status(HttpStatus.BAD_REQUEST);
		}

	}
	
	@DeleteMapping("/notes/{id}")
	@ApiOperation(value = "Add Notes")
	@ApiResponses(value = { @ApiResponse(code = 200, message = "OK", response = String.class) })
	public ResponseEntity<BaseResponse> delete(@PathVariable @NotNull(message = "Id is a mandatory") Long id) {

		try {
			String response = notesService.delete(id);
			return ResponseEntity.ok(new BaseResponse(HttpStatus.OK.toString(), response));
		} catch (ExampleException e) {
			return (ResponseEntity<BaseResponse>) ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new BaseResponse(HttpStatus.BAD_REQUEST.toString(), "Failed"));
		}

	}

}
