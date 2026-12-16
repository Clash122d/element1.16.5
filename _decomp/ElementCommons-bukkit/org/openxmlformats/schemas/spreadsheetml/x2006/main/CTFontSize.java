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
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTFontSize extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfontsizeb3b9type");
    
    double getVal();
    
    XmlDouble xgetVal();
    
    void setVal(final double p0);
    
    void xsetVal(final XmlDouble p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFontSize newInstance() {
            return (CTFontSize)getTypeLoader().newInstance(CTFontSize.type, null);
        }
        
        public static CTFontSize newInstance(final XmlOptions options) {
            return (CTFontSize)getTypeLoader().newInstance(CTFontSize.type, options);
        }
        
        public static CTFontSize parse(final String xmlAsString) throws XmlException {
            return (CTFontSize)getTypeLoader().parse(xmlAsString, CTFontSize.type, null);
        }
        
        public static CTFontSize parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFontSize)getTypeLoader().parse(xmlAsString, CTFontSize.type, options);
        }
        
        public static CTFontSize parse(final File file) throws XmlException, IOException {
            return (CTFontSize)getTypeLoader().parse(file, CTFontSize.type, null);
        }
        
        public static CTFontSize parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFontSize)getTypeLoader().parse(file, CTFontSize.type, options);
        }
        
        public static CTFontSize parse(final URL u) throws XmlException, IOException {
            return (CTFontSize)getTypeLoader().parse(u, CTFontSize.type, null);
        }
        
        public static CTFontSize parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFontSize)getTypeLoader().parse(u, CTFontSize.type, options);
        }
        
        public static CTFontSize parse(final InputStream is) throws XmlException, IOException {
            return (CTFontSize)getTypeLoader().parse(is, CTFontSize.type, null);
        }
        
        public static CTFontSize parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFontSize)getTypeLoader().parse(is, CTFontSize.type, options);
        }
        
        public static CTFontSize parse(final Reader r) throws XmlException, IOException {
            return (CTFontSize)getTypeLoader().parse(r, CTFontSize.type, null);
        }
        
        public static CTFontSize parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFontSize)getTypeLoader().parse(r, CTFontSize.type, options);
        }
        
        public static CTFontSize parse(final XMLStreamReader sr) throws XmlException {
            return (CTFontSize)getTypeLoader().parse(sr, CTFontSize.type, null);
        }
        
        public static CTFontSize parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFontSize)getTypeLoader().parse(sr, CTFontSize.type, options);
        }
        
        public static CTFontSize parse(final Node node) throws XmlException {
            return (CTFontSize)getTypeLoader().parse(node, CTFontSize.type, null);
        }
        
        public static CTFontSize parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFontSize)getTypeLoader().parse(node, CTFontSize.type, options);
        }
        
        private Factory() {
        }
    }
}
