public class DigitalMedia extends LibraryItem{
    private String fileFormat;

    public DigitalMedia(String title, String author, int publicationYear, String fileFormat) {
        super(title, author, publicationYear);
        this.fileFormat = fileFormat;
    }

    @Override
    public void borrowItem() {
        System.out.println("Mídia digital '" + title + "' baixada.");
    }

    @Override
    public void returnItem() {
        System.out.println("Mídia digital '" + title + "' retornada.");
    }

    public void displayFileFormat() {
        System.out.println("Formato do arquivo: " + fileFormat);
    }
}
