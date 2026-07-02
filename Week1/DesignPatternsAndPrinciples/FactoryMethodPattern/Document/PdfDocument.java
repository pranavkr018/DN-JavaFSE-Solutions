package Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Document;

public class PdfDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening PDF document...");
    }

    @Override
    public void save() {
        System.out.println("Saving PDF document...");
    }
}
