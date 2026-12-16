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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTComments extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcomments7674type");
    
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
        
        public static CTComments newInstance() {
            return (CTComments)getTypeLoader().newInstance(CTComments.type, null);
        }
        
        public static CTComments newInstance(final XmlOptions options) {
            return (CTComments)getTypeLoader().newInstance(CTComments.type, options);
        }
        
        public static CTComments parse(final String xmlAsString) throws XmlException {
            return (CTComments)getTypeLoader().parse(xmlAsString, CTComments.type, null);
        }
        
        public static CTComments parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTComments)getTypeLoader().parse(xmlAsString, CTComments.type, options);
        }
        
        public static CTComments parse(final File file) throws XmlException, IOException {
            return (CTComments)getTypeLoader().parse(file, CTComments.type, null);
        }
        
        public static CTComments parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTComments)getTypeLoader().parse(file, CTComments.type, options);
        }
        
        public static CTComments parse(final URL u) throws XmlException, IOException {
            return (CTComments)getTypeLoader().parse(u, CTComments.type, null);
        }
        
        public static CTComments parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTComments)getTypeLoader().parse(u, CTComments.type, options);
        }
        
        public static CTComments parse(final InputStream is) throws XmlException, IOException {
            return (CTComments)getTypeLoader().parse(is, CTComments.type, null);
        }
        
        public static CTComments parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTComments)getTypeLoader().parse(is, CTComments.type, options);
        }
        
        public static CTComments parse(final Reader r) throws XmlException, IOException {
            return (CTComments)getTypeLoader().parse(r, CTComments.type, null);
        }
        
        public static CTComments parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTComments)getTypeLoader().parse(r, CTComments.type, options);
        }
        
        public static CTComments parse(final XMLStreamReader sr) throws XmlException {
            return (CTComments)getTypeLoader().parse(sr, CTComments.type, null);
        }
        
        public static CTComments parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTComments)getTypeLoader().parse(sr, CTComments.type, options);
        }
        
        public static CTComments parse(final Node node) throws XmlException {
            return (CTComments)getTypeLoader().parse(node, CTComments.type, null);
        }
        
        public static CTComments parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTComments)getTypeLoader().parse(node, CTComments.type, options);
        }
        
        private Factory() {
        }
    }
}
