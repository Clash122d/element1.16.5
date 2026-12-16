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

public interface CTCellXfs extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcellxfs1322type");
    
    List<CTXf> getXfList();
    
    CTXf[] getXfArray();
    
    CTXf getXfArray(final int p0);
    
    int sizeOfXfArray();
    
    void setXfArray(final CTXf[] p0);
    
    void setXfArray(final int p0, final CTXf p1);
    
    CTXf insertNewXf(final int p0);
    
    CTXf addNewXf();
    
    void removeXf(final int p0);
    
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
        
        public static CTCellXfs newInstance() {
            return (CTCellXfs)getTypeLoader().newInstance(CTCellXfs.type, null);
        }
        
        public static CTCellXfs newInstance(final XmlOptions options) {
            return (CTCellXfs)getTypeLoader().newInstance(CTCellXfs.type, options);
        }
        
        public static CTCellXfs parse(final String xmlAsString) throws XmlException {
            return (CTCellXfs)getTypeLoader().parse(xmlAsString, CTCellXfs.type, null);
        }
        
        public static CTCellXfs parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCellXfs)getTypeLoader().parse(xmlAsString, CTCellXfs.type, options);
        }
        
        public static CTCellXfs parse(final File file) throws XmlException, IOException {
            return (CTCellXfs)getTypeLoader().parse(file, CTCellXfs.type, null);
        }
        
        public static CTCellXfs parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCellXfs)getTypeLoader().parse(file, CTCellXfs.type, options);
        }
        
        public static CTCellXfs parse(final URL u) throws XmlException, IOException {
            return (CTCellXfs)getTypeLoader().parse(u, CTCellXfs.type, null);
        }
        
        public static CTCellXfs parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCellXfs)getTypeLoader().parse(u, CTCellXfs.type, options);
        }
        
        public static CTCellXfs parse(final InputStream is) throws XmlException, IOException {
            return (CTCellXfs)getTypeLoader().parse(is, CTCellXfs.type, null);
        }
        
        public static CTCellXfs parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCellXfs)getTypeLoader().parse(is, CTCellXfs.type, options);
        }
        
        public static CTCellXfs parse(final Reader r) throws XmlException, IOException {
            return (CTCellXfs)getTypeLoader().parse(r, CTCellXfs.type, null);
        }
        
        public static CTCellXfs parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCellXfs)getTypeLoader().parse(r, CTCellXfs.type, options);
        }
        
        public static CTCellXfs parse(final XMLStreamReader sr) throws XmlException {
            return (CTCellXfs)getTypeLoader().parse(sr, CTCellXfs.type, null);
        }
        
        public static CTCellXfs parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCellXfs)getTypeLoader().parse(sr, CTCellXfs.type, options);
        }
        
        public static CTCellXfs parse(final Node node) throws XmlException {
            return (CTCellXfs)getTypeLoader().parse(node, CTCellXfs.type, null);
        }
        
        public static CTCellXfs parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCellXfs)getTypeLoader().parse(node, CTCellXfs.type, options);
        }
        
        private Factory() {
        }
    }
}
