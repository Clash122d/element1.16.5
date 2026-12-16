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

public interface CTPivotCacheRecords extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpivotcacherecords5be1type");
    
    List<CTRecord> getRList();
    
    CTRecord[] getRArray();
    
    CTRecord getRArray(final int p0);
    
    int sizeOfRArray();
    
    void setRArray(final CTRecord[] p0);
    
    void setRArray(final int p0, final CTRecord p1);
    
    CTRecord insertNewR(final int p0);
    
    CTRecord addNewR();
    
    void removeR(final int p0);
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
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
        
        public static CTPivotCacheRecords newInstance() {
            return (CTPivotCacheRecords)getTypeLoader().newInstance(CTPivotCacheRecords.type, null);
        }
        
        public static CTPivotCacheRecords newInstance(final XmlOptions options) {
            return (CTPivotCacheRecords)getTypeLoader().newInstance(CTPivotCacheRecords.type, options);
        }
        
        public static CTPivotCacheRecords parse(final String xmlAsString) throws XmlException {
            return (CTPivotCacheRecords)getTypeLoader().parse(xmlAsString, CTPivotCacheRecords.type, null);
        }
        
        public static CTPivotCacheRecords parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPivotCacheRecords)getTypeLoader().parse(xmlAsString, CTPivotCacheRecords.type, options);
        }
        
        public static CTPivotCacheRecords parse(final File file) throws XmlException, IOException {
            return (CTPivotCacheRecords)getTypeLoader().parse(file, CTPivotCacheRecords.type, null);
        }
        
        public static CTPivotCacheRecords parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotCacheRecords)getTypeLoader().parse(file, CTPivotCacheRecords.type, options);
        }
        
        public static CTPivotCacheRecords parse(final URL u) throws XmlException, IOException {
            return (CTPivotCacheRecords)getTypeLoader().parse(u, CTPivotCacheRecords.type, null);
        }
        
        public static CTPivotCacheRecords parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotCacheRecords)getTypeLoader().parse(u, CTPivotCacheRecords.type, options);
        }
        
        public static CTPivotCacheRecords parse(final InputStream is) throws XmlException, IOException {
            return (CTPivotCacheRecords)getTypeLoader().parse(is, CTPivotCacheRecords.type, null);
        }
        
        public static CTPivotCacheRecords parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotCacheRecords)getTypeLoader().parse(is, CTPivotCacheRecords.type, options);
        }
        
        public static CTPivotCacheRecords parse(final Reader r) throws XmlException, IOException {
            return (CTPivotCacheRecords)getTypeLoader().parse(r, CTPivotCacheRecords.type, null);
        }
        
        public static CTPivotCacheRecords parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotCacheRecords)getTypeLoader().parse(r, CTPivotCacheRecords.type, options);
        }
        
        public static CTPivotCacheRecords parse(final XMLStreamReader sr) throws XmlException {
            return (CTPivotCacheRecords)getTypeLoader().parse(sr, CTPivotCacheRecords.type, null);
        }
        
        public static CTPivotCacheRecords parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPivotCacheRecords)getTypeLoader().parse(sr, CTPivotCacheRecords.type, options);
        }
        
        public static CTPivotCacheRecords parse(final Node node) throws XmlException {
            return (CTPivotCacheRecords)getTypeLoader().parse(node, CTPivotCacheRecords.type, null);
        }
        
        public static CTPivotCacheRecords parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPivotCacheRecords)getTypeLoader().parse(node, CTPivotCacheRecords.type, options);
        }
        
        private Factory() {
        }
    }
}
