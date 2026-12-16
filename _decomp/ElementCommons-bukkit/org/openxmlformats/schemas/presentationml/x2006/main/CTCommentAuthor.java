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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCommentAuthor extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcommentauthora405type");
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    long getId();
    
    XmlUnsignedInt xgetId();
    
    void setId(final long p0);
    
    void xsetId(final XmlUnsignedInt p0);
    
    String getName();
    
    STName xgetName();
    
    void setName(final String p0);
    
    void xsetName(final STName p0);
    
    String getInitials();
    
    STName xgetInitials();
    
    void setInitials(final String p0);
    
    void xsetInitials(final STName p0);
    
    long getLastIdx();
    
    XmlUnsignedInt xgetLastIdx();
    
    void setLastIdx(final long p0);
    
    void xsetLastIdx(final XmlUnsignedInt p0);
    
    long getClrIdx();
    
    XmlUnsignedInt xgetClrIdx();
    
    void setClrIdx(final long p0);
    
    void xsetClrIdx(final XmlUnsignedInt p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCommentAuthor newInstance() {
            return (CTCommentAuthor)getTypeLoader().newInstance(CTCommentAuthor.type, null);
        }
        
        public static CTCommentAuthor newInstance(final XmlOptions options) {
            return (CTCommentAuthor)getTypeLoader().newInstance(CTCommentAuthor.type, options);
        }
        
        public static CTCommentAuthor parse(final String xmlAsString) throws XmlException {
            return (CTCommentAuthor)getTypeLoader().parse(xmlAsString, CTCommentAuthor.type, null);
        }
        
        public static CTCommentAuthor parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCommentAuthor)getTypeLoader().parse(xmlAsString, CTCommentAuthor.type, options);
        }
        
        public static CTCommentAuthor parse(final File file) throws XmlException, IOException {
            return (CTCommentAuthor)getTypeLoader().parse(file, CTCommentAuthor.type, null);
        }
        
        public static CTCommentAuthor parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCommentAuthor)getTypeLoader().parse(file, CTCommentAuthor.type, options);
        }
        
        public static CTCommentAuthor parse(final URL u) throws XmlException, IOException {
            return (CTCommentAuthor)getTypeLoader().parse(u, CTCommentAuthor.type, null);
        }
        
        public static CTCommentAuthor parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCommentAuthor)getTypeLoader().parse(u, CTCommentAuthor.type, options);
        }
        
        public static CTCommentAuthor parse(final InputStream is) throws XmlException, IOException {
            return (CTCommentAuthor)getTypeLoader().parse(is, CTCommentAuthor.type, null);
        }
        
        public static CTCommentAuthor parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCommentAuthor)getTypeLoader().parse(is, CTCommentAuthor.type, options);
        }
        
        public static CTCommentAuthor parse(final Reader r) throws XmlException, IOException {
            return (CTCommentAuthor)getTypeLoader().parse(r, CTCommentAuthor.type, null);
        }
        
        public static CTCommentAuthor parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCommentAuthor)getTypeLoader().parse(r, CTCommentAuthor.type, options);
        }
        
        public static CTCommentAuthor parse(final XMLStreamReader sr) throws XmlException {
            return (CTCommentAuthor)getTypeLoader().parse(sr, CTCommentAuthor.type, null);
        }
        
        public static CTCommentAuthor parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCommentAuthor)getTypeLoader().parse(sr, CTCommentAuthor.type, options);
        }
        
        public static CTCommentAuthor parse(final Node node) throws XmlException {
            return (CTCommentAuthor)getTypeLoader().parse(node, CTCommentAuthor.type, null);
        }
        
        public static CTCommentAuthor parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCommentAuthor)getTypeLoader().parse(node, CTCommentAuthor.type, options);
        }
        
        private Factory() {
        }
    }
}
