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

public interface CTFills extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfills2c6ftype");
    
    List<CTFill> getFillList();
    
    CTFill[] getFillArray();
    
    CTFill getFillArray(final int p0);
    
    int sizeOfFillArray();
    
    void setFillArray(final CTFill[] p0);
    
    void setFillArray(final int p0, final CTFill p1);
    
    CTFill insertNewFill(final int p0);
    
    CTFill addNewFill();
    
    void removeFill(final int p0);
    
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
        
        public static CTFills newInstance() {
            return (CTFills)getTypeLoader().newInstance(CTFills.type, null);
        }
        
        public static CTFills newInstance(final XmlOptions options) {
            return (CTFills)getTypeLoader().newInstance(CTFills.type, options);
        }
        
        public static CTFills parse(final String xmlAsString) throws XmlException {
            return (CTFills)getTypeLoader().parse(xmlAsString, CTFills.type, null);
        }
        
        public static CTFills parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFills)getTypeLoader().parse(xmlAsString, CTFills.type, options);
        }
        
        public static CTFills parse(final File file) throws XmlException, IOException {
            return (CTFills)getTypeLoader().parse(file, CTFills.type, null);
        }
        
        public static CTFills parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFills)getTypeLoader().parse(file, CTFills.type, options);
        }
        
        public static CTFills parse(final URL u) throws XmlException, IOException {
            return (CTFills)getTypeLoader().parse(u, CTFills.type, null);
        }
        
        public static CTFills parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFills)getTypeLoader().parse(u, CTFills.type, options);
        }
        
        public static CTFills parse(final InputStream is) throws XmlException, IOException {
            return (CTFills)getTypeLoader().parse(is, CTFills.type, null);
        }
        
        public static CTFills parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFills)getTypeLoader().parse(is, CTFills.type, options);
        }
        
        public static CTFills parse(final Reader r) throws XmlException, IOException {
            return (CTFills)getTypeLoader().parse(r, CTFills.type, null);
        }
        
        public static CTFills parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFills)getTypeLoader().parse(r, CTFills.type, options);
        }
        
        public static CTFills parse(final XMLStreamReader sr) throws XmlException {
            return (CTFills)getTypeLoader().parse(sr, CTFills.type, null);
        }
        
        public static CTFills parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFills)getTypeLoader().parse(sr, CTFills.type, options);
        }
        
        public static CTFills parse(final Node node) throws XmlException {
            return (CTFills)getTypeLoader().parse(node, CTFills.type, null);
        }
        
        public static CTFills parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFills)getTypeLoader().parse(node, CTFills.type, options);
        }
        
        private Factory() {
        }
    }
}
