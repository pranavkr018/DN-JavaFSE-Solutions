package Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Factory;

import Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Document.Document;
import Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Document.WordDocument;

public class WordFactory extends DocumentFactory {
    @Override
    public Document createDocument() {
        return new WordDocument();
    }
}
