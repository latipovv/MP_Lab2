package Mixins;

// Interface that forces classes to implement toString()
interface IStringable {
    String toString();
}

// "Mixin-like" interface with a default method
interface Printable {
    default void print(IStringable obj) {
        System.out.println(obj.toString());
    }
}

// Book implements IStringable so it can be printed
class Book implements IStringable {
    private String title;
    private String author;

    public Book(String t, String a) {
        this.title = t;
        this.author = a;
    }

    @Override
    public String toString() {
        return "'" + title + "' by " + author;
    }
}

// Main class to test
public class MixinExample {
    public static void main(String[] args) {
        Book myBook = new Book("The Hobbit", "J.R.R. Tolkien");

        // Anonymous class to "use" Printable functionality
        Printable p = new Printable() {};
        p.print(myBook);
    }
}
