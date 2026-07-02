package Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Factory;

import Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Document.Document;

public abstract class DocumentFactory {
    public abstract Document createDocument();
}
