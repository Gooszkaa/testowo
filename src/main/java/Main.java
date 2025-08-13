package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Test klasy Task ===");

        // Tworzenie pierwszego zadania
        Task zadanie1 = new Task("Nauka Java", "Ukończenie pierwszego projektu");

        // Tworzenie drugiego zadania
        Task zadanie2 = new Task("Zakupy", "Kupić mleko i chleb");

        // Wyświetlanie zadań
        System.out.println("Utworzone zadania:");
        zadanie1.displayTask();
        zadanie2.displayTask();

        // Testowanie getterów
        System.out.println("Tytuł pierwszego zadania: " + zadanie1.getTitle());
        System.out.println("Opis drugiego zadania: " + zadanie2.getDescription());

        // Testowanie setterów
        zadanie1.setTitle("Nauka Java - Podstawy");
        System.out.println("Nowy tytuł pierwszego zadania: " + zadanie1.getTitle());

        // Oznaczanie zadania jako ukończone
        zadanie2.setCompleted(true);
        System.out.println("\nPo oznaczeniu drugiego zadania jako ukończone:");
        zadanie2.displayTask();
    }
}