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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STGuid;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTComment extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcomment7bfetype");
    
    CTRst getText();
    
    void setText(final CTRst p0);
    
    CTRst addNewText();
    
    CTCommentPr getCommentPr();
    
    boolean isSetCommentPr();
    
    void setCommentPr(final CTCommentPr p0);
    
    CTCommentPr addNewCommentPr();
    
    void unsetCommentPr();
    
    String getRef();
    
    STRef xgetRef();
    
    void setRef(final String p0);
    
    void xsetRef(final STRef p0);
    
    long getAuthorId();
    
    XmlUnsignedInt xgetAuthorId();
    
    void setAuthorId(final long p0);
    
    void xsetAuthorId(final XmlUnsignedInt p0);
    
    String getGuid();
    
    STGuid xgetGuid();
    
    boolean isSetGuid();
    
    void setGuid(final String p0);
    
    void xsetGuid(final STGuid p0);
    
    void unsetGuid();
    
    long getShapeId();
    
    XmlUnsignedInt xgetShapeId();
    
    boolean isSetShapeId();
    
    void setShapeId(final long p0);
    
    void xsetShapeId(final XmlUnsignedInt p0);
    
    void unsetShapeId();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTComment newInstance() {
            return (CTComment)getTypeLoader().newInstance(CTComment.type, null);
        }
        
        public static CTComment newInstance(final XmlOptions options) {
            return (CTComment)getTypeLoader().newInstance(CTComment.type, options);
        }
        
        public static CTComment parse(final String xmlAsString) throws XmlException {
            return (CTComment)getTypeLoader().parse(xmlAsString, CTComment.type, null);
        }
        
        public static CTComment parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTComment)getTypeLoader().parse(xmlAsString, CTComment.type, options);
        }
        
        public static CTComment parse(final File file) throws XmlException, IOException {
            return (CTComment)getTypeLoader().parse(file, CTComment.type, null);
        }
        
        public static CTComment parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTComment)getTypeLoader().parse(file, CTComment.type, options);
        }
        
        public static CTComment parse(final URL u) throws XmlException, IOException {
            return (CTComment)getTypeLoader().parse(u, CTComment.type, null);
        }
        
        public static CTComment parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTComment)getTypeLoader().parse(u, CTComment.type, options);
        }
        
        public static CTComment parse(final InputStream is) throws XmlException, IOException {
            return (CTComment)getTypeLoader().parse(is, CTComment.type, null);
        }
        
        public static CTComment parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTComment)getTypeLoader().parse(is, CTComment.type, options);
        }
        
        public static CTComment parse(final Reader r) throws XmlException, IOException {
            return (CTComment)getTypeLoader().parse(r, CTComment.type, null);
        }
        
        public static CTComment parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTComment)getTypeLoader().parse(r, CTComment.type, options);
        }
        
        public static CTComment parse(final XMLStreamReader sr) throws XmlException {
            return (CTComment)getTypeLoader().parse(sr, CTComment.type, null);
        }
        
        public static CTComment parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTComment)getTypeLoader().parse(sr, CTComment.type, options);
        }
        
        public static CTComment parse(final Node node) throws XmlException {
            return (CTComment)getTypeLoader().parse(node, CTComment.type, null);
        }
        
        public static CTComment parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTComment)getTypeLoader().parse(node, CTComment.type, options);
        }
        
        private Factory() {
        }
    }
}
