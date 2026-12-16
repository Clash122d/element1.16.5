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

public interface CTTableParts extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablepartsf6bbtype");
    
    List<CTTablePart> getTablePartList();
    
    CTTablePart[] getTablePartArray();
    
    CTTablePart getTablePartArray(final int p0);
    
    int sizeOfTablePartArray();
    
    void setTablePartArray(final CTTablePart[] p0);
    
    void setTablePartArray(final int p0, final CTTablePart p1);
    
    CTTablePart insertNewTablePart(final int p0);
    
    CTTablePart addNewTablePart();
    
    void removeTablePart(final int p0);
    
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
        
        public static CTTableParts newInstance() {
            return (CTTableParts)getTypeLoader().newInstance(CTTableParts.type, null);
        }
        
        public static CTTableParts newInstance(final XmlOptions options) {
            return (CTTableParts)getTypeLoader().newInstance(CTTableParts.type, options);
        }
        
        public static CTTableParts parse(final String xmlAsString) throws XmlException {
            return (CTTableParts)getTypeLoader().parse(xmlAsString, CTTableParts.type, null);
        }
        
        public static CTTableParts parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableParts)getTypeLoader().parse(xmlAsString, CTTableParts.type, options);
        }
        
        public static CTTableParts parse(final File file) throws XmlException, IOException {
            return (CTTableParts)getTypeLoader().parse(file, CTTableParts.type, null);
        }
        
        public static CTTableParts parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableParts)getTypeLoader().parse(file, CTTableParts.type, options);
        }
        
        public static CTTableParts parse(final URL u) throws XmlException, IOException {
            return (CTTableParts)getTypeLoader().parse(u, CTTableParts.type, null);
        }
        
        public static CTTableParts parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableParts)getTypeLoader().parse(u, CTTableParts.type, options);
        }
        
        public static CTTableParts parse(final InputStream is) throws XmlException, IOException {
            return (CTTableParts)getTypeLoader().parse(is, CTTableParts.type, null);
        }
        
        public static CTTableParts parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableParts)getTypeLoader().parse(is, CTTableParts.type, options);
        }
        
        public static CTTableParts parse(final Reader r) throws XmlException, IOException {
            return (CTTableParts)getTypeLoader().parse(r, CTTableParts.type, null);
        }
        
        public static CTTableParts parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableParts)getTypeLoader().parse(r, CTTableParts.type, options);
        }
        
        public static CTTableParts parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableParts)getTypeLoader().parse(sr, CTTableParts.type, null);
        }
        
        public static CTTableParts parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableParts)getTypeLoader().parse(sr, CTTableParts.type, options);
        }
        
        public static CTTableParts parse(final Node node) throws XmlException {
            return (CTTableParts)getTypeLoader().parse(node, CTTableParts.type, null);
        }
        
        public static CTTableParts parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableParts)getTypeLoader().parse(node, CTTableParts.type, options);
        }
        
        private Factory() {
        }
    }
}
