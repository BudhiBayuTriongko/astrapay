import { Component } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Notes } from '../notes/entity/notes';
import { NotesService } from '../notes/service/notes-service.service';

@Component({
  selector: 'app-notes-form',
  templateUrl: 'notes-delete-form.component.html',
  styleUrl: 'notes-form.component.css'
})
export class NotesDeleteFormComponent {

   notes: Notes;

  constructor(
    private route: ActivatedRoute, 
      private router: Router, 
        private notesService: NotesService) {
    this.notes = new Notes();
  }

  onDelete(id: number): void {
    if(id === undefined || id === null){
      alert("Id is mandatory")
    }
  this.notesService.delete(id).subscribe(result => this.gotoNotesList());
  }

  gotoNotesList() {
    this.router.navigate(['/notes']);
  }

}
