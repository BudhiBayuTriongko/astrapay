import { Component } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Notes } from '../notes/entity/notes';
import { NotesService } from '../notes/service/notes-service.service';

@Component({
  selector: 'app-notes-form',
  templateUrl: 'notes-form.component.html',
  styleUrl: 'notes-form.component.css'
})
export class NotesFormComponent {

   notes: Notes;

  constructor(
    private route: ActivatedRoute, 
      private router: Router, 
        private notesService: NotesService) {
    this.notes = new Notes();
  }

  onSubmit() {
     if(this.notes?.name === undefined || this.notes?.description === null){
      alert("name or description is mandatory")
    }
    this.notesService.save(this.notes).subscribe(result => this.gotoNotesList());
  }


  gotoNotesList() {
    this.router.navigate(['/notes']);
  }

}
