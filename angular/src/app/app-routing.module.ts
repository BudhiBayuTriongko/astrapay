import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { NotesListComponent } from './notes-list/notes-list.component';
import { NotesFormComponent } from './notes-form/notes-form.component';
import { NotesDeleteFormComponent } from './notes-form/notes-delete-form.component';

const routes: Routes = [
  { path: 'notes', component: NotesListComponent },
  { path: 'addnotes', component: NotesFormComponent },
   { path: 'deletenotes', component: NotesDeleteFormComponent }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
