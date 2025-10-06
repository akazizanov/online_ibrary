public class Book {
    private int id;
    private String title;
    private String author;
    private boolean isAvailable;
    private static int idCounter = 1;

    public Book(String title, String author, boolean isAvailable) {
        this.id = idCounter++;
        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;
    }

    public Book() {
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    @Override
   public String toString(){
        return id + " | " + title + " | " + author + " | " + (isAvailable ? " Доступна для покупки " : " Не доступна ");
   }
}


