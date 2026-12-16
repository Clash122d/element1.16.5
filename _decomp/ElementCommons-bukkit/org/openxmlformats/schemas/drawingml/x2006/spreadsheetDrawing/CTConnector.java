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
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTConnector extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctconnector3d37type");
    
    CTConnectorNonVisual getNvCxnSpPr();
    
    void setNvCxnSpPr(final CTConnectorNonVisual p0);
    
    CTConnectorNonVisual addNewNvCxnSpPr();
    
    CTShapeProperties getSpPr();
    
    void setSpPr(final CTShapeProperties p0);
    
    CTShapeProperties addNewSpPr();
    
    CTShapeStyle getStyle();
    
    boolean isSetStyle();
    
    void setStyle(final CTShapeStyle p0);
    
    CTShapeStyle addNewStyle();
    
    void unsetStyle();
    
    String getMacro();
    
    XmlString xgetMacro();
    
    boolean isSetMacro();
    
    void setMacro(final String p0);
    
    void xsetMacro(final XmlString p0);
    
    void unsetMacro();
    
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
        
        public static CTConnector newInstance() {
            return (CTConnector)getTypeLoader().newInstance(CTConnector.type, null);
        }
        
        public static CTConnector newInstance(final XmlOptions options) {
            return (CTConnector)getTypeLoader().newInstance(CTConnector.type, options);
        }
        
        public static CTConnector parse(final String xmlAsString) throws XmlException {
            return (CTConnector)getTypeLoader().parse(xmlAsString, CTConnector.type, null);
        }
        
        public static CTConnector parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTConnector)getTypeLoader().parse(xmlAsString, CTConnector.type, options);
        }
        
        public static CTConnector parse(final File file) throws XmlException, IOException {
            return (CTConnector)getTypeLoader().parse(file, CTConnector.type, null);
        }
        
        public static CTConnector parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTConnector)getTypeLoader().parse(file, CTConnector.type, options);
        }
        
        public static CTConnector parse(final URL u) throws XmlException, IOException {
            return (CTConnector)getTypeLoader().parse(u, CTConnector.type, null);
        }
        
        public static CTConnector parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTConnector)getTypeLoader().parse(u, CTConnector.type, options);
        }
        
        public static CTConnector parse(final InputStream is) throws XmlException, IOException {
            return (CTConnector)getTypeLoader().parse(is, CTConnector.type, null);
        }
        
        public static CTConnector parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTConnector)getTypeLoader().parse(is, CTConnector.type, options);
        }
        
        public static CTConnector parse(final Reader r) throws XmlException, IOException {
            return (CTConnector)getTypeLoader().parse(r, CTConnector.type, null);
        }
        
        public static CTConnector parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTConnector)getTypeLoader().parse(r, CTConnector.type, options);
        }
        
        public static CTConnector parse(final XMLStreamReader sr) throws XmlException {
            return (CTConnector)getTypeLoader().parse(sr, CTConnector.type, null);
        }
        
        public static CTConnector parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTConnector)getTypeLoader().parse(sr, CTConnector.type, options);
        }
        
        public static CTConnector parse(final Node node) throws XmlException {
            return (CTConnector)getTypeLoader().parse(node, CTConnector.type, null);
        }
        
        public static CTConnector parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTConnector)getTypeLoader().parse(node, CTConnector.type, options);
        }
        
        private Factory() {
        }
    }
}
