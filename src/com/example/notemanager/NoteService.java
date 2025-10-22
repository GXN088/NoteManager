package com.example.notemanager;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.*;

public class NoteService {
    private List<Note> notes = new ArrayList<>();
    private final File file = new File("data/notes.json");
    private final Gson gson = new Gson();

    public NoteService() {
        loadNotes();
    }

    public void add(String text) {
        int id = notes.size() > 0 ? notes.get(notes.size() - 1).getId() + 1 : 1;
        notes.add(new Note(id, text));
        System.out.println("Заметка добавлена (id=" + id + ").");
    }

    public void list() {
        if (notes.isEmpty()) System.out.println("Нет заметок.");
        else notes.forEach(System.out::println);
    }

    public void find(String keyword) {
        notes.stream()
                .filter(n -> n.getText().toLowerCase().contains(keyword.toLowerCase()))
                .forEach(System.out::println);
    }

    public void delete(int id) {
        notes.removeIf(n -> n.getId() == id);
        System.out.println("Удалена заметка с id=" + id + ".");
    }

    public void saveNotes() {
        try (Writer writer = new FileWriter(file)) {
            gson.toJson(notes, writer);
        } catch (IOException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    private void loadNotes() {
        if (!file.exists()) return;
        try (Reader reader = new FileReader(file)) {
            Type listType = new TypeToken<ArrayList<Note>>(){}.getType();
            notes = gson.fromJson(reader, listType);
            if (notes == null) notes = new ArrayList<>();
        } catch (IOException e) {
            System.out.println("Ошибка загрузки: " + e.getMessage());
        }
    }
}
