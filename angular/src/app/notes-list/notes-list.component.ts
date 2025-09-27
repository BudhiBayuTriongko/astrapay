import { Component, OnInit } from '@angular/core';
import { Notes } from '../notes/entity/notes';
import { NotesService } from '../notes/service/notes-service.service';

@Component({
  selector: 'app-notes-list',
  templateUrl: './notes-list.component.html',
  styleUrl: './notes-list.component.css'
})
export class NotesListComponent implements OnInit{

  notes: Notes[] | undefined;

  constructor(private notesService: NotesService) {
  }

  ngOnInit() {
    this.notesService.findAll().subscribe(data => {
      this.notes = data;
    });
  }

}
