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

public interface CTPivotCaches extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpivotcaches4f32type");
    
    List<CTPivotCache> getPivotCacheList();
    
    CTPivotCache[] getPivotCacheArray();
    
    CTPivotCache getPivotCacheArray(final int p0);
    
    int sizeOfPivotCacheArray();
    
    void setPivotCacheArray(final CTPivotCache[] p0);
    
    void setPivotCacheArray(final int p0, final CTPivotCache p1);
    
    CTPivotCache insertNewPivotCache(final int p0);
    
    CTPivotCache addNewPivotCache();
    
    void removePivotCache(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPivotCaches newInstance() {
            return (CTPivotCaches)getTypeLoader().newInstance(CTPivotCaches.type, null);
        }
        
        public static CTPivotCaches newInstance(final XmlOptions options) {
            return (CTPivotCaches)getTypeLoader().newInstance(CTPivotCaches.type, options);
        }
        
        public static CTPivotCaches parse(final String xmlAsString) throws XmlException {
            return (CTPivotCaches)getTypeLoader().parse(xmlAsString, CTPivotCaches.type, null);
        }
        
        public static CTPivotCaches parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPivotCaches)getTypeLoader().parse(xmlAsString, CTPivotCaches.type, options);
        }
        
        public static CTPivotCaches parse(final File file) throws XmlException, IOException {
            return (CTPivotCaches)getTypeLoader().parse(file, CTPivotCaches.type, null);
        }
        
        public static CTPivotCaches parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotCaches)getTypeLoader().parse(file, CTPivotCaches.type, options);
        }
        
        public static CTPivotCaches parse(final URL u) throws XmlException, IOException {
            return (CTPivotCaches)getTypeLoader().parse(u, CTPivotCaches.type, null);
        }
        
        public static CTPivotCaches parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotCaches)getTypeLoader().parse(u, CTPivotCaches.type, options);
        }
        
        public static CTPivotCaches parse(final InputStream is) throws XmlException, IOException {
            return (CTPivotCaches)getTypeLoader().parse(is, CTPivotCaches.type, null);
        }
        
        public static CTPivotCaches parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotCaches)getTypeLoader().parse(is, CTPivotCaches.type, options);
        }
        
        public static CTPivotCaches parse(final Reader r) throws XmlException, IOException {
            return (CTPivotCaches)getTypeLoader().parse(r, CTPivotCaches.type, null);
        }
        
        public static CTPivotCaches parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotCaches)getTypeLoader().parse(r, CTPivotCaches.type, options);
        }
        
        public static CTPivotCaches parse(final XMLStreamReader sr) throws XmlException {
            return (CTPivotCaches)getTypeLoader().parse(sr, CTPivotCaches.type, null);
        }
        
        public static CTPivotCaches parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPivotCaches)getTypeLoader().parse(sr, CTPivotCaches.type, options);
        }
        
        public static CTPivotCaches parse(final Node node) throws XmlException {
            return (CTPivotCaches)getTypeLoader().parse(node, CTPivotCaches.type, null);
        }
        
        public static CTPivotCaches parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPivotCaches)getTypeLoader().parse(node, CTPivotCaches.type, options);
        }
        
        private Factory() {
        }
    }
}
