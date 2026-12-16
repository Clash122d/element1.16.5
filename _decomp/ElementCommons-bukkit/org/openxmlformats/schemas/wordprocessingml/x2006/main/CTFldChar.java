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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTFldChar extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfldchare83etype");
    
    CTText getFldData();
    
    boolean isSetFldData();
    
    void setFldData(final CTText p0);
    
    CTText addNewFldData();
    
    void unsetFldData();
    
    CTFFData getFfData();
    
    boolean isSetFfData();
    
    void setFfData(final CTFFData p0);
    
    CTFFData addNewFfData();
    
    void unsetFfData();
    
    CTTrackChangeNumbering getNumberingChange();
    
    boolean isSetNumberingChange();
    
    void setNumberingChange(final CTTrackChangeNumbering p0);
    
    CTTrackChangeNumbering addNewNumberingChange();
    
    void unsetNumberingChange();
    
    STFldCharType.Enum getFldCharType();
    
    STFldCharType xgetFldCharType();
    
    void setFldCharType(final STFldCharType.Enum p0);
    
    void xsetFldCharType(final STFldCharType p0);
    
    Object getFldLock();
    
    STOnOff xgetFldLock();
    
    boolean isSetFldLock();
    
    void setFldLock(final Object p0);
    
    void xsetFldLock(final STOnOff p0);
    
    void unsetFldLock();
    
    Object getDirty();
    
    STOnOff xgetDirty();
    
    boolean isSetDirty();
    
    void setDirty(final Object p0);
    
    void xsetDirty(final STOnOff p0);
    
    void unsetDirty();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFldChar newInstance() {
            return (CTFldChar)getTypeLoader().newInstance(CTFldChar.type, null);
        }
        
        public static CTFldChar newInstance(final XmlOptions options) {
            return (CTFldChar)getTypeLoader().newInstance(CTFldChar.type, options);
        }
        
        public static CTFldChar parse(final String xmlAsString) throws XmlException {
            return (CTFldChar)getTypeLoader().parse(xmlAsString, CTFldChar.type, null);
        }
        
        public static CTFldChar parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFldChar)getTypeLoader().parse(xmlAsString, CTFldChar.type, options);
        }
        
        public static CTFldChar parse(final File file) throws XmlException, IOException {
            return (CTFldChar)getTypeLoader().parse(file, CTFldChar.type, null);
        }
        
        public static CTFldChar parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFldChar)getTypeLoader().parse(file, CTFldChar.type, options);
        }
        
        public static CTFldChar parse(final URL u) throws XmlException, IOException {
            return (CTFldChar)getTypeLoader().parse(u, CTFldChar.type, null);
        }
        
        public static CTFldChar parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFldChar)getTypeLoader().parse(u, CTFldChar.type, options);
        }
        
        public static CTFldChar parse(final InputStream is) throws XmlException, IOException {
            return (CTFldChar)getTypeLoader().parse(is, CTFldChar.type, null);
        }
        
        public static CTFldChar parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFldChar)getTypeLoader().parse(is, CTFldChar.type, options);
        }
        
        public static CTFldChar parse(final Reader r) throws XmlException, IOException {
            return (CTFldChar)getTypeLoader().parse(r, CTFldChar.type, null);
        }
        
        public static CTFldChar parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFldChar)getTypeLoader().parse(r, CTFldChar.type, options);
        }
        
        public static CTFldChar parse(final XMLStreamReader sr) throws XmlException {
            return (CTFldChar)getTypeLoader().parse(sr, CTFldChar.type, null);
        }
        
        public static CTFldChar parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFldChar)getTypeLoader().parse(sr, CTFldChar.type, options);
        }
        
        public static CTFldChar parse(final Node node) throws XmlException {
            return (CTFldChar)getTypeLoader().parse(node, CTFldChar.type, null);
        }
        
        public static CTFldChar parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFldChar)getTypeLoader().parse(node, CTFldChar.type, options);
        }
        
        private Factory() {
        }
    }
}
