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

public interface CTBookmark extends CTBookmarkRange
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbookmarkd672type");
    
    String getName();
    
    STString xgetName();
    
    void setName(final String p0);
    
    void xsetName(final STString p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBookmark newInstance() {
            return (CTBookmark)getTypeLoader().newInstance(CTBookmark.type, null);
        }
        
        public static CTBookmark newInstance(final XmlOptions options) {
            return (CTBookmark)getTypeLoader().newInstance(CTBookmark.type, options);
        }
        
        public static CTBookmark parse(final String xmlAsString) throws XmlException {
            return (CTBookmark)getTypeLoader().parse(xmlAsString, CTBookmark.type, null);
        }
        
        public static CTBookmark parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBookmark)getTypeLoader().parse(xmlAsString, CTBookmark.type, options);
        }
        
        public static CTBookmark parse(final File file) throws XmlException, IOException {
            return (CTBookmark)getTypeLoader().parse(file, CTBookmark.type, null);
        }
        
        public static CTBookmark parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBookmark)getTypeLoader().parse(file, CTBookmark.type, options);
        }
        
        public static CTBookmark parse(final URL u) throws XmlException, IOException {
            return (CTBookmark)getTypeLoader().parse(u, CTBookmark.type, null);
        }
        
        public static CTBookmark parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBookmark)getTypeLoader().parse(u, CTBookmark.type, options);
        }
        
        public static CTBookmark parse(final InputStream is) throws XmlException, IOException {
            return (CTBookmark)getTypeLoader().parse(is, CTBookmark.type, null);
        }
        
        public static CTBookmark parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBookmark)getTypeLoader().parse(is, CTBookmark.type, options);
        }
        
        public static CTBookmark parse(final Reader r) throws XmlException, IOException {
            return (CTBookmark)getTypeLoader().parse(r, CTBookmark.type, null);
        }
        
        public static CTBookmark parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBookmark)getTypeLoader().parse(r, CTBookmark.type, options);
        }
        
        public static CTBookmark parse(final XMLStreamReader sr) throws XmlException {
            return (CTBookmark)getTypeLoader().parse(sr, CTBookmark.type, null);
        }
        
        public static CTBookmark parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBookmark)getTypeLoader().parse(sr, CTBookmark.type, options);
        }
        
        public static CTBookmark parse(final Node node) throws XmlException {
            return (CTBookmark)getTypeLoader().parse(node, CTBookmark.type, null);
        }
        
        public static CTBookmark parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBookmark)getTypeLoader().parse(node, CTBookmark.type, options);
        }
        
        private Factory() {
        }
    }
}
