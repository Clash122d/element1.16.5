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

public interface CTDxfs extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdxfsb26atype");
    
    List<CTDxf> getDxfList();
    
    CTDxf[] getDxfArray();
    
    CTDxf getDxfArray(final int p0);
    
    int sizeOfDxfArray();
    
    void setDxfArray(final CTDxf[] p0);
    
    void setDxfArray(final int p0, final CTDxf p1);
    
    CTDxf insertNewDxf(final int p0);
    
    CTDxf addNewDxf();
    
    void removeDxf(final int p0);
    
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
        
        public static CTDxfs newInstance() {
            return (CTDxfs)getTypeLoader().newInstance(CTDxfs.type, null);
        }
        
        public static CTDxfs newInstance(final XmlOptions options) {
            return (CTDxfs)getTypeLoader().newInstance(CTDxfs.type, options);
        }
        
        public static CTDxfs parse(final String xmlAsString) throws XmlException {
            return (CTDxfs)getTypeLoader().parse(xmlAsString, CTDxfs.type, null);
        }
        
        public static CTDxfs parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDxfs)getTypeLoader().parse(xmlAsString, CTDxfs.type, options);
        }
        
        public static CTDxfs parse(final File file) throws XmlException, IOException {
            return (CTDxfs)getTypeLoader().parse(file, CTDxfs.type, null);
        }
        
        public static CTDxfs parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDxfs)getTypeLoader().parse(file, CTDxfs.type, options);
        }
        
        public static CTDxfs parse(final URL u) throws XmlException, IOException {
            return (CTDxfs)getTypeLoader().parse(u, CTDxfs.type, null);
        }
        
        public static CTDxfs parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDxfs)getTypeLoader().parse(u, CTDxfs.type, options);
        }
        
        public static CTDxfs parse(final InputStream is) throws XmlException, IOException {
            return (CTDxfs)getTypeLoader().parse(is, CTDxfs.type, null);
        }
        
        public static CTDxfs parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDxfs)getTypeLoader().parse(is, CTDxfs.type, options);
        }
        
        public static CTDxfs parse(final Reader r) throws XmlException, IOException {
            return (CTDxfs)getTypeLoader().parse(r, CTDxfs.type, null);
        }
        
        public static CTDxfs parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDxfs)getTypeLoader().parse(r, CTDxfs.type, options);
        }
        
        public static CTDxfs parse(final XMLStreamReader sr) throws XmlException {
            return (CTDxfs)getTypeLoader().parse(sr, CTDxfs.type, null);
        }
        
        public static CTDxfs parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDxfs)getTypeLoader().parse(sr, CTDxfs.type, options);
        }
        
        public static CTDxfs parse(final Node node) throws XmlException {
            return (CTDxfs)getTypeLoader().parse(node, CTDxfs.type, null);
        }
        
        public static CTDxfs parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDxfs)getTypeLoader().parse(node, CTDxfs.type, options);
        }
        
        private Factory() {
        }
    }
}
