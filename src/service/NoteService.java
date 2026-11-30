package service;

import model.Note;

import java.util.List;
import java.util.ArrayList;

public class NoteService {
    private List<Note> notes = new ArrayList<>();

    public void saveNote(Note note) {
        notes.add(note);
        System.out.println("Заметка сохранена: " + note);
    }

    public List<Note> getNotes() {
        return notes;
    }
    public Note findByTitle(String title) {
        for (Note note: notes) {
            if (note.getTitle().equals(title)) {
                return note;
            }
        }
        return null;
    }
    public boolean deleteByTitle(String title) {
        Note noteToDelete = findByTitle(title);
        if (noteToDelete != null) {
            notes.remove(noteToDelete);
            System.out.println("Заметка удалена: " + title);
            return true;
        }
        System.out.println("Заметка не найдена: " + title);
        return false;
    }
}
