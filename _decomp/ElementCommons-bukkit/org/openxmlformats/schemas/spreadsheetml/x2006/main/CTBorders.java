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

public interface CTBorders extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctborders0d66type");
    
    List<CTBorder> getBorderList();
    
    CTBorder[] getBorderArray();
    
    CTBorder getBorderArray(final int p0);
    
    int sizeOfBorderArray();
    
    void setBorderArray(final CTBorder[] p0);
    
    void setBorderArray(final int p0, final CTBorder p1);
    
    CTBorder insertNewBorder(final int p0);
    
    CTBorder addNewBorder();
    
    void removeBorder(final int p0);
    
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
        
        public static CTBorders newInstance() {
            return (CTBorders)getTypeLoader().newInstance(CTBorders.type, null);
        }
        
        public static CTBorders newInstance(final XmlOptions options) {
            return (CTBorders)getTypeLoader().newInstance(CTBorders.type, options);
        }
        
        public static CTBorders parse(final String xmlAsString) throws XmlException {
            return (CTBorders)getTypeLoader().parse(xmlAsString, CTBorders.type, null);
        }
        
        public static CTBorders parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBorders)getTypeLoader().parse(xmlAsString, CTBorders.type, options);
        }
        
        public static CTBorders parse(final File file) throws XmlException, IOException {
            return (CTBorders)getTypeLoader().parse(file, CTBorders.type, null);
        }
        
        public static CTBorders parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBorders)getTypeLoader().parse(file, CTBorders.type, options);
        }
        
        public static CTBorders parse(final URL u) throws XmlException, IOException {
            return (CTBorders)getTypeLoader().parse(u, CTBorders.type, null);
        }
        
        public static CTBorders parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBorders)getTypeLoader().parse(u, CTBorders.type, options);
        }
        
        public static CTBorders parse(final InputStream is) throws XmlException, IOException {
            return (CTBorders)getTypeLoader().parse(is, CTBorders.type, null);
        }
        
        public static CTBorders parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBorders)getTypeLoader().parse(is, CTBorders.type, options);
        }
        
        public static CTBorders parse(final Reader r) throws XmlException, IOException {
            return (CTBorders)getTypeLoader().parse(r, CTBorders.type, null);
        }
        
        public static CTBorders parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBorders)getTypeLoader().parse(r, CTBorders.type, options);
        }
        
        public static CTBorders parse(final XMLStreamReader sr) throws XmlException {
            return (CTBorders)getTypeLoader().parse(sr, CTBorders.type, null);
        }
        
        public static CTBorders parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBorders)getTypeLoader().parse(sr, CTBorders.type, options);
        }
        
        public static CTBorders parse(final Node node) throws XmlException {
            return (CTBorders)getTypeLoader().parse(node, CTBorders.type, null);
        }
        
        public static CTBorders parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBorders)getTypeLoader().parse(node, CTBorders.type, options);
        }
        
        private Factory() {
        }
    }
}
