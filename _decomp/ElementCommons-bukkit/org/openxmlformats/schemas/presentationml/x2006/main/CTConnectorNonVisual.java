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
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualConnectorProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTConnectorNonVisual extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctconnectornonvisual0f45type");
    
    CTNonVisualDrawingProps getCNvPr();
    
    void setCNvPr(final CTNonVisualDrawingProps p0);
    
    CTNonVisualDrawingProps addNewCNvPr();
    
    CTNonVisualConnectorProperties getCNvCxnSpPr();
    
    void setCNvCxnSpPr(final CTNonVisualConnectorProperties p0);
    
    CTNonVisualConnectorProperties addNewCNvCxnSpPr();
    
    CTApplicationNonVisualDrawingProps getNvPr();
    
    void setNvPr(final CTApplicationNonVisualDrawingProps p0);
    
    CTApplicationNonVisualDrawingProps addNewNvPr();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTConnectorNonVisual newInstance() {
            return (CTConnectorNonVisual)getTypeLoader().newInstance(CTConnectorNonVisual.type, null);
        }
        
        public static CTConnectorNonVisual newInstance(final XmlOptions options) {
            return (CTConnectorNonVisual)getTypeLoader().newInstance(CTConnectorNonVisual.type, options);
        }
        
        public static CTConnectorNonVisual parse(final String xmlAsString) throws XmlException {
            return (CTConnectorNonVisual)getTypeLoader().parse(xmlAsString, CTConnectorNonVisual.type, null);
        }
        
        public static CTConnectorNonVisual parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTConnectorNonVisual)getTypeLoader().parse(xmlAsString, CTConnectorNonVisual.type, options);
        }
        
        public static CTConnectorNonVisual parse(final File file) throws XmlException, IOException {
            return (CTConnectorNonVisual)getTypeLoader().parse(file, CTConnectorNonVisual.type, null);
        }
        
        public static CTConnectorNonVisual parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTConnectorNonVisual)getTypeLoader().parse(file, CTConnectorNonVisual.type, options);
        }
        
        public static CTConnectorNonVisual parse(final URL u) throws XmlException, IOException {
            return (CTConnectorNonVisual)getTypeLoader().parse(u, CTConnectorNonVisual.type, null);
        }
        
        public static CTConnectorNonVisual parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTConnectorNonVisual)getTypeLoader().parse(u, CTConnectorNonVisual.type, options);
        }
        
        public static CTConnectorNonVisual parse(final InputStream is) throws XmlException, IOException {
            return (CTConnectorNonVisual)getTypeLoader().parse(is, CTConnectorNonVisual.type, null);
        }
        
        public static CTConnectorNonVisual parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTConnectorNonVisual)getTypeLoader().parse(is, CTConnectorNonVisual.type, options);
        }
        
        public static CTConnectorNonVisual parse(final Reader r) throws XmlException, IOException {
            return (CTConnectorNonVisual)getTypeLoader().parse(r, CTConnectorNonVisual.type, null);
        }
        
        public static CTConnectorNonVisual parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTConnectorNonVisual)getTypeLoader().parse(r, CTConnectorNonVisual.type, options);
        }
        
        public static CTConnectorNonVisual parse(final XMLStreamReader sr) throws XmlException {
            return (CTConnectorNonVisual)getTypeLoader().parse(sr, CTConnectorNonVisual.type, null);
        }
        
        public static CTConnectorNonVisual parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTConnectorNonVisual)getTypeLoader().parse(sr, CTConnectorNonVisual.type, options);
        }
        
        public static CTConnectorNonVisual parse(final Node node) throws XmlException {
            return (CTConnectorNonVisual)getTypeLoader().parse(node, CTConnectorNonVisual.type, null);
        }
        
        public static CTConnectorNonVisual parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTConnectorNonVisual)getTypeLoader().parse(node, CTConnectorNonVisual.type, options);
        }
        
        private Factory() {
        }
    }
}
