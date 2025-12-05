import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Database.createNewTables();

        Scanner scanner = new Scanner(System.in);


        BookRepository bookRepo = new BookRepository();
        StudentRepository studentRepo = new StudentRepository();
        LoanRepository loanRepo = new LoanRepository();

        while (true) {
            System.out.println("\n=== SMART LIBRARY SYSTEM ===");
            System.out.println("1. Kitap Ekle");
            System.out.println("2. Kitapları Listele");
            System.out.println("3. Öğrenci Ekle");
            System.out.println("4. Öğrencileri Listele");
            System.out.println("5. Kitap Ödünç Ver");
            System.out.println("6. Ödünç Listesini Görüntüle");
            System.out.println("7. Kitap Geri Teslim Al");
            System.out.println("0. Çıkış");
            System.out.print("Seçiminiz: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Kitap Başlığı: ");
                    String title = scanner.nextLine();
                    System.out.print("Yazar: ");
                    String author = scanner.nextLine();
                    System.out.print("Yıl: ");
                    int year = scanner.nextInt();
                    bookRepo.add(new Book(title, author, year));
                    break;

                case 2:
                    List<Book> books = bookRepo.getAll();
                    System.out.println("\n--- Kitap Listesi ---");
                    for (Book b : books) System.out.println(b);
                    break;

                case 3:
                    System.out.print("Öğrenci Adı: ");
                    String name = scanner.nextLine();
                    System.out.print("Bölüm: ");
                    String dept = scanner.nextLine();
                    studentRepo.add(new Student(name, dept));
                    break;

                case 4:
                    List<Student> students = studentRepo.getAll();
                    System.out.println("\n--- Öğrenci Listesi ---");
                    for (Student s : students) System.out.println(s);
                    break;

                case 5:
                    System.out.print("Öğrenci ID: ");
                    int sId = scanner.nextInt();
                    System.out.print("Kitap ID: ");
                    int bId = scanner.nextInt();
                    scanner.nextLine(); // buffer
                    System.out.print("Tarih (GG.AA.YYYY): ");
                    String date = scanner.nextLine();
                    loanRepo.add(new Loan(bId, sId, date));
                    break;

                case 6:
                    List<Loan> loans = loanRepo.getAll();
                    System.out.println("\n--- Ödünç Listesi ---");
                    for (Loan l : loans) System.out.println(l);
                    break;

                case 7:
                    System.out.print("İade Edilecek Kitap ID: ");
                    int returnBookId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("İade Tarihi (GG.AA.YYYY): ");
                    String returnDate = scanner.nextLine();
                    loanRepo.returnBook(returnBookId, returnDate);
                    break;

                case 0:
                    System.out.println("Sistemden çıkılıyor...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Geçersiz seçim!");
            }
        }
    }
}