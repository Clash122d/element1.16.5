// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface CTFontFamily extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfontfamily685ctype");
    
    int getVal();
    
    STFontFamily xgetVal();
    
    void setVal(final int p0);
    
    void xsetVal(final STFontFamily p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFontFamily newInstance() {
            return (CTFontFamily)getTypeLoader().newInstance(CTFontFamily.type, null);
        }
        
        public static CTFontFamily newInstance(final XmlOptions options) {
            return (CTFontFamily)getTypeLoader().newInstance(CTFontFamily.type, options);
        }
        
        public static CTFontFamily parse(final String xmlAsString) throws XmlException {
            return (CTFontFamily)getTypeLoader().parse(xmlAsString, CTFontFamily.type, null);
        }
        
        public static CTFontFamily parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFontFamily)getTypeLoader().parse(xmlAsString, CTFontFamily.type, options);
        }
        
        public static CTFontFamily parse(final File file) throws XmlException, IOException {
            return (CTFontFamily)getTypeLoader().parse(file, CTFontFamily.type, null);
        }
        
        public static CTFontFamily parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFontFamily)getTypeLoader().parse(file, CTFontFamily.type, options);
        }
        
        public static CTFontFamily parse(final URL u) throws XmlException, IOException {
            return (CTFontFamily)getTypeLoader().parse(u, CTFontFamily.type, null);
        }
        
        public static CTFontFamily parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFontFamily)getTypeLoader().parse(u, CTFontFamily.type, options);
        }
        
        public static CTFontFamily parse(final InputStream is) throws XmlException, IOException {
            return (CTFontFamily)getTypeLoader().parse(is, CTFontFamily.type, null);
        }
        
        public static CTFontFamily parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFontFamily)getTypeLoader().parse(is, CTFontFamily.type, options);
        }
        
        public static CTFontFamily parse(final Reader r) throws XmlException, IOException {
            return (CTFontFamily)getTypeLoader().parse(r, CTFontFamily.type, null);
        }
        
        public static CTFontFamily parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFontFamily)getTypeLoader().parse(r, CTFontFamily.type, options);
        }
        
        public static CTFontFamily parse(final XMLStreamReader sr) throws XmlException {
            return (CTFontFamily)getTypeLoader().parse(sr, CTFontFamily.type, null);
        }
        
        public static CTFontFamily parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFontFamily)getTypeLoader().parse(sr, CTFontFamily.type, options);
        }
        
        public static CTFontFamily parse(final Node node) throws XmlException {
            return (CTFontFamily)getTypeLoader().parse(node, CTFontFamily.type, null);
        }
        
        public static CTFontFamily parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFontFamily)getTypeLoader().parse(node, CTFontFamily.type, options);
        }
        
        private Factory() {
        }
    }
}
