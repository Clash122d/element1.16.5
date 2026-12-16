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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlUnsignedInt;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTableStyles extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablestyles872ftype");
    
    List<CTTableStyle> getTableStyleList();
    
    CTTableStyle[] getTableStyleArray();
    
    CTTableStyle getTableStyleArray(final int p0);
    
    int sizeOfTableStyleArray();
    
    void setTableStyleArray(final CTTableStyle[] p0);
    
    void setTableStyleArray(final int p0, final CTTableStyle p1);
    
    CTTableStyle insertNewTableStyle(final int p0);
    
    CTTableStyle addNewTableStyle();
    
    void removeTableStyle(final int p0);
    
    long getCount();
    
    XmlUnsignedInt xgetCount();
    
    boolean isSetCount();
    
    void setCount(final long p0);
    
    void xsetCount(final XmlUnsignedInt p0);
    
    void unsetCount();
    
    String getDefaultTableStyle();
    
    XmlString xgetDefaultTableStyle();
    
    boolean isSetDefaultTableStyle();
    
    void setDefaultTableStyle(final String p0);
    
    void xsetDefaultTableStyle(final XmlString p0);
    
    void unsetDefaultTableStyle();
    
    String getDefaultPivotStyle();
    
    XmlString xgetDefaultPivotStyle();
    
    boolean isSetDefaultPivotStyle();
    
    void setDefaultPivotStyle(final String p0);
    
    void xsetDefaultPivotStyle(final XmlString p0);
    
    void unsetDefaultPivotStyle();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTableStyles newInstance() {
            return (CTTableStyles)getTypeLoader().newInstance(CTTableStyles.type, null);
        }
        
        public static CTTableStyles newInstance(final XmlOptions options) {
            return (CTTableStyles)getTypeLoader().newInstance(CTTableStyles.type, options);
        }
        
        public static CTTableStyles parse(final String xmlAsString) throws XmlException {
            return (CTTableStyles)getTypeLoader().parse(xmlAsString, CTTableStyles.type, null);
        }
        
        public static CTTableStyles parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableStyles)getTypeLoader().parse(xmlAsString, CTTableStyles.type, options);
        }
        
        public static CTTableStyles parse(final File file) throws XmlException, IOException {
            return (CTTableStyles)getTypeLoader().parse(file, CTTableStyles.type, null);
        }
        
        public static CTTableStyles parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyles)getTypeLoader().parse(file, CTTableStyles.type, options);
        }
        
        public static CTTableStyles parse(final URL u) throws XmlException, IOException {
            return (CTTableStyles)getTypeLoader().parse(u, CTTableStyles.type, null);
        }
        
        public static CTTableStyles parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyles)getTypeLoader().parse(u, CTTableStyles.type, options);
        }
        
        public static CTTableStyles parse(final InputStream is) throws XmlException, IOException {
            return (CTTableStyles)getTypeLoader().parse(is, CTTableStyles.type, null);
        }
        
        public static CTTableStyles parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyles)getTypeLoader().parse(is, CTTableStyles.type, options);
        }
        
        public static CTTableStyles parse(final Reader r) throws XmlException, IOException {
            return (CTTableStyles)getTypeLoader().parse(r, CTTableStyles.type, null);
        }
        
        public static CTTableStyles parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyles)getTypeLoader().parse(r, CTTableStyles.type, options);
        }
        
        public static CTTableStyles parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableStyles)getTypeLoader().parse(sr, CTTableStyles.type, null);
        }
        
        public static CTTableStyles parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableStyles)getTypeLoader().parse(sr, CTTableStyles.type, options);
        }
        
        public static CTTableStyles parse(final Node node) throws XmlException {
            return (CTTableStyles)getTypeLoader().parse(node, CTTableStyles.type, null);
        }
        
        public static CTTableStyles parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableStyles)getTypeLoader().parse(node, CTTableStyles.type, options);
        }
        
        private Factory() {
        }
    }
}
