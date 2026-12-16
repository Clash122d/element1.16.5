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
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTx extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttx9678type");
    
    CTStrRef getStrRef();
    
    boolean isSetStrRef();
    
    void setStrRef(final CTStrRef p0);
    
    CTStrRef addNewStrRef();
    
    void unsetStrRef();
    
    CTTextBody getRich();
    
    boolean isSetRich();
    
    void setRich(final CTTextBody p0);
    
    CTTextBody addNewRich();
    
    void unsetRich();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTx newInstance() {
            return (CTTx)getTypeLoader().newInstance(CTTx.type, null);
        }
        
        public static CTTx newInstance(final XmlOptions options) {
            return (CTTx)getTypeLoader().newInstance(CTTx.type, options);
        }
        
        public static CTTx parse(final String xmlAsString) throws XmlException {
            return (CTTx)getTypeLoader().parse(xmlAsString, CTTx.type, null);
        }
        
        public static CTTx parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTx)getTypeLoader().parse(xmlAsString, CTTx.type, options);
        }
        
        public static CTTx parse(final File file) throws XmlException, IOException {
            return (CTTx)getTypeLoader().parse(file, CTTx.type, null);
        }
        
        public static CTTx parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTx)getTypeLoader().parse(file, CTTx.type, options);
        }
        
        public static CTTx parse(final URL u) throws XmlException, IOException {
            return (CTTx)getTypeLoader().parse(u, CTTx.type, null);
        }
        
        public static CTTx parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTx)getTypeLoader().parse(u, CTTx.type, options);
        }
        
        public static CTTx parse(final InputStream is) throws XmlException, IOException {
            return (CTTx)getTypeLoader().parse(is, CTTx.type, null);
        }
        
        public static CTTx parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTx)getTypeLoader().parse(is, CTTx.type, options);
        }
        
        public static CTTx parse(final Reader r) throws XmlException, IOException {
            return (CTTx)getTypeLoader().parse(r, CTTx.type, null);
        }
        
        public static CTTx parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTx)getTypeLoader().parse(r, CTTx.type, options);
        }
        
        public static CTTx parse(final XMLStreamReader sr) throws XmlException {
            return (CTTx)getTypeLoader().parse(sr, CTTx.type, null);
        }
        
        public static CTTx parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTx)getTypeLoader().parse(sr, CTTx.type, options);
        }
        
        public static CTTx parse(final Node node) throws XmlException {
            return (CTTx)getTypeLoader().parse(node, CTTx.type, null);
        }
        
        public static CTTx parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTx)getTypeLoader().parse(node, CTTx.type, options);
        }
        
        private Factory() {
        }
    }
}
