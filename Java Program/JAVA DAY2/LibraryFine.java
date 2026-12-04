public class LibraryFine {

    static class Book {
        int id;
        String title;
        String author;

        Book(int id, String title) {
            this(id, title, "Unknown");
        }

        Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
        }

        void display() {
            System.out.println(id + " | " + title + " | " + author);
        }
    }

    static class Member {
        String name;

        Member(String name) {
            this.name = name;
        }

        void borrow(Book book) {
            System.out.println(name + " borrowed: " + book.title);
        }

        void borrow(Book book, int days) {
            System.out.println(name + " borrowed " + book.title
                    + " for " + days + " days.");
        }

        void borrow(Book... books) {
            System.out.println(name + " borrowed " + books.length + " book(s):");
            for (Book book : books) {
                System.out.println("- " + book.title);
            }
        }

        long calculateFine(int days) {
            return Math.max(0, days) * 200L;
        }

        long calculateFine(long milliseconds) {
            long dayInMilliseconds = 24L * 60 * 60 * 1000;
            long days = (milliseconds + dayInMilliseconds - 1) / dayInMilliseconds;
            return calculateFine((int) days);
        }

        long calculateFine(int days, boolean isPremiumMember) {
            long fine = calculateFine(days);
            return isPremiumMember ? (fine + 1) / 2 : fine;
        }

        String formatFine(long paise) {
            return String.format("Rs. %d.%02d", paise / 100, paise % 100);
        }
    }

    public static void main(String[] args) {
        Book book1 = new Book(1, "Java Basics");
        Book book2 = new Book(2, "Learning Python", "Sam");
        Book book3 = new Book(3, "C Programming", "Ravi");

        Member member = new Member("Bhasker");

        member.borrow(book1);
        member.borrow(book2, 7);
        member.borrow(book1, book2, book3);

        System.out.println("\nFine for 3 late days: "
                + member.formatFine(member.calculateFine(3)));

        long twoDaysInMilliseconds = 2L * 24 * 60 * 60 * 1000;
        System.out.println("Fine for 2 days in milliseconds: "
                + member.formatFine(member.calculateFine(twoDaysInMilliseconds)));

        System.out.println("Premium member fine for 3 days: "
                + member.formatFine(member.calculateFine(3, true)));

        System.out.println("Widening example: "
                + member.formatFine(member.calculateFine(2L)));
    }
}
