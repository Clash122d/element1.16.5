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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTAuthors extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctauthorsb8a7type");
    
    List<String> getAuthorList();
    
    String[] getAuthorArray();
    
    String getAuthorArray(final int p0);
    
    List<STXstring> xgetAuthorList();
    
    STXstring[] xgetAuthorArray();
    
    STXstring xgetAuthorArray(final int p0);
    
    int sizeOfAuthorArray();
    
    void setAuthorArray(final String[] p0);
    
    void setAuthorArray(final int p0, final String p1);
    
    void xsetAuthorArray(final STXstring[] p0);
    
    void xsetAuthorArray(final int p0, final STXstring p1);
    
    void insertAuthor(final int p0, final String p1);
    
    void addAuthor(final String p0);
    
    STXstring insertNewAuthor(final int p0);
    
    STXstring addNewAuthor();
    
    void removeAuthor(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTAuthors newInstance() {
            return (CTAuthors)getTypeLoader().newInstance(CTAuthors.type, null);
        }
        
        public static CTAuthors newInstance(final XmlOptions options) {
            return (CTAuthors)getTypeLoader().newInstance(CTAuthors.type, options);
        }
        
        public static CTAuthors parse(final String xmlAsString) throws XmlException {
            return (CTAuthors)getTypeLoader().parse(xmlAsString, CTAuthors.type, null);
        }
        
        public static CTAuthors parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTAuthors)getTypeLoader().parse(xmlAsString, CTAuthors.type, options);
        }
        
        public static CTAuthors parse(final File file) throws XmlException, IOException {
            return (CTAuthors)getTypeLoader().parse(file, CTAuthors.type, null);
        }
        
        public static CTAuthors parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTAuthors)getTypeLoader().parse(file, CTAuthors.type, options);
        }
        
        public static CTAuthors parse(final URL u) throws XmlException, IOException {
            return (CTAuthors)getTypeLoader().parse(u, CTAuthors.type, null);
        }
        
        public static CTAuthors parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTAuthors)getTypeLoader().parse(u, CTAuthors.type, options);
        }
        
        public static CTAuthors parse(final InputStream is) throws XmlException, IOException {
            return (CTAuthors)getTypeLoader().parse(is, CTAuthors.type, null);
        }
        
        public static CTAuthors parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTAuthors)getTypeLoader().parse(is, CTAuthors.type, options);
        }
        
        public static CTAuthors parse(final Reader r) throws XmlException, IOException {
            return (CTAuthors)getTypeLoader().parse(r, CTAuthors.type, null);
        }
        
        public static CTAuthors parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTAuthors)getTypeLoader().parse(r, CTAuthors.type, options);
        }
        
        public static CTAuthors parse(final XMLStreamReader sr) throws XmlException {
            return (CTAuthors)getTypeLoader().parse(sr, CTAuthors.type, null);
        }
        
        public static CTAuthors parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTAuthors)getTypeLoader().parse(sr, CTAuthors.type, options);
        }
        
        public static CTAuthors parse(final Node node) throws XmlException {
            return (CTAuthors)getTypeLoader().parse(node, CTAuthors.type, null);
        }
        
        public static CTAuthors parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTAuthors)getTypeLoader().parse(node, CTAuthors.type, options);
        }
        
        private Factory() {
        }
    }
}
