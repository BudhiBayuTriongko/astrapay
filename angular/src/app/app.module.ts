import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { NotesListComponent } from './notes-list/notes-list.component';
import { NotesFormComponent } from './notes-form/notes-form.component';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { NotesService } from './notes/service/notes-service.service';
import { NotesDeleteFormComponent } from './notes-form/notes-delete-form.component';

@NgModule({
  declarations: [
    AppComponent,
    NotesListComponent,
    NotesFormComponent,
    NotesDeleteFormComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    FormsModule
  ],
  providers: [NotesService],
  bootstrap: [AppComponent]
})
export class AppModule { }
