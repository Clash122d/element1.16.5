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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCommentList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcommentlist7a3ctype");
    
    List<CTComment> getCommentList();
    
    CTComment[] getCommentArray();
    
    CTComment getCommentArray(final int p0);
    
    int sizeOfCommentArray();
    
    void setCommentArray(final CTComment[] p0);
    
    void setCommentArray(final int p0, final CTComment p1);
    
    CTComment insertNewComment(final int p0);
    
    CTComment addNewComment();
    
    void removeComment(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCommentList newInstance() {
            return (CTCommentList)getTypeLoader().newInstance(CTCommentList.type, null);
        }
        
        public static CTCommentList newInstance(final XmlOptions options) {
            return (CTCommentList)getTypeLoader().newInstance(CTCommentList.type, options);
        }
        
        public static CTCommentList parse(final String xmlAsString) throws XmlException {
            return (CTCommentList)getTypeLoader().parse(xmlAsString, CTCommentList.type, null);
        }
        
        public static CTCommentList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCommentList)getTypeLoader().parse(xmlAsString, CTCommentList.type, options);
        }
        
        public static CTCommentList parse(final File file) throws XmlException, IOException {
            return (CTCommentList)getTypeLoader().parse(file, CTCommentList.type, null);
        }
        
        public static CTCommentList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCommentList)getTypeLoader().parse(file, CTCommentList.type, options);
        }
        
        public static CTCommentList parse(final URL u) throws XmlException, IOException {
            return (CTCommentList)getTypeLoader().parse(u, CTCommentList.type, null);
        }
        
        public static CTCommentList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCommentList)getTypeLoader().parse(u, CTCommentList.type, options);
        }
        
        public static CTCommentList parse(final InputStream is) throws XmlException, IOException {
            return (CTCommentList)getTypeLoader().parse(is, CTCommentList.type, null);
        }
        
        public static CTCommentList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCommentList)getTypeLoader().parse(is, CTCommentList.type, options);
        }
        
        public static CTCommentList parse(final Reader r) throws XmlException, IOException {
            return (CTCommentList)getTypeLoader().parse(r, CTCommentList.type, null);
        }
        
        public static CTCommentList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCommentList)getTypeLoader().parse(r, CTCommentList.type, options);
        }
        
        public static CTCommentList parse(final XMLStreamReader sr) throws XmlException {
            return (CTCommentList)getTypeLoader().parse(sr, CTCommentList.type, null);
        }
        
        public static CTCommentList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCommentList)getTypeLoader().parse(sr, CTCommentList.type, options);
        }
        
        public static CTCommentList parse(final Node node) throws XmlException {
            return (CTCommentList)getTypeLoader().parse(node, CTCommentList.type, null);
        }
        
        public static CTCommentList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCommentList)getTypeLoader().parse(node, CTCommentList.type, options);
        }
        
        private Factory() {
        }
    }
}
