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

public interface CTLocation extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlocationc23etype");
    
    String getRef();
    
    STRef xgetRef();
    
    void setRef(final String p0);
    
    void xsetRef(final STRef p0);
    
    long getFirstHeaderRow();
    
    XmlUnsignedInt xgetFirstHeaderRow();
    
    void setFirstHeaderRow(final long p0);
    
    void xsetFirstHeaderRow(final XmlUnsignedInt p0);
    
    long getFirstDataRow();
    
    XmlUnsignedInt xgetFirstDataRow();
    
    void setFirstDataRow(final long p0);
    
    void xsetFirstDataRow(final XmlUnsignedInt p0);
    
    long getFirstDataCol();
    
    XmlUnsignedInt xgetFirstDataCol();
    
    void setFirstDataCol(final long p0);
    
    void xsetFirstDataCol(final XmlUnsignedInt p0);
    
    long getRowPageCount();
    
    XmlUnsignedInt xgetRowPageCount();
    
    boolean isSetRowPageCount();
    
    void setRowPageCount(final long p0);
    
    void xsetRowPageCount(final XmlUnsignedInt p0);
    
    void unsetRowPageCount();
    
    long getColPageCount();
    
    XmlUnsignedInt xgetColPageCount();
    
    boolean isSetColPageCount();
    
    void setColPageCount(final long p0);
    
    void xsetColPageCount(final XmlUnsignedInt p0);
    
    void unsetColPageCount();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLocation newInstance() {
            return (CTLocation)getTypeLoader().newInstance(CTLocation.type, null);
        }
        
        public static CTLocation newInstance(final XmlOptions options) {
            return (CTLocation)getTypeLoader().newInstance(CTLocation.type, options);
        }
        
        public static CTLocation parse(final String xmlAsString) throws XmlException {
            return (CTLocation)getTypeLoader().parse(xmlAsString, CTLocation.type, null);
        }
        
        public static CTLocation parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLocation)getTypeLoader().parse(xmlAsString, CTLocation.type, options);
        }
        
        public static CTLocation parse(final File file) throws XmlException, IOException {
            return (CTLocation)getTypeLoader().parse(file, CTLocation.type, null);
        }
        
        public static CTLocation parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLocation)getTypeLoader().parse(file, CTLocation.type, options);
        }
        
        public static CTLocation parse(final URL u) throws XmlException, IOException {
            return (CTLocation)getTypeLoader().parse(u, CTLocation.type, null);
        }
        
        public static CTLocation parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLocation)getTypeLoader().parse(u, CTLocation.type, options);
        }
        
        public static CTLocation parse(final InputStream is) throws XmlException, IOException {
            return (CTLocation)getTypeLoader().parse(is, CTLocation.type, null);
        }
        
        public static CTLocation parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLocation)getTypeLoader().parse(is, CTLocation.type, options);
        }
        
        public static CTLocation parse(final Reader r) throws XmlException, IOException {
            return (CTLocation)getTypeLoader().parse(r, CTLocation.type, null);
        }
        
        public static CTLocation parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLocation)getTypeLoader().parse(r, CTLocation.type, options);
        }
        
        public static CTLocation parse(final XMLStreamReader sr) throws XmlException {
            return (CTLocation)getTypeLoader().parse(sr, CTLocation.type, null);
        }
        
        public static CTLocation parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLocation)getTypeLoader().parse(sr, CTLocation.type, options);
        }
        
        public static CTLocation parse(final Node node) throws XmlException {
            return (CTLocation)getTypeLoader().parse(node, CTLocation.type, null);
        }
        
        public static CTLocation parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLocation)getTypeLoader().parse(node, CTLocation.type, options);
        }
        
        private Factory() {
        }
    }
}
