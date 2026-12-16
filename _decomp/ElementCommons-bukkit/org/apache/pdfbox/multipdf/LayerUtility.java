// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.multipdf;

import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Iterator;
import java.util.Map;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.OutputStream;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import java.util.Set;
import org.apache.pdfbox.pdmodel.PDDocument;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class LayerUtility
{
    private static final Log LOG;
    private static final boolean DEBUG = true;
    private final PDDocument targetDoc;
    private final PDFCloneUtility cloner;
    private static final Set<String> PAGE_TO_FORM_FILTER;
    
    public LayerUtility(final PDDocument document) {
        this.targetDoc = document;
        this.cloner = new PDFCloneUtility(document);
    }
    
    public PDDocument getDocument() {
        return this.targetDoc;
    }
    
    public void wrapInSaveRestore(final PDPage page) throws IOException {
        final COSStream saveGraphicsStateStream = this.getDocument().getDocument().createCOSStream();
        final OutputStream saveStream = saveGraphicsStateStream.createOutputStream();
        saveStream.write("q\n".getBytes("ISO-8859-1"));
        saveStream.close();
        final COSStream restoreGraphicsStateStream = this.getDocument().getDocument().createCOSStream();
        final OutputStream restoreStream = restoreGraphicsStateStream.createOutputStream();
        restoreStream.write("Q\n".getBytes("ISO-8859-1"));
        restoreStream.close();
        final COSDictionary pageDictionary = page.getCOSObject();
        final COSBase contents = pageDictionary.getDictionaryObject(COSName.CONTENTS);
        if (contents instanceof COSStream) {
            final COSStream contentsStream = (COSStream)contents;
            final COSArray array = new COSArray();
            array.add(saveGraphicsStateStream);
            array.add(contentsStream);
            array.add(restoreGraphicsStateStream);
            pageDictionary.setItem(COSName.CONTENTS, array);
        }
        else {
            if (!(contents instanceof COSArray)) {
                throw new IOException("Contents are unknown type: " + contents.getClass().getName());
            }
            final COSArray contentsArray = (COSArray)contents;
            contentsArray.add(0, saveGraphicsStateStream);
            contentsArray.add(restoreGraphicsStateStream);
        }
    }
    
    public PDFormXObject importPageAsForm(final PDDocument sourceDoc, final int pageNumber) throws IOException {
        final PDPage page = sourceDoc.getPage(pageNumber);
        return this.importPageAsForm(sourceDoc, page);
    }
    
    public PDFormXObject importPageAsForm(final PDDocument sourceDoc, final PDPage page) throws IOException {
        this.importOcProperties(sourceDoc);
        final PDStream newStream = new PDStream(this.targetDoc, page.getContents(), COSName.FLATE_DECODE);
        final PDFormXObject form = new PDFormXObject(newStream);
        final PDResources pageRes = page.getResources();
        final PDResources formRes = new PDResources();
        this.cloner.cloneMerge(pageRes, formRes);
        form.setResources(formRes);
        this.transferDict(page.getCOSObject(), form.getCOSObject(), LayerUtility.PAGE_TO_FORM_FILTER, true);
        final Matrix matrix = form.getMatrix();
        final AffineTransform at = matrix.createAffineTransform();
        final PDRectangle mediaBox = page.getMediaBox();
        final PDRectangle cropBox = page.getCropBox();
        final PDRectangle viewBox = (cropBox != null) ? cropBox : mediaBox;
        final int rotation = page.getRotation();
        at.translate(mediaBox.getLowerLeftX() - viewBox.getLowerLeftX(), mediaBox.getLowerLeftY() - viewBox.getLowerLeftY());
        switch (rotation) {
            case 90: {
                at.scale(viewBox.getWidth() / viewBox.getHeight(), viewBox.getHeight() / viewBox.getWidth());
                at.translate(0.0, viewBox.getWidth());
                at.rotate(-1.5707963267948966);
                break;
            }
            case 180: {
                at.translate(viewBox.getWidth(), viewBox.getHeight());
                at.rotate(-3.141592653589793);
                break;
            }
            case 270: {
                at.scale(viewBox.getWidth() / viewBox.getHeight(), viewBox.getHeight() / viewBox.getWidth());
                at.translate(viewBox.getHeight(), 0.0);
                at.rotate(-4.71238898038469);
                break;
            }
        }
        at.translate(-viewBox.getLowerLeftX(), -viewBox.getLowerLeftY());
        if (!at.isIdentity()) {
            form.setMatrix(at);
        }
        final BoundingBox bbox = new BoundingBox();
        bbox.setLowerLeftX(viewBox.getLowerLeftX());
        bbox.setLowerLeftY(viewBox.getLowerLeftY());
        bbox.setUpperRightX(viewBox.getUpperRightX());
        bbox.setUpperRightY(viewBox.getUpperRightY());
        form.setBBox(new PDRectangle(bbox));
        return form;
    }
    
    public PDOptionalContentGroup appendFormAsLayer(final PDPage targetPage, final PDFormXObject form, final AffineTransform transform, final String layerName) throws IOException {
        final PDDocumentCatalog catalog = this.targetDoc.getDocumentCatalog();
        PDOptionalContentProperties ocprops = catalog.getOCProperties();
        if (ocprops == null) {
            ocprops = new PDOptionalContentProperties();
            catalog.setOCProperties(ocprops);
        }
        if (ocprops.hasGroup(layerName)) {
            throw new IllegalArgumentException("Optional group (layer) already exists: " + layerName);
        }
        final PDRectangle cropBox = targetPage.getCropBox();
        if ((cropBox.getLowerLeftX() < 0.0f || cropBox.getLowerLeftY() < 0.0f) && transform.isIdentity()) {
            LayerUtility.LOG.warn("Negative cropBox " + cropBox + " and identity transform may make your form invisible");
        }
        final PDOptionalContentGroup layer = new PDOptionalContentGroup(layerName);
        ocprops.addGroup(layer);
        final PDPageContentStream contentStream = new PDPageContentStream(this.targetDoc, targetPage, PDPageContentStream.AppendMode.APPEND, false);
        contentStream.beginMarkedContent(COSName.OC, layer);
        contentStream.saveGraphicsState();
        contentStream.transform(new Matrix(transform));
        contentStream.drawForm(form);
        contentStream.restoreGraphicsState();
        contentStream.endMarkedContent();
        contentStream.close();
        return layer;
    }
    
    private void transferDict(final COSDictionary orgDict, final COSDictionary targetDict, final Set<String> filter, final boolean inclusive) throws IOException {
        for (final Map.Entry<COSName, COSBase> entry : orgDict.entrySet()) {
            final COSName key = entry.getKey();
            if (inclusive && !filter.contains(key.getName())) {
                continue;
            }
            if (!inclusive && filter.contains(key.getName())) {
                continue;
            }
            targetDict.setItem(key, this.cloner.cloneForNewDocument(entry.getValue()));
        }
    }
    
    private void importOcProperties(final PDDocument srcDoc) throws IOException {
        final PDDocumentCatalog srcCatalog = srcDoc.getDocumentCatalog();
        final PDOptionalContentProperties srcOCProperties = srcCatalog.getOCProperties();
        if (srcOCProperties == null) {
            return;
        }
        final PDDocumentCatalog dstCatalog = this.targetDoc.getDocumentCatalog();
        final PDOptionalContentProperties dstOCProperties = dstCatalog.getOCProperties();
        if (dstOCProperties == null) {
            dstCatalog.setOCProperties(new PDOptionalContentProperties((COSDictionary)this.cloner.cloneForNewDocument(srcOCProperties)));
        }
        else {
            this.cloner.cloneMerge(srcOCProperties, dstOCProperties);
        }
    }
    
    static {
        LOG = LogFactory.getLog(LayerUtility.class);
        PAGE_TO_FORM_FILTER = new HashSet<String>(Arrays.asList("Group", "LastModified", "Metadata"));
    }
}
