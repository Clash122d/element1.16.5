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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTJc extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctjc158ftype");
    
    STJc.Enum getVal();
    
    STJc xgetVal();
    
    void setVal(final STJc.Enum p0);
    
    void xsetVal(final STJc p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTJc newInstance() {
            return (CTJc)getTypeLoader().newInstance(CTJc.type, null);
        }
        
        public static CTJc newInstance(final XmlOptions options) {
            return (CTJc)getTypeLoader().newInstance(CTJc.type, options);
        }
        
        public static CTJc parse(final String xmlAsString) throws XmlException {
            return (CTJc)getTypeLoader().parse(xmlAsString, CTJc.type, null);
        }
        
        public static CTJc parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTJc)getTypeLoader().parse(xmlAsString, CTJc.type, options);
        }
        
        public static CTJc parse(final File file) throws XmlException, IOException {
            return (CTJc)getTypeLoader().parse(file, CTJc.type, null);
        }
        
        public static CTJc parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTJc)getTypeLoader().parse(file, CTJc.type, options);
        }
        
        public static CTJc parse(final URL u) throws XmlException, IOException {
            return (CTJc)getTypeLoader().parse(u, CTJc.type, null);
        }
        
        public static CTJc parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTJc)getTypeLoader().parse(u, CTJc.type, options);
        }
        
        public static CTJc parse(final InputStream is) throws XmlException, IOException {
            return (CTJc)getTypeLoader().parse(is, CTJc.type, null);
        }
        
        public static CTJc parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTJc)getTypeLoader().parse(is, CTJc.type, options);
        }
        
        public static CTJc parse(final Reader r) throws XmlException, IOException {
            return (CTJc)getTypeLoader().parse(r, CTJc.type, null);
        }
        
        public static CTJc parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTJc)getTypeLoader().parse(r, CTJc.type, options);
        }
        
        public static CTJc parse(final XMLStreamReader sr) throws XmlException {
            return (CTJc)getTypeLoader().parse(sr, CTJc.type, null);
        }
        
        public static CTJc parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTJc)getTypeLoader().parse(sr, CTJc.type, options);
        }
        
        public static CTJc parse(final Node node) throws XmlException {
            return (CTJc)getTypeLoader().parse(node, CTJc.type, null);
        }
        
        public static CTJc parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTJc)getTypeLoader().parse(node, CTJc.type, options);
        }
        
        private Factory() {
        }
    }
}
