package com.example.notemanager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        NoteService service = new NoteService();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Добро пожаловать в NoteManager!");
        System.out.println("Доступные команды: add, list, find <слово>, delete <id>, exit");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            if (input.equals("exit")) {
                service.saveNotes();
                System.out.println("Заметки сохранены. До встречи!");
                break;
            } else if (input.equals("add")) {
                System.out.println("Введите текст заметки:");
                service.add(scanner.nextLine());
            } else if (input.equals("list")) {
                service.list();
            } else if (input.startsWith("find ")) {
                service.find(input.substring(5));
            } else if (input.startsWith("delete ")) {
                try {
                    int id = Integer.parseInt(input.substring(7));
                    service.delete(id);
                } catch (NumberFormatException e) {
                    System.out.println("Неверный формат id.");
                }
            } else {
                System.out.println("Неизвестная команда.");
            }
        }
    }
}
