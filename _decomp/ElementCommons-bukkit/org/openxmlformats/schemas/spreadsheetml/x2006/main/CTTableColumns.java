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

public interface CTTableColumns extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablecolumnsebb8type");
    
    List<CTTableColumn> getTableColumnList();
    
    CTTableColumn[] getTableColumnArray();
    
    CTTableColumn getTableColumnArray(final int p0);
    
    int sizeOfTableColumnArray();
    
    void setTableColumnArray(final CTTableColumn[] p0);
    
    void setTableColumnArray(final int p0, final CTTableColumn p1);
    
    CTTableColumn insertNewTableColumn(final int p0);
    
    CTTableColumn addNewTableColumn();
    
    void removeTableColumn(final int p0);
    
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
        
        public static CTTableColumns newInstance() {
            return (CTTableColumns)getTypeLoader().newInstance(CTTableColumns.type, null);
        }
        
        public static CTTableColumns newInstance(final XmlOptions options) {
            return (CTTableColumns)getTypeLoader().newInstance(CTTableColumns.type, options);
        }
        
        public static CTTableColumns parse(final String xmlAsString) throws XmlException {
            return (CTTableColumns)getTypeLoader().parse(xmlAsString, CTTableColumns.type, null);
        }
        
        public static CTTableColumns parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableColumns)getTypeLoader().parse(xmlAsString, CTTableColumns.type, options);
        }
        
        public static CTTableColumns parse(final File file) throws XmlException, IOException {
            return (CTTableColumns)getTypeLoader().parse(file, CTTableColumns.type, null);
        }
        
        public static CTTableColumns parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableColumns)getTypeLoader().parse(file, CTTableColumns.type, options);
        }
        
        public static CTTableColumns parse(final URL u) throws XmlException, IOException {
            return (CTTableColumns)getTypeLoader().parse(u, CTTableColumns.type, null);
        }
        
        public static CTTableColumns parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableColumns)getTypeLoader().parse(u, CTTableColumns.type, options);
        }
        
        public static CTTableColumns parse(final InputStream is) throws XmlException, IOException {
            return (CTTableColumns)getTypeLoader().parse(is, CTTableColumns.type, null);
        }
        
        public static CTTableColumns parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableColumns)getTypeLoader().parse(is, CTTableColumns.type, options);
        }
        
        public static CTTableColumns parse(final Reader r) throws XmlException, IOException {
            return (CTTableColumns)getTypeLoader().parse(r, CTTableColumns.type, null);
        }
        
        public static CTTableColumns parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableColumns)getTypeLoader().parse(r, CTTableColumns.type, options);
        }
        
        public static CTTableColumns parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableColumns)getTypeLoader().parse(sr, CTTableColumns.type, null);
        }
        
        public static CTTableColumns parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableColumns)getTypeLoader().parse(sr, CTTableColumns.type, options);
        }
        
        public static CTTableColumns parse(final Node node) throws XmlException {
            return (CTTableColumns)getTypeLoader().parse(node, CTTableColumns.type, null);
        }
        
        public static CTTableColumns parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableColumns)getTypeLoader().parse(node, CTTableColumns.type, options);
        }
        
        private Factory() {
        }
    }
}
