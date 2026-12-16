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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTFontName extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfontname2dc3type");
    
    String getVal();
    
    STXstring xgetVal();
    
    void setVal(final String p0);
    
    void xsetVal(final STXstring p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFontName newInstance() {
            return (CTFontName)getTypeLoader().newInstance(CTFontName.type, null);
        }
        
        public static CTFontName newInstance(final XmlOptions options) {
            return (CTFontName)getTypeLoader().newInstance(CTFontName.type, options);
        }
        
        public static CTFontName parse(final String xmlAsString) throws XmlException {
            return (CTFontName)getTypeLoader().parse(xmlAsString, CTFontName.type, null);
        }
        
        public static CTFontName parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFontName)getTypeLoader().parse(xmlAsString, CTFontName.type, options);
        }
        
        public static CTFontName parse(final File file) throws XmlException, IOException {
            return (CTFontName)getTypeLoader().parse(file, CTFontName.type, null);
        }
        
        public static CTFontName parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFontName)getTypeLoader().parse(file, CTFontName.type, options);
        }
        
        public static CTFontName parse(final URL u) throws XmlException, IOException {
            return (CTFontName)getTypeLoader().parse(u, CTFontName.type, null);
        }
        
        public static CTFontName parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFontName)getTypeLoader().parse(u, CTFontName.type, options);
        }
        
        public static CTFontName parse(final InputStream is) throws XmlException, IOException {
            return (CTFontName)getTypeLoader().parse(is, CTFontName.type, null);
        }
        
        public static CTFontName parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFontName)getTypeLoader().parse(is, CTFontName.type, options);
        }
        
        public static CTFontName parse(final Reader r) throws XmlException, IOException {
            return (CTFontName)getTypeLoader().parse(r, CTFontName.type, null);
        }
        
        public static CTFontName parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFontName)getTypeLoader().parse(r, CTFontName.type, options);
        }
        
        public static CTFontName parse(final XMLStreamReader sr) throws XmlException {
            return (CTFontName)getTypeLoader().parse(sr, CTFontName.type, null);
        }
        
        public static CTFontName parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFontName)getTypeLoader().parse(sr, CTFontName.type, options);
        }
        
        public static CTFontName parse(final Node node) throws XmlException {
            return (CTFontName)getTypeLoader().parse(node, CTFontName.type, null);
        }
        
        public static CTFontName parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFontName)getTypeLoader().parse(node, CTFontName.type, options);
        }
        
        private Factory() {
        }
    }
}
