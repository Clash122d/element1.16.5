// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTString extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctstring9c37type");
    
    String getVal();
    
    STString xgetVal();
    
    void setVal(final String p0);
    
    void xsetVal(final STString p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTString newInstance() {
            return (CTString)getTypeLoader().newInstance(CTString.type, null);
        }
        
        public static CTString newInstance(final XmlOptions options) {
            return (CTString)getTypeLoader().newInstance(CTString.type, options);
        }
        
        public static CTString parse(final String xmlAsString) throws XmlException {
            return (CTString)getTypeLoader().parse(xmlAsString, CTString.type, null);
        }
        
        public static CTString parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTString)getTypeLoader().parse(xmlAsString, CTString.type, options);
        }
        
        public static CTString parse(final File file) throws XmlException, IOException {
            return (CTString)getTypeLoader().parse(file, CTString.type, null);
        }
        
        public static CTString parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTString)getTypeLoader().parse(file, CTString.type, options);
        }
        
        public static CTString parse(final URL u) throws XmlException, IOException {
            return (CTString)getTypeLoader().parse(u, CTString.type, null);
        }
        
        public static CTString parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTString)getTypeLoader().parse(u, CTString.type, options);
        }
        
        public static CTString parse(final InputStream is) throws XmlException, IOException {
            return (CTString)getTypeLoader().parse(is, CTString.type, null);
        }
        
        public static CTString parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTString)getTypeLoader().parse(is, CTString.type, options);
        }
        
        public static CTString parse(final Reader r) throws XmlException, IOException {
            return (CTString)getTypeLoader().parse(r, CTString.type, null);
        }
        
        public static CTString parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTString)getTypeLoader().parse(r, CTString.type, options);
        }
        
        public static CTString parse(final XMLStreamReader sr) throws XmlException {
            return (CTString)getTypeLoader().parse(sr, CTString.type, null);
        }
        
        public static CTString parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTString)getTypeLoader().parse(sr, CTString.type, options);
        }
        
        public static CTString parse(final Node node) throws XmlException {
            return (CTString)getTypeLoader().parse(node, CTString.type, null);
        }
        
        public static CTString parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTString)getTypeLoader().parse(node, CTString.type, options);
        }
        
        private Factory() {
        }
    }
}
