// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.schemas.ooxml.system.ooxml.TypeSystemHolder;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingShapeProps;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTShapeNonVisual extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctshapenonvisualb619type");
    
    CTNonVisualDrawingProps getCNvPr();
    
    void setCNvPr(final CTNonVisualDrawingProps p0);
    
    CTNonVisualDrawingProps addNewCNvPr();
    
    CTNonVisualDrawingShapeProps getCNvSpPr();
    
    void setCNvSpPr(final CTNonVisualDrawingShapeProps p0);
    
    CTNonVisualDrawingShapeProps addNewCNvSpPr();
    
    CTApplicationNonVisualDrawingProps getNvPr();
    
    void setNvPr(final CTApplicationNonVisualDrawingProps p0);
    
    CTApplicationNonVisualDrawingProps addNewNvPr();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTShapeNonVisual newInstance() {
            return (CTShapeNonVisual)getTypeLoader().newInstance(CTShapeNonVisual.type, null);
        }
        
        public static CTShapeNonVisual newInstance(final XmlOptions options) {
            return (CTShapeNonVisual)getTypeLoader().newInstance(CTShapeNonVisual.type, options);
        }
        
        public static CTShapeNonVisual parse(final String xmlAsString) throws XmlException {
            return (CTShapeNonVisual)getTypeLoader().parse(xmlAsString, CTShapeNonVisual.type, null);
        }
        
        public static CTShapeNonVisual parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTShapeNonVisual)getTypeLoader().parse(xmlAsString, CTShapeNonVisual.type, options);
        }
        
        public static CTShapeNonVisual parse(final File file) throws XmlException, IOException {
            return (CTShapeNonVisual)getTypeLoader().parse(file, CTShapeNonVisual.type, null);
        }
        
        public static CTShapeNonVisual parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeNonVisual)getTypeLoader().parse(file, CTShapeNonVisual.type, options);
        }
        
        public static CTShapeNonVisual parse(final URL u) throws XmlException, IOException {
            return (CTShapeNonVisual)getTypeLoader().parse(u, CTShapeNonVisual.type, null);
        }
        
        public static CTShapeNonVisual parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeNonVisual)getTypeLoader().parse(u, CTShapeNonVisual.type, options);
        }
        
        public static CTShapeNonVisual parse(final InputStream is) throws XmlException, IOException {
            return (CTShapeNonVisual)getTypeLoader().parse(is, CTShapeNonVisual.type, null);
        }
        
        public static CTShapeNonVisual parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeNonVisual)getTypeLoader().parse(is, CTShapeNonVisual.type, options);
        }
        
        public static CTShapeNonVisual parse(final Reader r) throws XmlException, IOException {
            return (CTShapeNonVisual)getTypeLoader().parse(r, CTShapeNonVisual.type, null);
        }
        
        public static CTShapeNonVisual parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeNonVisual)getTypeLoader().parse(r, CTShapeNonVisual.type, options);
        }
        
        public static CTShapeNonVisual parse(final XMLStreamReader sr) throws XmlException {
            return (CTShapeNonVisual)getTypeLoader().parse(sr, CTShapeNonVisual.type, null);
        }
        
        public static CTShapeNonVisual parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTShapeNonVisual)getTypeLoader().parse(sr, CTShapeNonVisual.type, options);
        }
        
        public static CTShapeNonVisual parse(final Node node) throws XmlException {
            return (CTShapeNonVisual)getTypeLoader().parse(node, CTShapeNonVisual.type, null);
        }
        
        public static CTShapeNonVisual parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTShapeNonVisual)getTypeLoader().parse(node, CTShapeNonVisual.type, options);
        }
        
        private Factory() {
        }
    }
}
