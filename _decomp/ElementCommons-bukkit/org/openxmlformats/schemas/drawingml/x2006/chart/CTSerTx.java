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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSerTx extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsertxd722type");
    
    CTStrRef getStrRef();
    
    boolean isSetStrRef();
    
    void setStrRef(final CTStrRef p0);
    
    CTStrRef addNewStrRef();
    
    void unsetStrRef();
    
    String getV();
    
    STXstring xgetV();
    
    boolean isSetV();
    
    void setV(final String p0);
    
    void xsetV(final STXstring p0);
    
    void unsetV();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSerTx newInstance() {
            return (CTSerTx)getTypeLoader().newInstance(CTSerTx.type, null);
        }
        
        public static CTSerTx newInstance(final XmlOptions options) {
            return (CTSerTx)getTypeLoader().newInstance(CTSerTx.type, options);
        }
        
        public static CTSerTx parse(final String xmlAsString) throws XmlException {
            return (CTSerTx)getTypeLoader().parse(xmlAsString, CTSerTx.type, null);
        }
        
        public static CTSerTx parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSerTx)getTypeLoader().parse(xmlAsString, CTSerTx.type, options);
        }
        
        public static CTSerTx parse(final File file) throws XmlException, IOException {
            return (CTSerTx)getTypeLoader().parse(file, CTSerTx.type, null);
        }
        
        public static CTSerTx parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSerTx)getTypeLoader().parse(file, CTSerTx.type, options);
        }
        
        public static CTSerTx parse(final URL u) throws XmlException, IOException {
            return (CTSerTx)getTypeLoader().parse(u, CTSerTx.type, null);
        }
        
        public static CTSerTx parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSerTx)getTypeLoader().parse(u, CTSerTx.type, options);
        }
        
        public static CTSerTx parse(final InputStream is) throws XmlException, IOException {
            return (CTSerTx)getTypeLoader().parse(is, CTSerTx.type, null);
        }
        
        public static CTSerTx parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSerTx)getTypeLoader().parse(is, CTSerTx.type, options);
        }
        
        public static CTSerTx parse(final Reader r) throws XmlException, IOException {
            return (CTSerTx)getTypeLoader().parse(r, CTSerTx.type, null);
        }
        
        public static CTSerTx parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSerTx)getTypeLoader().parse(r, CTSerTx.type, options);
        }
        
        public static CTSerTx parse(final XMLStreamReader sr) throws XmlException {
            return (CTSerTx)getTypeLoader().parse(sr, CTSerTx.type, null);
        }
        
        public static CTSerTx parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSerTx)getTypeLoader().parse(sr, CTSerTx.type, options);
        }
        
        public static CTSerTx parse(final Node node) throws XmlException {
            return (CTSerTx)getTypeLoader().parse(node, CTSerTx.type, null);
        }
        
        public static CTSerTx parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSerTx)getTypeLoader().parse(node, CTSerTx.type, options);
        }
        
        private Factory() {
        }
    }
}
