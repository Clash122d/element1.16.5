// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCommentAuthorList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcommentauthorlisteb07type");
    
    List<CTCommentAuthor> getCmAuthorList();
    
    CTCommentAuthor[] getCmAuthorArray();
    
    CTCommentAuthor getCmAuthorArray(final int p0);
    
    int sizeOfCmAuthorArray();
    
    void setCmAuthorArray(final CTCommentAuthor[] p0);
    
    void setCmAuthorArray(final int p0, final CTCommentAuthor p1);
    
    CTCommentAuthor insertNewCmAuthor(final int p0);
    
    CTCommentAuthor addNewCmAuthor();
    
    void removeCmAuthor(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCommentAuthorList newInstance() {
            return (CTCommentAuthorList)getTypeLoader().newInstance(CTCommentAuthorList.type, null);
        }
        
        public static CTCommentAuthorList newInstance(final XmlOptions options) {
            return (CTCommentAuthorList)getTypeLoader().newInstance(CTCommentAuthorList.type, options);
        }
        
        public static CTCommentAuthorList parse(final String xmlAsString) throws XmlException {
            return (CTCommentAuthorList)getTypeLoader().parse(xmlAsString, CTCommentAuthorList.type, null);
        }
        
        public static CTCommentAuthorList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCommentAuthorList)getTypeLoader().parse(xmlAsString, CTCommentAuthorList.type, options);
        }
        
        public static CTCommentAuthorList parse(final File file) throws XmlException, IOException {
            return (CTCommentAuthorList)getTypeLoader().parse(file, CTCommentAuthorList.type, null);
        }
        
        public static CTCommentAuthorList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCommentAuthorList)getTypeLoader().parse(file, CTCommentAuthorList.type, options);
        }
        
        public static CTCommentAuthorList parse(final URL u) throws XmlException, IOException {
            return (CTCommentAuthorList)getTypeLoader().parse(u, CTCommentAuthorList.type, null);
        }
        
        public static CTCommentAuthorList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCommentAuthorList)getTypeLoader().parse(u, CTCommentAuthorList.type, options);
        }
        
        public static CTCommentAuthorList parse(final InputStream is) throws XmlException, IOException {
            return (CTCommentAuthorList)getTypeLoader().parse(is, CTCommentAuthorList.type, null);
        }
        
        public static CTCommentAuthorList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCommentAuthorList)getTypeLoader().parse(is, CTCommentAuthorList.type, options);
        }
        
        public static CTCommentAuthorList parse(final Reader r) throws XmlException, IOException {
            return (CTCommentAuthorList)getTypeLoader().parse(r, CTCommentAuthorList.type, null);
        }
        
        public static CTCommentAuthorList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCommentAuthorList)getTypeLoader().parse(r, CTCommentAuthorList.type, options);
        }
        
        public static CTCommentAuthorList parse(final XMLStreamReader sr) throws XmlException {
            return (CTCommentAuthorList)getTypeLoader().parse(sr, CTCommentAuthorList.type, null);
        }
        
        public static CTCommentAuthorList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCommentAuthorList)getTypeLoader().parse(sr, CTCommentAuthorList.type, options);
        }
        
        public static CTCommentAuthorList parse(final Node node) throws XmlException {
            return (CTCommentAuthorList)getTypeLoader().parse(node, CTCommentAuthorList.type, null);
        }
        
        public static CTCommentAuthorList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCommentAuthorList)getTypeLoader().parse(node, CTCommentAuthorList.type, options);
        }
        
        private Factory() {
        }
    }
}
