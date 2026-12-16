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

public interface CTCellStyleXfs extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcellstylexfsa81ftype");
    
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
        
        public static CTCellStyleXfs newInstance() {
            return (CTCellStyleXfs)getTypeLoader().newInstance(CTCellStyleXfs.type, null);
        }
        
        public static CTCellStyleXfs newInstance(final XmlOptions options) {
            return (CTCellStyleXfs)getTypeLoader().newInstance(CTCellStyleXfs.type, options);
        }
        
        public static CTCellStyleXfs parse(final String xmlAsString) throws XmlException {
            return (CTCellStyleXfs)getTypeLoader().parse(xmlAsString, CTCellStyleXfs.type, null);
        }
        
        public static CTCellStyleXfs parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCellStyleXfs)getTypeLoader().parse(xmlAsString, CTCellStyleXfs.type, options);
        }
        
        public static CTCellStyleXfs parse(final File file) throws XmlException, IOException {
            return (CTCellStyleXfs)getTypeLoader().parse(file, CTCellStyleXfs.type, null);
        }
        
        public static CTCellStyleXfs parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCellStyleXfs)getTypeLoader().parse(file, CTCellStyleXfs.type, options);
        }
        
        public static CTCellStyleXfs parse(final URL u) throws XmlException, IOException {
            return (CTCellStyleXfs)getTypeLoader().parse(u, CTCellStyleXfs.type, null);
        }
        
        public static CTCellStyleXfs parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCellStyleXfs)getTypeLoader().parse(u, CTCellStyleXfs.type, options);
        }
        
        public static CTCellStyleXfs parse(final InputStream is) throws XmlException, IOException {
            return (CTCellStyleXfs)getTypeLoader().parse(is, CTCellStyleXfs.type, null);
        }
        
        public static CTCellStyleXfs parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCellStyleXfs)getTypeLoader().parse(is, CTCellStyleXfs.type, options);
        }
        
        public static CTCellStyleXfs parse(final Reader r) throws XmlException, IOException {
            return (CTCellStyleXfs)getTypeLoader().parse(r, CTCellStyleXfs.type, null);
        }
        
        public static CTCellStyleXfs parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCellStyleXfs)getTypeLoader().parse(r, CTCellStyleXfs.type, options);
        }
        
        public static CTCellStyleXfs parse(final XMLStreamReader sr) throws XmlException {
            return (CTCellStyleXfs)getTypeLoader().parse(sr, CTCellStyleXfs.type, null);
        }
        
        public static CTCellStyleXfs parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCellStyleXfs)getTypeLoader().parse(sr, CTCellStyleXfs.type, options);
        }
        
        public static CTCellStyleXfs parse(final Node node) throws XmlException {
            return (CTCellStyleXfs)getTypeLoader().parse(node, CTCellStyleXfs.type, null);
        }
        
        public static CTCellStyleXfs parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCellStyleXfs)getTypeLoader().parse(node, CTCellStyleXfs.type, options);
        }
        
        private Factory() {
        }
    }
}
