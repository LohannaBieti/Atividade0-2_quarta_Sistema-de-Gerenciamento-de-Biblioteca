public class Magazine extends LibraryItem{
    private int issueNumber;

    public Magazine(String title, String author, int publicationYear, int issueNumber) {
        super(title, author, publicationYear);
        this.issueNumber = issueNumber;
    }

    @Override
    public void borrowItem() {
        System.out.println("Revista '" + title + "' emprestada.");
    }

    @Override
    public void returnItem() {
        System.out.println("Revista '" + title + "' devolvida.");
    }

    public void displayIssue() {
        System.out.println("Número da edição: " + issueNumber);
    }
}
