// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTMarker extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctmarkera682type");
    
    CTMarkerStyle getSymbol();
    
    boolean isSetSymbol();
    
    void setSymbol(final CTMarkerStyle p0);
    
    CTMarkerStyle addNewSymbol();
    
    void unsetSymbol();
    
    CTMarkerSize getSize();
    
    boolean isSetSize();
    
    void setSize(final CTMarkerSize p0);
    
    CTMarkerSize addNewSize();
    
    void unsetSize();
    
    CTShapeProperties getSpPr();
    
    boolean isSetSpPr();
    
    void setSpPr(final CTShapeProperties p0);
    
    CTShapeProperties addNewSpPr();
    
    void unsetSpPr();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTMarker newInstance() {
            return (CTMarker)getTypeLoader().newInstance(CTMarker.type, null);
        }
        
        public static CTMarker newInstance(final XmlOptions options) {
            return (CTMarker)getTypeLoader().newInstance(CTMarker.type, options);
        }
        
        public static CTMarker parse(final String xmlAsString) throws XmlException {
            return (CTMarker)getTypeLoader().parse(xmlAsString, CTMarker.type, null);
        }
        
        public static CTMarker parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTMarker)getTypeLoader().parse(xmlAsString, CTMarker.type, options);
        }
        
        public static CTMarker parse(final File file) throws XmlException, IOException {
            return (CTMarker)getTypeLoader().parse(file, CTMarker.type, null);
        }
        
        public static CTMarker parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTMarker)getTypeLoader().parse(file, CTMarker.type, options);
        }
        
        public static CTMarker parse(final URL u) throws XmlException, IOException {
            return (CTMarker)getTypeLoader().parse(u, CTMarker.type, null);
        }
        
        public static CTMarker parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTMarker)getTypeLoader().parse(u, CTMarker.type, options);
        }
        
        public static CTMarker parse(final InputStream is) throws XmlException, IOException {
            return (CTMarker)getTypeLoader().parse(is, CTMarker.type, null);
        }
        
        public static CTMarker parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTMarker)getTypeLoader().parse(is, CTMarker.type, options);
        }
        
        public static CTMarker parse(final Reader r) throws XmlException, IOException {
            return (CTMarker)getTypeLoader().parse(r, CTMarker.type, null);
        }
        
        public static CTMarker parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTMarker)getTypeLoader().parse(r, CTMarker.type, options);
        }
        
        public static CTMarker parse(final XMLStreamReader sr) throws XmlException {
            return (CTMarker)getTypeLoader().parse(sr, CTMarker.type, null);
        }
        
        public static CTMarker parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTMarker)getTypeLoader().parse(sr, CTMarker.type, options);
        }
        
        public static CTMarker parse(final Node node) throws XmlException {
            return (CTMarker)getTypeLoader().parse(node, CTMarker.type, null);
        }
        
        public static CTMarker parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTMarker)getTypeLoader().parse(node, CTMarker.type, options);
        }
        
        private Factory() {
        }
    }
}
