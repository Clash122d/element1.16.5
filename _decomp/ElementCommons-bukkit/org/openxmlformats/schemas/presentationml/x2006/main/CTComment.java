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
import org.apache.xmlbeans.XmlDateTime;
import java.util.Calendar;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPoint2D;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTComment extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcomment2d10type");
    
    CTPoint2D getPos();
    
    void setPos(final CTPoint2D p0);
    
    CTPoint2D addNewPos();
    
    String getText();
    
    XmlString xgetText();
    
    void setText(final String p0);
    
    void xsetText(final XmlString p0);
    
    CTExtensionListModify getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionListModify p0);
    
    CTExtensionListModify addNewExtLst();
    
    void unsetExtLst();
    
    long getAuthorId();
    
    XmlUnsignedInt xgetAuthorId();
    
    void setAuthorId(final long p0);
    
    void xsetAuthorId(final XmlUnsignedInt p0);
    
    Calendar getDt();
    
    XmlDateTime xgetDt();
    
    boolean isSetDt();
    
    void setDt(final Calendar p0);
    
    void xsetDt(final XmlDateTime p0);
    
    void unsetDt();
    
    long getIdx();
    
    STIndex xgetIdx();
    
    void setIdx(final long p0);
    
    void xsetIdx(final STIndex p0);
    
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
