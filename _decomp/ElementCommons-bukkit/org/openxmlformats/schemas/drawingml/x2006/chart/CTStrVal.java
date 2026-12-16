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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTStrVal extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctstrval86cctype");
    
    String getV();
    
    STXstring xgetV();
    
    void setV(final String p0);
    
    void xsetV(final STXstring p0);
    
    long getIdx();
    
    XmlUnsignedInt xgetIdx();
    
    void setIdx(final long p0);
    
    void xsetIdx(final XmlUnsignedInt p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTStrVal newInstance() {
            return (CTStrVal)getTypeLoader().newInstance(CTStrVal.type, null);
        }
        
        public static CTStrVal newInstance(final XmlOptions options) {
            return (CTStrVal)getTypeLoader().newInstance(CTStrVal.type, options);
        }
        
        public static CTStrVal parse(final String xmlAsString) throws XmlException {
            return (CTStrVal)getTypeLoader().parse(xmlAsString, CTStrVal.type, null);
        }
        
        public static CTStrVal parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTStrVal)getTypeLoader().parse(xmlAsString, CTStrVal.type, options);
        }
        
        public static CTStrVal parse(final File file) throws XmlException, IOException {
            return (CTStrVal)getTypeLoader().parse(file, CTStrVal.type, null);
        }
        
        public static CTStrVal parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTStrVal)getTypeLoader().parse(file, CTStrVal.type, options);
        }
        
        public static CTStrVal parse(final URL u) throws XmlException, IOException {
            return (CTStrVal)getTypeLoader().parse(u, CTStrVal.type, null);
        }
        
        public static CTStrVal parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTStrVal)getTypeLoader().parse(u, CTStrVal.type, options);
        }
        
        public static CTStrVal parse(final InputStream is) throws XmlException, IOException {
            return (CTStrVal)getTypeLoader().parse(is, CTStrVal.type, null);
        }
        
        public static CTStrVal parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTStrVal)getTypeLoader().parse(is, CTStrVal.type, options);
        }
        
        public static CTStrVal parse(final Reader r) throws XmlException, IOException {
            return (CTStrVal)getTypeLoader().parse(r, CTStrVal.type, null);
        }
        
        public static CTStrVal parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTStrVal)getTypeLoader().parse(r, CTStrVal.type, options);
        }
        
        public static CTStrVal parse(final XMLStreamReader sr) throws XmlException {
            return (CTStrVal)getTypeLoader().parse(sr, CTStrVal.type, null);
        }
        
        public static CTStrVal parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTStrVal)getTypeLoader().parse(sr, CTStrVal.type, options);
        }
        
        public static CTStrVal parse(final Node node) throws XmlException {
            return (CTStrVal)getTypeLoader().parse(node, CTStrVal.type, null);
        }
        
        public static CTStrVal parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTStrVal)getTypeLoader().parse(node, CTStrVal.type, options);
        }
        
        private Factory() {
        }
    }
}
