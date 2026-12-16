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

public interface CTItems extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctitemsecdftype");
    
    List<CTItem> getItemList();
    
    CTItem[] getItemArray();
    
    CTItem getItemArray(final int p0);
    
    int sizeOfItemArray();
    
    void setItemArray(final CTItem[] p0);
    
    void setItemArray(final int p0, final CTItem p1);
    
    CTItem insertNewItem(final int p0);
    
    CTItem addNewItem();
    
    void removeItem(final int p0);
    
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
        
        public static CTItems newInstance() {
            return (CTItems)getTypeLoader().newInstance(CTItems.type, null);
        }
        
        public static CTItems newInstance(final XmlOptions options) {
            return (CTItems)getTypeLoader().newInstance(CTItems.type, options);
        }
        
        public static CTItems parse(final String xmlAsString) throws XmlException {
            return (CTItems)getTypeLoader().parse(xmlAsString, CTItems.type, null);
        }
        
        public static CTItems parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTItems)getTypeLoader().parse(xmlAsString, CTItems.type, options);
        }
        
        public static CTItems parse(final File file) throws XmlException, IOException {
            return (CTItems)getTypeLoader().parse(file, CTItems.type, null);
        }
        
        public static CTItems parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTItems)getTypeLoader().parse(file, CTItems.type, options);
        }
        
        public static CTItems parse(final URL u) throws XmlException, IOException {
            return (CTItems)getTypeLoader().parse(u, CTItems.type, null);
        }
        
        public static CTItems parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTItems)getTypeLoader().parse(u, CTItems.type, options);
        }
        
        public static CTItems parse(final InputStream is) throws XmlException, IOException {
            return (CTItems)getTypeLoader().parse(is, CTItems.type, null);
        }
        
        public static CTItems parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTItems)getTypeLoader().parse(is, CTItems.type, options);
        }
        
        public static CTItems parse(final Reader r) throws XmlException, IOException {
            return (CTItems)getTypeLoader().parse(r, CTItems.type, null);
        }
        
        public static CTItems parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTItems)getTypeLoader().parse(r, CTItems.type, options);
        }
        
        public static CTItems parse(final XMLStreamReader sr) throws XmlException {
            return (CTItems)getTypeLoader().parse(sr, CTItems.type, null);
        }
        
        public static CTItems parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTItems)getTypeLoader().parse(sr, CTItems.type, options);
        }
        
        public static CTItems parse(final Node node) throws XmlException {
            return (CTItems)getTypeLoader().parse(node, CTItems.type, null);
        }
        
        public static CTItems parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTItems)getTypeLoader().parse(node, CTItems.type, options);
        }
        
        private Factory() {
        }
    }
}
