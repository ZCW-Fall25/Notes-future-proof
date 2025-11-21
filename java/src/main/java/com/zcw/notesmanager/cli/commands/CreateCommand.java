package com.zcw.notesmanager.cli.commands;

import com.zcw.notesmanager.model.Note;
import com.zcw.notesmanager.service.NoteService;

import java.io.IOException;
import java.util.Scanner;

public class CreateCommand {

    private final NoteService noteService;

    public CreateCommand(NoteService noteService) {
        this.noteService = noteService;
    }

    public void execute(Scanner scanner) {
        try {
            System.out.print("Enter note title: ");
            String title = scanner.nextLine().trim();

            if (title.isEmpty()) {
                System.out.println("Error: Title cannot be empty");
                return;
            }

            System.out.println("Enter note content (type 'END' on a new line when done):");
            StringBuilder contentBuilder = new StringBuilder();

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.equals("END")) {
                    break;
                }
                contentBuilder.append(line).append("\n");
            }

            String content = contentBuilder.toString().trim();

            if (content.isEmpty()) {
                System.out.println("Error: Content cannot be empty");
                return;
            }

            Note note = noteService.createNote(title, content);

            System.out.println("\n✓ Note created successfully!");
            System.out.println("ID: " + note.getId());
            System.out.println("Title: " + note.getTitle());
            System.out.println();

        } catch (IOException e) {
            System.err.println("Error creating note: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
    }
}