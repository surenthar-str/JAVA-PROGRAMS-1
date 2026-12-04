public class ReportBuilder {

    static class Report {
        private final String title;
        private final String author;
        private final int pages;
        private final String format;
        private final String colour;

        Report(String title) {
            this(title, "Unknown", 0, "PDF", "Black");
        }

        Report(String title, String author) {
            this(title, author, 0, "PDF", "Black");
        }

        Report(String title, String author, int pages,
               String format, String colour) {
            this.title = title;
            this.author = author;
            this.pages = pages;
            this.format = format;
            this.colour = colour;
        }

        static Report quick(String title) {
            return new Report(title);
        }

        static Report full(String title, String author, int pages) {
            return new Report(title, author, pages, "PDF", "Black");
        }

        static class Builder {
            private final String title;
            private String author = "Unknown";
            private int pages = 0;
            private String format = "PDF";
            private String colour = "Black";

            Builder(String title) {
                this.title = title;
            }

            Builder author(String author) {
                this.author = author;
                return this;
            }

            Builder pages(int pages) {
                this.pages = pages;
                return this;
            }

            Builder format(String format) {
                this.format = format;
                return this;
            }

            Builder colour(String colour) {
                this.colour = colour;
                return this;
            }

            Report build() {
                return new Report(title, author, pages, format, colour);
            }
        }

        void display() {
            System.out.println(title + " | " + author + " | " + pages
                    + " pages | " + format + " | " + colour);
        }
    }

    public static void main(String[] args) {
        Report first = new Report("Java Report", "Bhasker", 40,
                "PDF", "Black");

        Report second = Report.full("Java Report", "Bhasker", 40);

        Report third = new Report.Builder("Java Report")
                .author("Bhasker")
                .pages(40)
                .format("PDF")
                .colour("Black")
                .build();

        System.out.println("Telescoping constructor:");
        first.display();

        System.out.println("Static factory method:");
        second.display();

        System.out.println("Builder pattern:");
        third.display();

    }
}
