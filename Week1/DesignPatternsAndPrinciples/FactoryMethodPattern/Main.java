package Week1.DesignPatternsAndPrinciples.FactoryMethodPattern;

import Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Factory.DocumentFactory;
import Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Factory.ExcelFactory;
import Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Factory.PdfFactory;
import Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Factory.WordFactory;
import Week1.DesignPatternsAndPrinciples.FactoryMethodPattern.Document.Document;


public class Main {
    public static void main(String[] args) {
        DocumentFactory wordFactory = new WordFactory();
        Document wordDoc = wordFactory.createDocument();
        wordDoc.open();
        wordDoc.save();

        DocumentFactory pdfFactory = new PdfFactory();
        Document pdfDoc = pdfFactory.createDocument();
        pdfDoc.open();
        pdfDoc.save();

        DocumentFactory excelFactory = new ExcelFactory();
        Document excelDoc = excelFactory.createDocument();
        excelDoc.open();
        excelDoc.save();
    }
}
