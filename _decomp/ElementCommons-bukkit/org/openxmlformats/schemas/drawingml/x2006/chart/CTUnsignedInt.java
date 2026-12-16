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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTUnsignedInt extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctunsignedinte8ectype");
    
    long getVal();
    
    XmlUnsignedInt xgetVal();
    
    void setVal(final long p0);
    
    void xsetVal(final XmlUnsignedInt p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTUnsignedInt newInstance() {
            return (CTUnsignedInt)getTypeLoader().newInstance(CTUnsignedInt.type, null);
        }
        
        public static CTUnsignedInt newInstance(final XmlOptions options) {
            return (CTUnsignedInt)getTypeLoader().newInstance(CTUnsignedInt.type, options);
        }
        
        public static CTUnsignedInt parse(final String xmlAsString) throws XmlException {
            return (CTUnsignedInt)getTypeLoader().parse(xmlAsString, CTUnsignedInt.type, null);
        }
        
        public static CTUnsignedInt parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTUnsignedInt)getTypeLoader().parse(xmlAsString, CTUnsignedInt.type, options);
        }
        
        public static CTUnsignedInt parse(final File file) throws XmlException, IOException {
            return (CTUnsignedInt)getTypeLoader().parse(file, CTUnsignedInt.type, null);
        }
        
        public static CTUnsignedInt parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTUnsignedInt)getTypeLoader().parse(file, CTUnsignedInt.type, options);
        }
        
        public static CTUnsignedInt parse(final URL u) throws XmlException, IOException {
            return (CTUnsignedInt)getTypeLoader().parse(u, CTUnsignedInt.type, null);
        }
        
        public static CTUnsignedInt parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTUnsignedInt)getTypeLoader().parse(u, CTUnsignedInt.type, options);
        }
        
        public static CTUnsignedInt parse(final InputStream is) throws XmlException, IOException {
            return (CTUnsignedInt)getTypeLoader().parse(is, CTUnsignedInt.type, null);
        }
        
        public static CTUnsignedInt parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTUnsignedInt)getTypeLoader().parse(is, CTUnsignedInt.type, options);
        }
        
        public static CTUnsignedInt parse(final Reader r) throws XmlException, IOException {
            return (CTUnsignedInt)getTypeLoader().parse(r, CTUnsignedInt.type, null);
        }
        
        public static CTUnsignedInt parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTUnsignedInt)getTypeLoader().parse(r, CTUnsignedInt.type, options);
        }
        
        public static CTUnsignedInt parse(final XMLStreamReader sr) throws XmlException {
            return (CTUnsignedInt)getTypeLoader().parse(sr, CTUnsignedInt.type, null);
        }
        
        public static CTUnsignedInt parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTUnsignedInt)getTypeLoader().parse(sr, CTUnsignedInt.type, options);
        }
        
        public static CTUnsignedInt parse(final Node node) throws XmlException {
            return (CTUnsignedInt)getTypeLoader().parse(node, CTUnsignedInt.type, null);
        }
        
        public static CTUnsignedInt parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTUnsignedInt)getTypeLoader().parse(node, CTUnsignedInt.type, options);
        }
        
        private Factory() {
        }
    }
}
