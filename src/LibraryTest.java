public class LibraryTest {
    public static void main(String[] args) {
        LibraryBook book1 = new LibraryBook("Harry Potter", "Rowling", 550);
        LibraryBook book2 = new LibraryBook();
        book2.setBookTitle("Hamlet");
        book2.setAuthor("William");
        book2.setPages(-200);
        System.out.println("Book 1:");
        System.out.println("Title: " + book1.getBookTitle());
        System.out.println("Author: " + book1.getAuthor());
        System.out.println("Pages: " + book1.getPages());
        System.out.println("Is Thick? " + book1.isThick());
        System.out.println();
        System.out.println("Book 2:");
        System.out.println("Title: " + book2.getBookTitle());
        System.out.println("Author: " + book2.getAuthor());
        System.out.println("Pages: " + book2.getPages());
        System.out.println("Is Thick? " + book2.isThick());
    }
}