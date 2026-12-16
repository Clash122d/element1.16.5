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
import java.util.Calendar;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SchemaType;

public interface CTMoveBookmark extends CTBookmark
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctmovebookmarkf7a1type");
    
    String getAuthor();
    
    STString xgetAuthor();
    
    void setAuthor(final String p0);
    
    void xsetAuthor(final STString p0);
    
    Calendar getDate();
    
    STDateTime xgetDate();
    
    void setDate(final Calendar p0);
    
    void xsetDate(final STDateTime p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTMoveBookmark newInstance() {
            return (CTMoveBookmark)getTypeLoader().newInstance(CTMoveBookmark.type, null);
        }
        
        public static CTMoveBookmark newInstance(final XmlOptions options) {
            return (CTMoveBookmark)getTypeLoader().newInstance(CTMoveBookmark.type, options);
        }
        
        public static CTMoveBookmark parse(final String xmlAsString) throws XmlException {
            return (CTMoveBookmark)getTypeLoader().parse(xmlAsString, CTMoveBookmark.type, null);
        }
        
        public static CTMoveBookmark parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTMoveBookmark)getTypeLoader().parse(xmlAsString, CTMoveBookmark.type, options);
        }
        
        public static CTMoveBookmark parse(final File file) throws XmlException, IOException {
            return (CTMoveBookmark)getTypeLoader().parse(file, CTMoveBookmark.type, null);
        }
        
        public static CTMoveBookmark parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTMoveBookmark)getTypeLoader().parse(file, CTMoveBookmark.type, options);
        }
        
        public static CTMoveBookmark parse(final URL u) throws XmlException, IOException {
            return (CTMoveBookmark)getTypeLoader().parse(u, CTMoveBookmark.type, null);
        }
        
        public static CTMoveBookmark parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTMoveBookmark)getTypeLoader().parse(u, CTMoveBookmark.type, options);
        }
        
        public static CTMoveBookmark parse(final InputStream is) throws XmlException, IOException {
            return (CTMoveBookmark)getTypeLoader().parse(is, CTMoveBookmark.type, null);
        }
        
        public static CTMoveBookmark parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTMoveBookmark)getTypeLoader().parse(is, CTMoveBookmark.type, options);
        }
        
        public static CTMoveBookmark parse(final Reader r) throws XmlException, IOException {
            return (CTMoveBookmark)getTypeLoader().parse(r, CTMoveBookmark.type, null);
        }
        
        public static CTMoveBookmark parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTMoveBookmark)getTypeLoader().parse(r, CTMoveBookmark.type, options);
        }
        
        public static CTMoveBookmark parse(final XMLStreamReader sr) throws XmlException {
            return (CTMoveBookmark)getTypeLoader().parse(sr, CTMoveBookmark.type, null);
        }
        
        public static CTMoveBookmark parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTMoveBookmark)getTypeLoader().parse(sr, CTMoveBookmark.type, options);
        }
        
        public static CTMoveBookmark parse(final Node node) throws XmlException {
            return (CTMoveBookmark)getTypeLoader().parse(node, CTMoveBookmark.type, null);
        }
        
        public static CTMoveBookmark parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTMoveBookmark)getTypeLoader().parse(node, CTMoveBookmark.type, options);
        }
        
        private Factory() {
        }
    }
}
