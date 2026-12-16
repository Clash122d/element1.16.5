// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.multipdf;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDDocument;

public class PageExtractor
{
    private PDDocument sourceDocument;
    private int startPage;
    private int endPage;
    
    public PageExtractor(final PDDocument sourceDocument) {
        this.startPage = 1;
        this.endPage = 0;
        this.sourceDocument = sourceDocument;
        this.endPage = sourceDocument.getNumberOfPages();
    }
    
    public PageExtractor(final PDDocument sourceDocument, final int startPage, final int endPage) {
        this(sourceDocument);
        this.startPage = startPage;
        this.endPage = endPage;
    }
    
    public PDDocument extract() throws IOException {
        final PDDocument extractedDocument = new PDDocument();
        extractedDocument.setDocumentInformation(this.sourceDocument.getDocumentInformation());
        extractedDocument.getDocumentCatalog().setViewerPreferences(this.sourceDocument.getDocumentCatalog().getViewerPreferences());
        for (int i = this.startPage; i <= this.endPage; ++i) {
            final PDPage page = this.sourceDocument.getPage(i - 1);
            final PDPage imported = extractedDocument.importPage(page);
            imported.setCropBox(page.getCropBox());
            imported.setMediaBox(page.getMediaBox());
            imported.setResources(page.getResources());
            imported.setRotation(page.getRotation());
        }
        return extractedDocument;
    }
    
    public int getStartPage() {
        return this.startPage;
    }
    
    public void setStartPage(final int startPage) {
        this.startPage = startPage;
    }
    
    public int getEndPage() {
        return this.endPage;
    }
    
    public void setEndPage(final int endPage) {
        this.endPage = endPage;
    }
}
