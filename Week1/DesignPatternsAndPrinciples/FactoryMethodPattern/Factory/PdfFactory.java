package Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Factory;

import Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Document.Document;
import Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Document.PdfDocument;

public class PdfFactory extends DocumentFactory {
    @Override
    public Document createDocument() {
        return new PdfDocument();
    }
}
