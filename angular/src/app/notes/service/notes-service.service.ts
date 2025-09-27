import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Notes } from '../entity/notes';

@Injectable({
  providedIn: 'root'
})
export class NotesService {
 private notesUrl: string;

  constructor(private http: HttpClient) {
    this.notesUrl = 'http://localhost:8000/notes';
  }

  public findAll(): Observable<Notes[]> {
    return this.http.get<Notes[]>(this.notesUrl);
  }

  public save(notes: Notes):Observable<Notes> {
    return this.http.post<Notes>(this.notesUrl, notes);
  }

  public delete(id: number):Observable<string> {
    return this.http.delete<string>(`${this.notesUrl}/${id}`);
  }
}
