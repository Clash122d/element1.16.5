// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.multipdf;

import java.math.BigDecimal;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSObject;
import java.util.Collection;
import org.apache.pdfbox.cos.COSArray;
import java.util.ArrayList;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.cos.COSName;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.util.Set;
import java.io.Closeable;

public class Overlay implements Closeable
{
    private LayoutPage defaultOverlayPage;
    private LayoutPage firstPageOverlayPage;
    private LayoutPage lastPageOverlayPage;
    private LayoutPage oddPageOverlayPage;
    private LayoutPage evenPageOverlayPage;
    private final Set<PDDocument> openDocuments;
    private Map<Integer, LayoutPage> specificPageOverlayPage;
    private Position position;
    private String inputFileName;
    private PDDocument inputPDFDocument;
    private String defaultOverlayFilename;
    private PDDocument defaultOverlay;
    private String firstPageOverlayFilename;
    private PDDocument firstPageOverlay;
    private String lastPageOverlayFilename;
    private PDDocument lastPageOverlay;
    private String allPagesOverlayFilename;
    private PDDocument allPagesOverlay;
    private String oddPageOverlayFilename;
    private PDDocument oddPageOverlay;
    private String evenPageOverlayFilename;
    private PDDocument evenPageOverlay;
    private int numberOfOverlayPages;
    private boolean useAllOverlayPages;
    
    public Overlay() {
        this.openDocuments = new HashSet<PDDocument>();
        this.specificPageOverlayPage = new HashMap<Integer, LayoutPage>();
        this.position = Position.BACKGROUND;
        this.inputFileName = null;
        this.inputPDFDocument = null;
        this.defaultOverlayFilename = null;
        this.defaultOverlay = null;
        this.firstPageOverlayFilename = null;
        this.firstPageOverlay = null;
        this.lastPageOverlayFilename = null;
        this.lastPageOverlay = null;
        this.allPagesOverlayFilename = null;
        this.allPagesOverlay = null;
        this.oddPageOverlayFilename = null;
        this.oddPageOverlay = null;
        this.evenPageOverlayFilename = null;
        this.evenPageOverlay = null;
        this.numberOfOverlayPages = 0;
        this.useAllOverlayPages = false;
    }
    
    public PDDocument overlay(final Map<Integer, String> specificPageOverlayFile) throws IOException {
        final Map<String, PDDocument> loadedDocuments = new HashMap<String, PDDocument>();
        final Map<PDDocument, LayoutPage> layouts = new HashMap<PDDocument, LayoutPage>();
        this.loadPDFs();
        for (final Map.Entry<Integer, String> e : specificPageOverlayFile.entrySet()) {
            PDDocument doc = loadedDocuments.get(e.getValue());
            if (doc == null) {
                doc = this.loadPDF(e.getValue());
                loadedDocuments.put(e.getValue(), doc);
                layouts.put(doc, this.getLayoutPage(doc));
            }
            this.openDocuments.add(doc);
            this.specificPageOverlayPage.put(e.getKey(), layouts.get(doc));
        }
        this.processPages(this.inputPDFDocument);
        return this.inputPDFDocument;
    }
    
    public PDDocument overlayDocuments(final Map<Integer, PDDocument> specificPageOverlayDocuments) throws IOException {
        this.loadPDFs();
        for (final Map.Entry<Integer, PDDocument> e : specificPageOverlayDocuments.entrySet()) {
            final PDDocument doc = e.getValue();
            if (doc != null) {
                this.specificPageOverlayPage.put(e.getKey(), this.getLayoutPage(doc));
            }
        }
        this.processPages(this.inputPDFDocument);
        return this.inputPDFDocument;
    }
    
    @Override
    public void close() throws IOException {
        if (this.defaultOverlay != null) {
            this.defaultOverlay.close();
        }
        if (this.firstPageOverlay != null) {
            this.firstPageOverlay.close();
        }
        if (this.lastPageOverlay != null) {
            this.lastPageOverlay.close();
        }
        if (this.allPagesOverlay != null) {
            this.allPagesOverlay.close();
        }
        if (this.oddPageOverlay != null) {
            this.oddPageOverlay.close();
        }
        if (this.evenPageOverlay != null) {
            this.evenPageOverlay.close();
        }
        for (final PDDocument doc : this.openDocuments) {
            doc.close();
        }
        this.openDocuments.clear();
        this.specificPageOverlayPage.clear();
    }
    
    private void loadPDFs() throws IOException {
        if (this.inputFileName != null) {
            this.inputPDFDocument = this.loadPDF(this.inputFileName);
        }
        if (this.defaultOverlayFilename != null) {
            this.defaultOverlay = this.loadPDF(this.defaultOverlayFilename);
        }
        if (this.defaultOverlay != null) {
            this.defaultOverlayPage = this.getLayoutPage(this.defaultOverlay);
        }
        if (this.firstPageOverlayFilename != null) {
            this.firstPageOverlay = this.loadPDF(this.firstPageOverlayFilename);
        }
        if (this.firstPageOverlay != null) {
            this.firstPageOverlayPage = this.getLayoutPage(this.firstPageOverlay);
        }
        if (this.lastPageOverlayFilename != null) {
            this.lastPageOverlay = this.loadPDF(this.lastPageOverlayFilename);
        }
        if (this.lastPageOverlay != null) {
            this.lastPageOverlayPage = this.getLayoutPage(this.lastPageOverlay);
        }
        if (this.oddPageOverlayFilename != null) {
            this.oddPageOverlay = this.loadPDF(this.oddPageOverlayFilename);
        }
        if (this.oddPageOverlay != null) {
            this.oddPageOverlayPage = this.getLayoutPage(this.oddPageOverlay);
        }
        if (this.evenPageOverlayFilename != null) {
            this.evenPageOverlay = this.loadPDF(this.evenPageOverlayFilename);
        }
        if (this.evenPageOverlay != null) {
            this.evenPageOverlayPage = this.getLayoutPage(this.evenPageOverlay);
        }
        if (this.allPagesOverlayFilename != null) {
            this.allPagesOverlay = this.loadPDF(this.allPagesOverlayFilename);
        }
        if (this.allPagesOverlay != null) {
            this.specificPageOverlayPage = this.getLayoutPages(this.allPagesOverlay);
            this.useAllOverlayPages = true;
            this.numberOfOverlayPages = this.specificPageOverlayPage.size();
        }
    }
    
    private PDDocument loadPDF(final String pdfName) throws IOException {
        return PDDocument.load(new File(pdfName));
    }
    
    private LayoutPage getLayoutPage(final PDDocument doc) throws IOException {
        final PDPage page = doc.getPage(0);
        final COSBase contents = page.getCOSObject().getDictionaryObject(COSName.CONTENTS);
        PDResources resources = page.getResources();
        if (resources == null) {
            resources = new PDResources();
        }
        return new LayoutPage(page.getMediaBox(), this.createCombinedContentStream(contents), resources.getCOSObject(), page.getRotation());
    }
    
    private Map<Integer, LayoutPage> getLayoutPages(final PDDocument doc) throws IOException {
        final int numberOfPages = doc.getNumberOfPages();
        final Map<Integer, LayoutPage> layoutPages = new HashMap<Integer, LayoutPage>(numberOfPages);
        for (int i = 0; i < numberOfPages; ++i) {
            final PDPage page = doc.getPage(i);
            final COSBase contents = page.getCOSObject().getDictionaryObject(COSName.CONTENTS);
            PDResources resources = page.getResources();
            if (resources == null) {
                resources = new PDResources();
            }
            layoutPages.put(i, new LayoutPage(page.getMediaBox(), this.createCombinedContentStream(contents), resources.getCOSObject(), page.getRotation()));
        }
        return layoutPages;
    }
    
    private COSStream createCombinedContentStream(final COSBase contents) throws IOException {
        final List<COSStream> contentStreams = this.createContentStreamList(contents);
        final COSStream concatStream = this.inputPDFDocument.getDocument().createCOSStream();
        final OutputStream out = concatStream.createOutputStream(COSName.FLATE_DECODE);
        for (final COSStream contentStream : contentStreams) {
            final InputStream in = contentStream.createInputStream();
            IOUtils.copy(in, out);
            out.flush();
            in.close();
        }
        out.close();
        return concatStream;
    }
    
    private List<COSStream> createContentStreamList(final COSBase contents) throws IOException {
        final List<COSStream> contentStreams = new ArrayList<COSStream>();
        if (contents == null) {
            return contentStreams;
        }
        if (contents instanceof COSStream) {
            contentStreams.add((COSStream)contents);
        }
        else if (contents instanceof COSArray) {
            for (final COSBase item : (COSArray)contents) {
                contentStreams.addAll(this.createContentStreamList(item));
            }
        }
        else {
            if (!(contents instanceof COSObject)) {
                throw new IOException("Unknown content type: " + contents.getClass().getName());
            }
            contentStreams.addAll(this.createContentStreamList(((COSObject)contents).getObject()));
        }
        return contentStreams;
    }
    
    private void processPages(final PDDocument document) throws IOException {
        int pageCounter = 0;
        for (final PDPage page : document.getPages()) {
            ++pageCounter;
            final COSDictionary pageDictionary = page.getCOSObject();
            final COSBase originalContent = pageDictionary.getDictionaryObject(COSName.CONTENTS);
            final COSArray newContentArray = new COSArray();
            final LayoutPage layoutPage = this.getLayoutPage(pageCounter, document.getNumberOfPages());
            if (layoutPage == null) {
                continue;
            }
            switch (this.position) {
                case FOREGROUND: {
                    newContentArray.add(this.createStream("q\n"));
                    this.addOriginalContent(originalContent, newContentArray);
                    newContentArray.add(this.createStream("Q\n"));
                    this.overlayPage(page, layoutPage, newContentArray);
                    break;
                }
                case BACKGROUND: {
                    this.overlayPage(page, layoutPage, newContentArray);
                    this.addOriginalContent(originalContent, newContentArray);
                    break;
                }
                default: {
                    throw new IOException("Unknown type of position:" + this.position);
                }
            }
            pageDictionary.setItem(COSName.CONTENTS, newContentArray);
        }
    }
    
    private void addOriginalContent(final COSBase contents, final COSArray contentArray) throws IOException {
        if (contents == null) {
            return;
        }
        if (contents instanceof COSStream) {
            contentArray.add(contents);
        }
        else {
            if (!(contents instanceof COSArray)) {
                throw new IOException("Unknown content type: " + contents.getClass().getName());
            }
            contentArray.addAll((COSArray)contents);
        }
    }
    
    private void overlayPage(final PDPage page, final LayoutPage layoutPage, final COSArray array) throws IOException {
        PDResources resources = page.getResources();
        if (resources == null) {
            resources = new PDResources();
            page.setResources(resources);
        }
        final COSName xObjectId = this.createOverlayXObject(page, layoutPage);
        array.add(this.createOverlayStream(page, layoutPage, xObjectId));
    }
    
    private LayoutPage getLayoutPage(final int pageNumber, final int numberOfPages) {
        LayoutPage layoutPage = null;
        if (!this.useAllOverlayPages && this.specificPageOverlayPage.containsKey(pageNumber)) {
            layoutPage = this.specificPageOverlayPage.get(pageNumber);
        }
        else if (pageNumber == 1 && this.firstPageOverlayPage != null) {
            layoutPage = this.firstPageOverlayPage;
        }
        else if (pageNumber == numberOfPages && this.lastPageOverlayPage != null) {
            layoutPage = this.lastPageOverlayPage;
        }
        else if (pageNumber % 2 == 1 && this.oddPageOverlayPage != null) {
            layoutPage = this.oddPageOverlayPage;
        }
        else if (pageNumber % 2 == 0 && this.evenPageOverlayPage != null) {
            layoutPage = this.evenPageOverlayPage;
        }
        else if (this.defaultOverlayPage != null) {
            layoutPage = this.defaultOverlayPage;
        }
        else if (this.useAllOverlayPages) {
            final int usePageNum = (pageNumber - 1) % this.numberOfOverlayPages;
            layoutPage = this.specificPageOverlayPage.get(usePageNum);
        }
        return layoutPage;
    }
    
    private COSName createOverlayXObject(final PDPage page, final LayoutPage layoutPage) {
        final PDFormXObject xobjForm = new PDFormXObject(layoutPage.overlayContentStream);
        xobjForm.setResources(new PDResources(layoutPage.overlayResources));
        xobjForm.setFormType(1);
        xobjForm.setBBox(layoutPage.overlayMediaBox.createRetranslatedRectangle());
        final AffineTransform at = new AffineTransform();
        switch (layoutPage.overlayRotation) {
            case 90: {
                at.translate(0.0, layoutPage.overlayMediaBox.getWidth());
                at.rotate(Math.toRadians(-90.0));
                break;
            }
            case 180: {
                at.translate(layoutPage.overlayMediaBox.getWidth(), layoutPage.overlayMediaBox.getHeight());
                at.rotate(Math.toRadians(-180.0));
                break;
            }
            case 270: {
                at.translate(layoutPage.overlayMediaBox.getHeight(), 0.0);
                at.rotate(Math.toRadians(-270.0));
                break;
            }
        }
        xobjForm.setMatrix(at);
        final PDResources resources = page.getResources();
        return resources.add(xobjForm, "OL");
    }
    
    private COSStream createOverlayStream(final PDPage page, final LayoutPage layoutPage, final COSName xObjectId) throws IOException {
        final StringBuilder overlayStream = new StringBuilder();
        overlayStream.append("q\nq\n");
        final PDRectangle overlayMediaBox = new PDRectangle(layoutPage.overlayMediaBox.getCOSArray());
        if (layoutPage.overlayRotation == 90 || layoutPage.overlayRotation == 270) {
            overlayMediaBox.setLowerLeftX(layoutPage.overlayMediaBox.getLowerLeftY());
            overlayMediaBox.setLowerLeftY(layoutPage.overlayMediaBox.getLowerLeftX());
            overlayMediaBox.setUpperRightX(layoutPage.overlayMediaBox.getUpperRightY());
            overlayMediaBox.setUpperRightY(layoutPage.overlayMediaBox.getUpperRightX());
        }
        final AffineTransform at = this.calculateAffineTransform(page, overlayMediaBox);
        final double[] flatmatrix = new double[6];
        at.getMatrix(flatmatrix);
        for (final double v : flatmatrix) {
            overlayStream.append(this.float2String((float)v));
            overlayStream.append(" ");
        }
        overlayStream.append(" cm\n");
        overlayStream.append(" /");
        overlayStream.append(xObjectId.getName());
        overlayStream.append(" Do Q\nQ\n");
        return this.createStream(overlayStream.toString());
    }
    
    protected AffineTransform calculateAffineTransform(final PDPage page, final PDRectangle overlayMediaBox) {
        final AffineTransform at = new AffineTransform();
        final PDRectangle pageMediaBox = page.getMediaBox();
        final float hShift = (pageMediaBox.getWidth() - overlayMediaBox.getWidth()) / 2.0f;
        final float vShift = (pageMediaBox.getHeight() - overlayMediaBox.getHeight()) / 2.0f;
        at.translate(hShift, vShift);
        return at;
    }
    
    private String float2String(final float floatValue) {
        final BigDecimal value = new BigDecimal(String.valueOf(floatValue));
        String stringValue = value.toPlainString();
        if (stringValue.indexOf(46) > -1 && !stringValue.endsWith(".0")) {
            while (stringValue.endsWith("0") && !stringValue.endsWith(".0")) {
                stringValue = stringValue.substring(0, stringValue.length() - 1);
            }
        }
        return stringValue;
    }
    
    private COSStream createStream(final String content) throws IOException {
        final COSStream stream = this.inputPDFDocument.getDocument().createCOSStream();
        final OutputStream out = stream.createOutputStream((content.length() > 20) ? COSName.FLATE_DECODE : null);
        out.write(content.getBytes("ISO-8859-1"));
        out.close();
        return stream;
    }
    
    public void setOverlayPosition(final Position overlayPosition) {
        this.position = overlayPosition;
    }
    
    public void setInputFile(final String inputFile) {
        this.inputFileName = inputFile;
    }
    
    public void setInputPDF(final PDDocument inputPDF) {
        this.inputPDFDocument = inputPDF;
    }
    
    public String getInputFile() {
        return this.inputFileName;
    }
    
    public void setDefaultOverlayFile(final String defaultOverlayFile) {
        this.defaultOverlayFilename = defaultOverlayFile;
    }
    
    public void setDefaultOverlayPDF(final PDDocument defaultOverlayPDF) {
        this.defaultOverlay = defaultOverlayPDF;
    }
    
    public String getDefaultOverlayFile() {
        return this.defaultOverlayFilename;
    }
    
    public void setFirstPageOverlayFile(final String firstPageOverlayFile) {
        this.firstPageOverlayFilename = firstPageOverlayFile;
    }
    
    public void setFirstPageOverlayPDF(final PDDocument firstPageOverlayPDF) {
        this.firstPageOverlay = firstPageOverlayPDF;
    }
    
    public void setLastPageOverlayFile(final String lastPageOverlayFile) {
        this.lastPageOverlayFilename = lastPageOverlayFile;
    }
    
    public void setLastPageOverlayPDF(final PDDocument lastPageOverlayPDF) {
        this.lastPageOverlay = lastPageOverlayPDF;
    }
    
    public void setAllPagesOverlayFile(final String allPagesOverlayFile) {
        this.allPagesOverlayFilename = allPagesOverlayFile;
    }
    
    public void setAllPagesOverlayPDF(final PDDocument allPagesOverlayPDF) {
        this.allPagesOverlay = allPagesOverlayPDF;
    }
    
    public void setOddPageOverlayFile(final String oddPageOverlayFile) {
        this.oddPageOverlayFilename = oddPageOverlayFile;
    }
    
    public void setOddPageOverlayPDF(final PDDocument oddPageOverlayPDF) {
        this.oddPageOverlay = oddPageOverlayPDF;
    }
    
    public void setEvenPageOverlayFile(final String evenPageOverlayFile) {
        this.evenPageOverlayFilename = evenPageOverlayFile;
    }
    
    public void setEvenPageOverlayPDF(final PDDocument evenPageOverlayPDF) {
        this.evenPageOverlay = evenPageOverlayPDF;
    }
    
    public enum Position
    {
        FOREGROUND, 
        BACKGROUND;
    }
    
    private static final class LayoutPage
    {
        private final PDRectangle overlayMediaBox;
        private final COSStream overlayContentStream;
        private final COSDictionary overlayResources;
        private final int overlayRotation;
        
        private LayoutPage(final PDRectangle mediaBox, final COSStream contentStream, final COSDictionary resources, final int rotation) {
            this.overlayMediaBox = mediaBox;
            this.overlayContentStream = contentStream;
            this.overlayResources = resources;
            this.overlayRotation = rotation;
        }
    }
}
