package app;

import dao.ActorDao;
import model.Actor;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private final ActorDao actorDao = new ActorDao();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> listActors();
                    case "2" -> addActor();
                    case "3" -> updateActor();
                    case "4" -> deleteActor();
                    case "0" -> {
                        System.out.println("Çıkış.");
                        return;
                    }
                    default -> System.out.println("Geçersiz seçim.");
                }
            } catch (SQLException e) {
                System.out.println("DB hatası: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Sayı girmen gereken yere yanlış değer girdin.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== ACTOR CRUD ===");
        System.out.println("1) Actor Listele");
        System.out.println("2) Actor Ekle");
        System.out.println("3) Actor Güncelle (ID ile)");
        System.out.println("4) Actor Sil (ID ile)");
        System.out.println("0) Çıkış");
        System.out.print("Seçim: ");
    }

    private void listActors() throws SQLException {
        System.out.print("Kaç actor listelensin? (örn 20): ");
        int limit = Integer.parseInt(scanner.nextLine().trim());

        List<Actor> actors = actorDao.listActors(limit);
        System.out.println("\n--- Liste ---");
        for (Actor a : actors) {
            System.out.println(a);
        }
        System.out.println("Toplam gösterilen: " + actors.size());
    }

    private void addActor() throws SQLException {
        System.out.print("First name: ");
        String first = scanner.nextLine().trim();

        System.out.print("Last name: ");
        String last = scanner.nextLine().trim();

        int affected = actorDao.insertActor(first, last);
        System.out.println("Eklendi. Etkilenen satır: " + affected);
    }

    private void updateActor() throws SQLException {
        System.out.print("Güncellenecek actor_id: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Yeni first name: ");
        String first = scanner.nextLine().trim();

        System.out.print("Yeni last name: ");
        String last = scanner.nextLine().trim();

        int affected = actorDao.updateActor(id, first, last);
        if (affected == 0) {
            System.out.println("Bu ID ile actor bulunamadı.");
        } else {
            System.out.println("Güncellendi. Etkilenen satır: " + affected);
        }
    }

    private void deleteActor() throws SQLException {
        System.out.print("Silinecek actor_id: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        int affected = actorDao.deleteActor(id);
        if (affected == 0) {
            System.out.println("Bu ID ile actor bulunamadı.");
        } else {
            System.out.println("Silindi. Etkilenen satır: " + affected);
        }
    }
}
