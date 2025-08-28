public class LibraryManagementSystem {
    public static void main(String[] args) {
        LibraryItem[] items = new LibraryItem[3];

        items[0] = new Book("O Senhor dos Anéis", "J.R.R. Tolkien", 1954, "Fantasia");
        items[1] = new Magazine("National Geographic", "Vários autores", 2023, 101);
        items[2] = new DigitalMedia("Clean Code", "Robert C. Martin", 2008, "PDF");

        for (LibraryItem item : items) {
            item.displayInfo();
            
            if (item instanceof Book) {
                ((Book) item).displayGenre();
            } else if (item instanceof Magazine) {
                ((Magazine) item).displayIssue();
            } else if (item instanceof DigitalMedia) {
                ((DigitalMedia) item).displayFileFormat();
            }

            item.borrowItem();
            item.returnItem();

            System.out.println("-----------------------");
        }
    }
}
