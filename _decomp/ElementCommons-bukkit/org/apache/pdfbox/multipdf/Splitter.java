// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.multipdf;

import org.apache.pdfbox.pdmodel.interactive.action.PDAction;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionGoTo;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLink;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import java.util.Iterator;
import org.apache.pdfbox.pdmodel.PDPage;
import java.io.IOException;
import java.util.ArrayList;
import org.apache.pdfbox.io.MemoryUsageSetting;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDDocument;

public class Splitter
{
    private PDDocument sourceDocument;
    private PDDocument currentDestinationDocument;
    private int splitLength;
    private int startPage;
    private int endPage;
    private List<PDDocument> destinationDocuments;
    private int currentPageNumber;
    private MemoryUsageSetting memoryUsageSetting;
    
    public Splitter() {
        this.splitLength = 1;
        this.startPage = Integer.MIN_VALUE;
        this.endPage = Integer.MAX_VALUE;
        this.currentPageNumber = 0;
        this.memoryUsageSetting = null;
    }
    
    public MemoryUsageSetting getMemoryUsageSetting() {
        return this.memoryUsageSetting;
    }
    
    public void setMemoryUsageSetting(final MemoryUsageSetting memoryUsageSetting) {
        this.memoryUsageSetting = memoryUsageSetting;
    }
    
    public List<PDDocument> split(final PDDocument document) throws IOException {
        this.destinationDocuments = new ArrayList<PDDocument>();
        this.sourceDocument = document;
        this.processPages();
        return this.destinationDocuments;
    }
    
    public void setSplitAtPage(final int split) {
        if (split <= 0) {
            throw new IllegalArgumentException("Number of pages is smaller than one");
        }
        this.splitLength = split;
    }
    
    public void setStartPage(final int start) {
        if (start <= 0) {
            throw new IllegalArgumentException("Start page is smaller than one");
        }
        this.startPage = start;
    }
    
    public void setEndPage(final int end) {
        if (end <= 0) {
            throw new IllegalArgumentException("End page is smaller than one");
        }
        this.endPage = end;
    }
    
    private void processPages() throws IOException {
        for (final PDPage page : this.sourceDocument.getPages()) {
            if (this.currentPageNumber + 1 >= this.startPage && this.currentPageNumber + 1 <= this.endPage) {
                this.processPage(page);
                ++this.currentPageNumber;
            }
            else {
                if (this.currentPageNumber > this.endPage) {
                    break;
                }
                ++this.currentPageNumber;
            }
        }
    }
    
    private void createNewDocumentIfNecessary() throws IOException {
        if (this.splitAtPage(this.currentPageNumber) || this.currentDestinationDocument == null) {
            this.currentDestinationDocument = this.createNewDocument();
            this.destinationDocuments.add(this.currentDestinationDocument);
        }
    }
    
    protected boolean splitAtPage(final int pageNumber) {
        return (pageNumber + 1 - Math.max(1, this.startPage)) % this.splitLength == 0;
    }
    
    protected PDDocument createNewDocument() throws IOException {
        final PDDocument document = (this.memoryUsageSetting == null) ? new PDDocument() : new PDDocument(this.memoryUsageSetting);
        document.getDocument().setVersion(this.getSourceDocument().getVersion());
        document.setDocumentInformation(this.getSourceDocument().getDocumentInformation());
        document.getDocumentCatalog().setViewerPreferences(this.getSourceDocument().getDocumentCatalog().getViewerPreferences());
        return document;
    }
    
    protected void processPage(final PDPage page) throws IOException {
        this.createNewDocumentIfNecessary();
        final PDPage imported = this.getDestinationDocument().importPage(page);
        imported.setResources(page.getResources());
        this.processAnnotations(imported);
    }
    
    private void processAnnotations(final PDPage imported) throws IOException {
        final List<PDAnnotation> annotations = imported.getAnnotations();
        for (final PDAnnotation annotation : annotations) {
            if (annotation instanceof PDAnnotationLink) {
                final PDAnnotationLink link = (PDAnnotationLink)annotation;
                PDDestination destination = link.getDestination();
                if (destination == null && link.getAction() != null) {
                    final PDAction action = link.getAction();
                    if (action instanceof PDActionGoTo) {
                        destination = ((PDActionGoTo)action).getDestination();
                    }
                }
                if (destination instanceof PDPageDestination) {
                    ((PDPageDestination)destination).setPage(null);
                }
            }
            annotation.setPage(null);
        }
    }
    
    protected final PDDocument getSourceDocument() {
        return this.sourceDocument;
    }
    
    protected final PDDocument getDestinationDocument() {
        return this.currentDestinationDocument;
    }
}
