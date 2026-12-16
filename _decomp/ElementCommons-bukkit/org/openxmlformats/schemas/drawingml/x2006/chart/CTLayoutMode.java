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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTLayoutMode extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlayoutmode53eftype");
    
    STLayoutMode.Enum getVal();
    
    STLayoutMode xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STLayoutMode.Enum p0);
    
    void xsetVal(final STLayoutMode p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLayoutMode newInstance() {
            return (CTLayoutMode)getTypeLoader().newInstance(CTLayoutMode.type, null);
        }
        
        public static CTLayoutMode newInstance(final XmlOptions options) {
            return (CTLayoutMode)getTypeLoader().newInstance(CTLayoutMode.type, options);
        }
        
        public static CTLayoutMode parse(final String xmlAsString) throws XmlException {
            return (CTLayoutMode)getTypeLoader().parse(xmlAsString, CTLayoutMode.type, null);
        }
        
        public static CTLayoutMode parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLayoutMode)getTypeLoader().parse(xmlAsString, CTLayoutMode.type, options);
        }
        
        public static CTLayoutMode parse(final File file) throws XmlException, IOException {
            return (CTLayoutMode)getTypeLoader().parse(file, CTLayoutMode.type, null);
        }
        
        public static CTLayoutMode parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLayoutMode)getTypeLoader().parse(file, CTLayoutMode.type, options);
        }
        
        public static CTLayoutMode parse(final URL u) throws XmlException, IOException {
            return (CTLayoutMode)getTypeLoader().parse(u, CTLayoutMode.type, null);
        }
        
        public static CTLayoutMode parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLayoutMode)getTypeLoader().parse(u, CTLayoutMode.type, options);
        }
        
        public static CTLayoutMode parse(final InputStream is) throws XmlException, IOException {
            return (CTLayoutMode)getTypeLoader().parse(is, CTLayoutMode.type, null);
        }
        
        public static CTLayoutMode parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLayoutMode)getTypeLoader().parse(is, CTLayoutMode.type, options);
        }
        
        public static CTLayoutMode parse(final Reader r) throws XmlException, IOException {
            return (CTLayoutMode)getTypeLoader().parse(r, CTLayoutMode.type, null);
        }
        
        public static CTLayoutMode parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLayoutMode)getTypeLoader().parse(r, CTLayoutMode.type, options);
        }
        
        public static CTLayoutMode parse(final XMLStreamReader sr) throws XmlException {
            return (CTLayoutMode)getTypeLoader().parse(sr, CTLayoutMode.type, null);
        }
        
        public static CTLayoutMode parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLayoutMode)getTypeLoader().parse(sr, CTLayoutMode.type, options);
        }
        
        public static CTLayoutMode parse(final Node node) throws XmlException {
            return (CTLayoutMode)getTypeLoader().parse(node, CTLayoutMode.type, null);
        }
        
        public static CTLayoutMode parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLayoutMode)getTypeLoader().parse(node, CTLayoutMode.type, options);
        }
        
        private Factory() {
        }
    }
}
