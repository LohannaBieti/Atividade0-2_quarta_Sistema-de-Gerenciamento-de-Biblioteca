public class Book extends LibraryItem{
    private String genre;

    public Book(String title, String author, int publicationYear, String genre) {
        super(title, author, publicationYear);
        this.genre = genre;
    }

    @Override
    public void borrowItem() {
        System.out.println("Livro '" + title + "' emprestado.");
    }

    @Override
    public void returnItem() {
        System.out.println("Livro '" + title + "' devolvido.");
    }

    public void displayGenre() {
        System.out.println("Gênero: " + genre);
    } 
}
