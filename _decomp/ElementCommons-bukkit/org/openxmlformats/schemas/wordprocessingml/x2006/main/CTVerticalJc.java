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

public interface CTVerticalJc extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctverticaljca439type");
    
    STVerticalJc.Enum getVal();
    
    STVerticalJc xgetVal();
    
    void setVal(final STVerticalJc.Enum p0);
    
    void xsetVal(final STVerticalJc p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTVerticalJc newInstance() {
            return (CTVerticalJc)getTypeLoader().newInstance(CTVerticalJc.type, null);
        }
        
        public static CTVerticalJc newInstance(final XmlOptions options) {
            return (CTVerticalJc)getTypeLoader().newInstance(CTVerticalJc.type, options);
        }
        
        public static CTVerticalJc parse(final String xmlAsString) throws XmlException {
            return (CTVerticalJc)getTypeLoader().parse(xmlAsString, CTVerticalJc.type, null);
        }
        
        public static CTVerticalJc parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTVerticalJc)getTypeLoader().parse(xmlAsString, CTVerticalJc.type, options);
        }
        
        public static CTVerticalJc parse(final File file) throws XmlException, IOException {
            return (CTVerticalJc)getTypeLoader().parse(file, CTVerticalJc.type, null);
        }
        
        public static CTVerticalJc parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTVerticalJc)getTypeLoader().parse(file, CTVerticalJc.type, options);
        }
        
        public static CTVerticalJc parse(final URL u) throws XmlException, IOException {
            return (CTVerticalJc)getTypeLoader().parse(u, CTVerticalJc.type, null);
        }
        
        public static CTVerticalJc parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTVerticalJc)getTypeLoader().parse(u, CTVerticalJc.type, options);
        }
        
        public static CTVerticalJc parse(final InputStream is) throws XmlException, IOException {
            return (CTVerticalJc)getTypeLoader().parse(is, CTVerticalJc.type, null);
        }
        
        public static CTVerticalJc parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTVerticalJc)getTypeLoader().parse(is, CTVerticalJc.type, options);
        }
        
        public static CTVerticalJc parse(final Reader r) throws XmlException, IOException {
            return (CTVerticalJc)getTypeLoader().parse(r, CTVerticalJc.type, null);
        }
        
        public static CTVerticalJc parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTVerticalJc)getTypeLoader().parse(r, CTVerticalJc.type, options);
        }
        
        public static CTVerticalJc parse(final XMLStreamReader sr) throws XmlException {
            return (CTVerticalJc)getTypeLoader().parse(sr, CTVerticalJc.type, null);
        }
        
        public static CTVerticalJc parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTVerticalJc)getTypeLoader().parse(sr, CTVerticalJc.type, options);
        }
        
        public static CTVerticalJc parse(final Node node) throws XmlException {
            return (CTVerticalJc)getTypeLoader().parse(node, CTVerticalJc.type, null);
        }
        
        public static CTVerticalJc parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTVerticalJc)getTypeLoader().parse(node, CTVerticalJc.type, options);
        }
        
        private Factory() {
        }
    }
}
