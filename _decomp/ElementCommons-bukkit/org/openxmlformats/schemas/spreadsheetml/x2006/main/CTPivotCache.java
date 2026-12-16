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
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPivotCache extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpivotcache4de9type");
    
    long getCacheId();
    
    XmlUnsignedInt xgetCacheId();
    
    void setCacheId(final long p0);
    
    void xsetCacheId(final XmlUnsignedInt p0);
    
    String getId();
    
    STRelationshipId xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPivotCache newInstance() {
            return (CTPivotCache)getTypeLoader().newInstance(CTPivotCache.type, null);
        }
        
        public static CTPivotCache newInstance(final XmlOptions options) {
            return (CTPivotCache)getTypeLoader().newInstance(CTPivotCache.type, options);
        }
        
        public static CTPivotCache parse(final String xmlAsString) throws XmlException {
            return (CTPivotCache)getTypeLoader().parse(xmlAsString, CTPivotCache.type, null);
        }
        
        public static CTPivotCache parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPivotCache)getTypeLoader().parse(xmlAsString, CTPivotCache.type, options);
        }
        
        public static CTPivotCache parse(final File file) throws XmlException, IOException {
            return (CTPivotCache)getTypeLoader().parse(file, CTPivotCache.type, null);
        }
        
        public static CTPivotCache parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotCache)getTypeLoader().parse(file, CTPivotCache.type, options);
        }
        
        public static CTPivotCache parse(final URL u) throws XmlException, IOException {
            return (CTPivotCache)getTypeLoader().parse(u, CTPivotCache.type, null);
        }
        
        public static CTPivotCache parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotCache)getTypeLoader().parse(u, CTPivotCache.type, options);
        }
        
        public static CTPivotCache parse(final InputStream is) throws XmlException, IOException {
            return (CTPivotCache)getTypeLoader().parse(is, CTPivotCache.type, null);
        }
        
        public static CTPivotCache parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotCache)getTypeLoader().parse(is, CTPivotCache.type, options);
        }
        
        public static CTPivotCache parse(final Reader r) throws XmlException, IOException {
            return (CTPivotCache)getTypeLoader().parse(r, CTPivotCache.type, null);
        }
        
        public static CTPivotCache parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotCache)getTypeLoader().parse(r, CTPivotCache.type, options);
        }
        
        public static CTPivotCache parse(final XMLStreamReader sr) throws XmlException {
            return (CTPivotCache)getTypeLoader().parse(sr, CTPivotCache.type, null);
        }
        
        public static CTPivotCache parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPivotCache)getTypeLoader().parse(sr, CTPivotCache.type, options);
        }
        
        public static CTPivotCache parse(final Node node) throws XmlException {
            return (CTPivotCache)getTypeLoader().parse(node, CTPivotCache.type, null);
        }
        
        public static CTPivotCache parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPivotCache)getTypeLoader().parse(node, CTPivotCache.type, options);
        }
        
        private Factory() {
        }
    }
}
