// Zaktualizowano: 15 stycznia 2025 - Nauka przepływu pracy Git
package org.example;

public class Task {
    // Właściwości zadania (prywatne dla bezpieczeństwa)
    private String title;
    private String description;
    private boolean isCompleted;

    // Konstruktor - tworzy nowe zadanie
    public Task(String title, String description) {
        this.title = title;           // przypisz tytuł
        this.description = description; // przypisz opis
        this.isCompleted = false;     // nowe zadanie jest nieukończone
    }

    // Getter - pobiera tytuł zadania
    public String getTitle() {
        return title;
    }

    // Setter - zmienia tytuł zadania
    public void setTitle(String newTitle) {
        this.title = newTitle;
    }

    // Getter dla opisu
    public String getDescription() {
        return description;
    }

    // Setter dla opisu
    public void setDescription(String newDescription) {
        this.description = newDescription;
    }

    // Getter sprawdzający czy zadanie ukończone
    public boolean isCompleted() {
        return isCompleted;
    }

    // Setter do oznaczania zadania jako ukończone
    public void setCompleted(boolean completed) {
        this.isCompleted = completed;
    }

    // Metoda wyświetlająca informacje o zadaniu
    public void displayTask() {
        System.out.println("Zadanie: " + title);
        System.out.println("Opis: " + description);
        System.out.println("Status: " + (isCompleted ? "Ukończone" : "Do zrobienia"));
        System.out.println("---");
    }
}