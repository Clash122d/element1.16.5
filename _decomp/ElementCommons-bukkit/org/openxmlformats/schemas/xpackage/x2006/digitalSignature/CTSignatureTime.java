// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.xpackage.x2006.digitalSignature;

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

public interface CTSignatureTime extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsignaturetime461dtype");
    
    String getFormat();
    
    STFormat xgetFormat();
    
    void setFormat(final String p0);
    
    void xsetFormat(final STFormat p0);
    
    String getValue();
    
    STValue xgetValue();
    
    void setValue(final String p0);
    
    void xsetValue(final STValue p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSignatureTime newInstance() {
            return (CTSignatureTime)getTypeLoader().newInstance(CTSignatureTime.type, null);
        }
        
        public static CTSignatureTime newInstance(final XmlOptions options) {
            return (CTSignatureTime)getTypeLoader().newInstance(CTSignatureTime.type, options);
        }
        
        public static CTSignatureTime parse(final String xmlAsString) throws XmlException {
            return (CTSignatureTime)getTypeLoader().parse(xmlAsString, CTSignatureTime.type, null);
        }
        
        public static CTSignatureTime parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSignatureTime)getTypeLoader().parse(xmlAsString, CTSignatureTime.type, options);
        }
        
        public static CTSignatureTime parse(final File file) throws XmlException, IOException {
            return (CTSignatureTime)getTypeLoader().parse(file, CTSignatureTime.type, null);
        }
        
        public static CTSignatureTime parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSignatureTime)getTypeLoader().parse(file, CTSignatureTime.type, options);
        }
        
        public static CTSignatureTime parse(final URL u) throws XmlException, IOException {
            return (CTSignatureTime)getTypeLoader().parse(u, CTSignatureTime.type, null);
        }
        
        public static CTSignatureTime parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSignatureTime)getTypeLoader().parse(u, CTSignatureTime.type, options);
        }
        
        public static CTSignatureTime parse(final InputStream is) throws XmlException, IOException {
            return (CTSignatureTime)getTypeLoader().parse(is, CTSignatureTime.type, null);
        }
        
        public static CTSignatureTime parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSignatureTime)getTypeLoader().parse(is, CTSignatureTime.type, options);
        }
        
        public static CTSignatureTime parse(final Reader r) throws XmlException, IOException {
            return (CTSignatureTime)getTypeLoader().parse(r, CTSignatureTime.type, null);
        }
        
        public static CTSignatureTime parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSignatureTime)getTypeLoader().parse(r, CTSignatureTime.type, options);
        }
        
        public static CTSignatureTime parse(final XMLStreamReader sr) throws XmlException {
            return (CTSignatureTime)getTypeLoader().parse(sr, CTSignatureTime.type, null);
        }
        
        public static CTSignatureTime parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSignatureTime)getTypeLoader().parse(sr, CTSignatureTime.type, options);
        }
        
        public static CTSignatureTime parse(final Node node) throws XmlException {
            return (CTSignatureTime)getTypeLoader().parse(node, CTSignatureTime.type, null);
        }
        
        public static CTSignatureTime parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSignatureTime)getTypeLoader().parse(node, CTSignatureTime.type, options);
        }
        
        private Factory() {
        }
    }
}
