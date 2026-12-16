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
import org.apache.xmlbeans.XmlUnsignedInt;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCacheFields extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcachefieldsf5fatype");
    
    List<CTCacheField> getCacheFieldList();
    
    CTCacheField[] getCacheFieldArray();
    
    CTCacheField getCacheFieldArray(final int p0);
    
    int sizeOfCacheFieldArray();
    
    void setCacheFieldArray(final CTCacheField[] p0);
    
    void setCacheFieldArray(final int p0, final CTCacheField p1);
    
    CTCacheField insertNewCacheField(final int p0);
    
    CTCacheField addNewCacheField();
    
    void removeCacheField(final int p0);
    
    long getCount();
    
    XmlUnsignedInt xgetCount();
    
    boolean isSetCount();
    
    void setCount(final long p0);
    
    void xsetCount(final XmlUnsignedInt p0);
    
    void unsetCount();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCacheFields newInstance() {
            return (CTCacheFields)getTypeLoader().newInstance(CTCacheFields.type, null);
        }
        
        public static CTCacheFields newInstance(final XmlOptions options) {
            return (CTCacheFields)getTypeLoader().newInstance(CTCacheFields.type, options);
        }
        
        public static CTCacheFields parse(final String xmlAsString) throws XmlException {
            return (CTCacheFields)getTypeLoader().parse(xmlAsString, CTCacheFields.type, null);
        }
        
        public static CTCacheFields parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCacheFields)getTypeLoader().parse(xmlAsString, CTCacheFields.type, options);
        }
        
        public static CTCacheFields parse(final File file) throws XmlException, IOException {
            return (CTCacheFields)getTypeLoader().parse(file, CTCacheFields.type, null);
        }
        
        public static CTCacheFields parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCacheFields)getTypeLoader().parse(file, CTCacheFields.type, options);
        }
        
        public static CTCacheFields parse(final URL u) throws XmlException, IOException {
            return (CTCacheFields)getTypeLoader().parse(u, CTCacheFields.type, null);
        }
        
        public static CTCacheFields parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCacheFields)getTypeLoader().parse(u, CTCacheFields.type, options);
        }
        
        public static CTCacheFields parse(final InputStream is) throws XmlException, IOException {
            return (CTCacheFields)getTypeLoader().parse(is, CTCacheFields.type, null);
        }
        
        public static CTCacheFields parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCacheFields)getTypeLoader().parse(is, CTCacheFields.type, options);
        }
        
        public static CTCacheFields parse(final Reader r) throws XmlException, IOException {
            return (CTCacheFields)getTypeLoader().parse(r, CTCacheFields.type, null);
        }
        
        public static CTCacheFields parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCacheFields)getTypeLoader().parse(r, CTCacheFields.type, options);
        }
        
        public static CTCacheFields parse(final XMLStreamReader sr) throws XmlException {
            return (CTCacheFields)getTypeLoader().parse(sr, CTCacheFields.type, null);
        }
        
        public static CTCacheFields parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCacheFields)getTypeLoader().parse(sr, CTCacheFields.type, options);
        }
        
        public static CTCacheFields parse(final Node node) throws XmlException {
            return (CTCacheFields)getTypeLoader().parse(node, CTCacheFields.type, null);
        }
        
        public static CTCacheFields parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCacheFields)getTypeLoader().parse(node, CTCacheFields.type, options);
        }
        
        private Factory() {
        }
    }
}
