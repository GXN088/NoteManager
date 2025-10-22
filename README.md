# ☕ NoteManager

Простой консольный менеджер заметок на Java.

## Возможности
- Добавление, просмотр, поиск и удаление заметок
- Сохранение данных в JSON (через Gson)
- Лёгкая структура и чистый код

## Используемые технологии
- Java 17+
- Gson
- File I/O, Collections, Scanner

## Как запустить
```bash
git clone https://github.com/yourname/NoteManager.git
cd NoteManager
javac -cp gson-2.10.1.jar src/com/example/notemanager/*.java
java -cp gson-2.10.1.jar:src com.example.notemanager.Main
```

## Пример работы
```
> add
Введите текст заметки:
Починить гравицапу
Заметка добавлена (id=1).

> list
[1] Починить гравицапу
```
