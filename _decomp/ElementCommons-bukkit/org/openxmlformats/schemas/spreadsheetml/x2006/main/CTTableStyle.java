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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTableStyle extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablestylea24ctype");
    
    List<CTTableStyleElement> getTableStyleElementList();
    
    CTTableStyleElement[] getTableStyleElementArray();
    
    CTTableStyleElement getTableStyleElementArray(final int p0);
    
    int sizeOfTableStyleElementArray();
    
    void setTableStyleElementArray(final CTTableStyleElement[] p0);
    
    void setTableStyleElementArray(final int p0, final CTTableStyleElement p1);
    
    CTTableStyleElement insertNewTableStyleElement(final int p0);
    
    CTTableStyleElement addNewTableStyleElement();
    
    void removeTableStyleElement(final int p0);
    
    String getName();
    
    XmlString xgetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlString p0);
    
    boolean getPivot();
    
    XmlBoolean xgetPivot();
    
    boolean isSetPivot();
    
    void setPivot(final boolean p0);
    
    void xsetPivot(final XmlBoolean p0);
    
    void unsetPivot();
    
    boolean getTable();
    
    XmlBoolean xgetTable();
    
    boolean isSetTable();
    
    void setTable(final boolean p0);
    
    void xsetTable(final XmlBoolean p0);
    
    void unsetTable();
    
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
        
        public static CTTableStyle newInstance() {
            return (CTTableStyle)getTypeLoader().newInstance(CTTableStyle.type, null);
        }
        
        public static CTTableStyle newInstance(final XmlOptions options) {
            return (CTTableStyle)getTypeLoader().newInstance(CTTableStyle.type, options);
        }
        
        public static CTTableStyle parse(final String xmlAsString) throws XmlException {
            return (CTTableStyle)getTypeLoader().parse(xmlAsString, CTTableStyle.type, null);
        }
        
        public static CTTableStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableStyle)getTypeLoader().parse(xmlAsString, CTTableStyle.type, options);
        }
        
        public static CTTableStyle parse(final File file) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(file, CTTableStyle.type, null);
        }
        
        public static CTTableStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(file, CTTableStyle.type, options);
        }
        
        public static CTTableStyle parse(final URL u) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(u, CTTableStyle.type, null);
        }
        
        public static CTTableStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(u, CTTableStyle.type, options);
        }
        
        public static CTTableStyle parse(final InputStream is) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(is, CTTableStyle.type, null);
        }
        
        public static CTTableStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(is, CTTableStyle.type, options);
        }
        
        public static CTTableStyle parse(final Reader r) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(r, CTTableStyle.type, null);
        }
        
        public static CTTableStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(r, CTTableStyle.type, options);
        }
        
        public static CTTableStyle parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableStyle)getTypeLoader().parse(sr, CTTableStyle.type, null);
        }
        
        public static CTTableStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableStyle)getTypeLoader().parse(sr, CTTableStyle.type, options);
        }
        
        public static CTTableStyle parse(final Node node) throws XmlException {
            return (CTTableStyle)getTypeLoader().parse(node, CTTableStyle.type, null);
        }
        
        public static CTTableStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableStyle)getTypeLoader().parse(node, CTTableStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
