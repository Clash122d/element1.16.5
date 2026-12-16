// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing;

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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTShape extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctshapee40btype");
    
    CTShapeNonVisual getNvSpPr();
    
    void setNvSpPr(final CTShapeNonVisual p0);
    
    CTShapeNonVisual addNewNvSpPr();
    
    CTShapeProperties getSpPr();
    
    void setSpPr(final CTShapeProperties p0);
    
    CTShapeProperties addNewSpPr();
    
    CTShapeStyle getStyle();
    
    boolean isSetStyle();
    
    void setStyle(final CTShapeStyle p0);
    
    CTShapeStyle addNewStyle();
    
    void unsetStyle();
    
    CTTextBody getTxBody();
    
    boolean isSetTxBody();
    
    void setTxBody(final CTTextBody p0);
    
    CTTextBody addNewTxBody();
    
    void unsetTxBody();
    
    String getMacro();
    
    XmlString xgetMacro();
    
    boolean isSetMacro();
    
    void setMacro(final String p0);
    
    void xsetMacro(final XmlString p0);
    
    void unsetMacro();
    
    String getTextlink();
    
    XmlString xgetTextlink();
    
    boolean isSetTextlink();
    
    void setTextlink(final String p0);
    
    void xsetTextlink(final XmlString p0);
    
    void unsetTextlink();
    
    boolean getFLocksText();
    
    XmlBoolean xgetFLocksText();
    
    boolean isSetFLocksText();
    
    void setFLocksText(final boolean p0);
    
    void xsetFLocksText(final XmlBoolean p0);
    
    void unsetFLocksText();
    
    boolean getFPublished();
    
    XmlBoolean xgetFPublished();
    
    boolean isSetFPublished();
    
    void setFPublished(final boolean p0);
    
    void xsetFPublished(final XmlBoolean p0);
    
    void unsetFPublished();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTShape newInstance() {
            return (CTShape)getTypeLoader().newInstance(CTShape.type, null);
        }
        
        public static CTShape newInstance(final XmlOptions options) {
            return (CTShape)getTypeLoader().newInstance(CTShape.type, options);
        }
        
        public static CTShape parse(final String xmlAsString) throws XmlException {
            return (CTShape)getTypeLoader().parse(xmlAsString, CTShape.type, null);
        }
        
        public static CTShape parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTShape)getTypeLoader().parse(xmlAsString, CTShape.type, options);
        }
        
        public static CTShape parse(final File file) throws XmlException, IOException {
            return (CTShape)getTypeLoader().parse(file, CTShape.type, null);
        }
        
        public static CTShape parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTShape)getTypeLoader().parse(file, CTShape.type, options);
        }
        
        public static CTShape parse(final URL u) throws XmlException, IOException {
            return (CTShape)getTypeLoader().parse(u, CTShape.type, null);
        }
        
        public static CTShape parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTShape)getTypeLoader().parse(u, CTShape.type, options);
        }
        
        public static CTShape parse(final InputStream is) throws XmlException, IOException {
            return (CTShape)getTypeLoader().parse(is, CTShape.type, null);
        }
        
        public static CTShape parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTShape)getTypeLoader().parse(is, CTShape.type, options);
        }
        
        public static CTShape parse(final Reader r) throws XmlException, IOException {
            return (CTShape)getTypeLoader().parse(r, CTShape.type, null);
        }
        
        public static CTShape parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTShape)getTypeLoader().parse(r, CTShape.type, options);
        }
        
        public static CTShape parse(final XMLStreamReader sr) throws XmlException {
            return (CTShape)getTypeLoader().parse(sr, CTShape.type, null);
        }
        
        public static CTShape parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTShape)getTypeLoader().parse(sr, CTShape.type, options);
        }
        
        public static CTShape parse(final Node node) throws XmlException {
            return (CTShape)getTypeLoader().parse(node, CTShape.type, null);
        }
        
        public static CTShape parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTShape)getTypeLoader().parse(node, CTShape.type, options);
        }
        
        private Factory() {
        }
    }
}
