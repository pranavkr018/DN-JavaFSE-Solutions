package Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Factory;

import Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Document.Document;
import Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Document.ExcelDocument;

public class ExcelFactory extends DocumentFactory {
    @Override
    public Document createDocument() {
        return new ExcelDocument();
    }
}
