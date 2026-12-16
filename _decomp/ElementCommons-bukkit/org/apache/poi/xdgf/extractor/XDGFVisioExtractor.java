// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xdgf.extractor;

import java.io.Closeable;
import org.apache.poi.ooxml.POIXMLDocument;
import java.util.Iterator;
import org.apache.poi.xdgf.usermodel.shape.ShapeVisitor;
import org.apache.poi.xdgf.usermodel.XDGFPage;
import org.apache.poi.xdgf.usermodel.shape.ShapeTextVisitor;
import java.io.IOException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.xdgf.usermodel.XmlVisioDocument;
import org.apache.poi.ooxml.extractor.POIXMLTextExtractor;

public class XDGFVisioExtractor implements POIXMLTextExtractor
{
    protected final XmlVisioDocument document;
    private boolean doCloseFilesystem;
    
    public XDGFVisioExtractor(final XmlVisioDocument document) {
        this.doCloseFilesystem = true;
        this.document = document;
    }
    
    public XDGFVisioExtractor(final OPCPackage openPackage) throws IOException {
        this(new XmlVisioDocument(openPackage));
    }
    
    @Override
    public String getText() {
        final ShapeTextVisitor visitor = new ShapeTextVisitor();
        for (final XDGFPage page : this.document.getPages()) {
            page.getContent().visitShapes(visitor);
        }
        return visitor.getText();
    }
    
    @Override
    public XmlVisioDocument getDocument() {
        return this.document;
    }
    
    @Override
    public void setCloseFilesystem(final boolean doCloseFilesystem) {
        this.doCloseFilesystem = doCloseFilesystem;
    }
    
    @Override
    public boolean isCloseFilesystem() {
        return this.doCloseFilesystem;
    }
    
    @Override
    public XmlVisioDocument getFilesystem() {
        return this.document;
    }
}
