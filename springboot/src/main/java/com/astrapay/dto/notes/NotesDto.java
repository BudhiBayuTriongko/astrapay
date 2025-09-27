package com.astrapay.dto.notes;

import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class NotesDto {
	
	@NotNull(message = "Name is mandatory")
	String name;
	@NotNull(message = "description is mandatory")
	String description;

}
