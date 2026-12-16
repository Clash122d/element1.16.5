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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCacheSource extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcachesource00dctype");
    
    CTWorksheetSource getWorksheetSource();
    
    boolean isSetWorksheetSource();
    
    void setWorksheetSource(final CTWorksheetSource p0);
    
    CTWorksheetSource addNewWorksheetSource();
    
    void unsetWorksheetSource();
    
    CTConsolidation getConsolidation();
    
    boolean isSetConsolidation();
    
    void setConsolidation(final CTConsolidation p0);
    
    CTConsolidation addNewConsolidation();
    
    void unsetConsolidation();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    STSourceType.Enum getType();
    
    STSourceType xgetType();
    
    void setType(final STSourceType.Enum p0);
    
    void xsetType(final STSourceType p0);
    
    long getConnectionId();
    
    XmlUnsignedInt xgetConnectionId();
    
    boolean isSetConnectionId();
    
    void setConnectionId(final long p0);
    
    void xsetConnectionId(final XmlUnsignedInt p0);
    
    void unsetConnectionId();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCacheSource newInstance() {
            return (CTCacheSource)getTypeLoader().newInstance(CTCacheSource.type, null);
        }
        
        public static CTCacheSource newInstance(final XmlOptions options) {
            return (CTCacheSource)getTypeLoader().newInstance(CTCacheSource.type, options);
        }
        
        public static CTCacheSource parse(final String xmlAsString) throws XmlException {
            return (CTCacheSource)getTypeLoader().parse(xmlAsString, CTCacheSource.type, null);
        }
        
        public static CTCacheSource parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCacheSource)getTypeLoader().parse(xmlAsString, CTCacheSource.type, options);
        }
        
        public static CTCacheSource parse(final File file) throws XmlException, IOException {
            return (CTCacheSource)getTypeLoader().parse(file, CTCacheSource.type, null);
        }
        
        public static CTCacheSource parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCacheSource)getTypeLoader().parse(file, CTCacheSource.type, options);
        }
        
        public static CTCacheSource parse(final URL u) throws XmlException, IOException {
            return (CTCacheSource)getTypeLoader().parse(u, CTCacheSource.type, null);
        }
        
        public static CTCacheSource parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCacheSource)getTypeLoader().parse(u, CTCacheSource.type, options);
        }
        
        public static CTCacheSource parse(final InputStream is) throws XmlException, IOException {
            return (CTCacheSource)getTypeLoader().parse(is, CTCacheSource.type, null);
        }
        
        public static CTCacheSource parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCacheSource)getTypeLoader().parse(is, CTCacheSource.type, options);
        }
        
        public static CTCacheSource parse(final Reader r) throws XmlException, IOException {
            return (CTCacheSource)getTypeLoader().parse(r, CTCacheSource.type, null);
        }
        
        public static CTCacheSource parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCacheSource)getTypeLoader().parse(r, CTCacheSource.type, options);
        }
        
        public static CTCacheSource parse(final XMLStreamReader sr) throws XmlException {
            return (CTCacheSource)getTypeLoader().parse(sr, CTCacheSource.type, null);
        }
        
        public static CTCacheSource parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCacheSource)getTypeLoader().parse(sr, CTCacheSource.type, options);
        }
        
        public static CTCacheSource parse(final Node node) throws XmlException {
            return (CTCacheSource)getTypeLoader().parse(node, CTCacheSource.type, null);
        }
        
        public static CTCacheSource parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCacheSource)getTypeLoader().parse(node, CTCacheSource.type, options);
        }
        
        private Factory() {
        }
    }
}
