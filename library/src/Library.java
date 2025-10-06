import java.io.FileWriter;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    private final ArrayList<Book> books = new ArrayList<>();
    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(int id) {
        books.removeIf(book -> book.getId() == id);
    }

    public Book findBook(String keyword) {
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                return book;
            } if (book.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                return book;
            }
            }
        return null;
        }
        public void editBook(int id, String newTitle, String newAuthor) {
        for (Book b : books) {
            if (b.getId() == id) {
                b.setTitle(newTitle);
                b.setAuthor(newAuthor);
                System.out.println("Книга успешно обновлена");
                return;
            }
        }
            System.out.println("Книга с таким id не найдена");
        }
    public void lendBook(int id) {
       for (Book book : books) {
           if (book.getId() == id) {
               if (book.isAvailable()) {
                   book.setAvailable(false);
                   System.out.println("Книга успешно выдана");
               }
               else
               { System.out.println("Книга занята"); }
               return;
           }
       }
       System.out.println("Книга с таким ID не найдена");
    }

    public void returnBook(int id) {
        for( Book book : books) {
            if (book.getId() == id) {
                book.setAvailable(true);
                System.out.println("Книга успешно принята");
            }
            } System.out.println("Книга с таким ID не найдена");

        }

    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("В библиотеке пока нет книг.");
            return;
        }
        System.out.printf("%-4s | %-25s | %-20s | %-15s%n", "ID", "Название", "Автор", "Статус");
        System.out.println("--------------------------------------------------------------------------");

        for (Book b : books) {
            String status = b.isAvailable() ? "Доступна" : "Выдана";
            System.out.printf("%-4d | %-25s | %-20s | %-15s%n",
                    b.getId(),
                    b.getTitle(),
                    b.getAuthor(),
                    status);
        }
    }
    public void findBookByTitle(String title) {
        boolean found = false;
        for (Book book : books) {
            if (book != null && book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                found = true;
                System.out.println(book);
            }
        }
        if (!found) {
            System.out.println("Книги с таким названием не найдены.");
        }
    }
    public void findBookByAuthor(String author) {
        boolean found = false;
        for (Book book : books) {
            if (book != null && book.getTitle().toLowerCase().contains(author.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }
        if(!found) {
            System.out.println("Книги с таким автором не найдены");
        }
    }
    static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println(" --- Меню библиотеки --- ");
            System.out.println();
            System.out.println("1. Добавить книгу");
            System.out.println("2. Показать все книги");
            System.out.println("3. Найти книгу");
            System.out.println("4. Выдать книгу");
            System.out.println("5. Вернуть книгу");
            System.out.println("6. Редатировать книгу");
            System.out.println("7. Выход");
            System.out.println("Выбрать параметры: ");

            int choice = scanner.nextInt();
            switch (choice) {

                case 1:
                    System.out.print("Введите название: ");
                    scanner.nextLine(); // чтобы очистить буфер
                    String title = scanner.nextLine();

                    System.out.print("Введите автора: ");
                    String author = scanner.nextLine();

                    System.out.print("Книга доступна (true/false): ");
                    boolean isAvailable = scanner.nextBoolean();

                    Book newBook = new Book(title, author, isAvailable);
                    library.addBook(newBook);
                    break;

                    case 2:
                        library.showAllBooks();
                        break;

                case 3:
                    System.out.println("Как будем искать?");
                    System.out.println("1. По названию");
                    System.out.println("2. По автору");
                    int searchChoice = scanner.nextInt();
                    scanner.nextLine(); // очищаем буфер

                    if (searchChoice == 1) {
                        System.out.print("Введите название: ");
                        String titleSearch = scanner.nextLine();
                        library.findBookByTitle(titleSearch);
                    } else if (searchChoice == 2) {
                        System.out.print("Введите автора: ");
                        String authorSearch = scanner.nextLine();
                        library.findBookByAuthor(authorSearch);
                    } else {
                        System.out.println("Неверный выбор");
                    }
                    break;

                            case 4:
                                int id = scanner.nextInt();
                                library.lendBook(id);
                                break;

                                case 5:
                                    int returnId = scanner.nextInt();
                                    library.returnBook(returnId);
                                    break;

                                    case 6:
                                        System.out.println("Введите id книги");
                                                int editId = scanner.nextInt();
                                                scanner.nextLine(); // очищаем буфер после nextInt()
                                        System.out.println("Введите новое название книги");
                                        String newTitle = scanner.nextLine();
                                        System.out.println("Введите нового автора");
                                        String newAuthor = scanner.nextLine();

                                        library.editBook(editId, newTitle, newAuthor);
                                        break;

                                    case 7:
                                         System.out.println("До свидания! Будем ждать вас в нашей библиотеке!");
                                         return;

                default:
                    System.out.println("Неверное значение, попробуйте еще раз");

            }


        }
    }
    }
