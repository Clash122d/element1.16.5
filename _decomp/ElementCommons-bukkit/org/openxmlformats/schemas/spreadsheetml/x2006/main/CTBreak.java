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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTBreak extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbreak815etype");
    
    long getId();
    
    XmlUnsignedInt xgetId();
    
    boolean isSetId();
    
    void setId(final long p0);
    
    void xsetId(final XmlUnsignedInt p0);
    
    void unsetId();
    
    long getMin();
    
    XmlUnsignedInt xgetMin();
    
    boolean isSetMin();
    
    void setMin(final long p0);
    
    void xsetMin(final XmlUnsignedInt p0);
    
    void unsetMin();
    
    long getMax();
    
    XmlUnsignedInt xgetMax();
    
    boolean isSetMax();
    
    void setMax(final long p0);
    
    void xsetMax(final XmlUnsignedInt p0);
    
    void unsetMax();
    
    boolean getMan();
    
    XmlBoolean xgetMan();
    
    boolean isSetMan();
    
    void setMan(final boolean p0);
    
    void xsetMan(final XmlBoolean p0);
    
    void unsetMan();
    
    boolean getPt();
    
    XmlBoolean xgetPt();
    
    boolean isSetPt();
    
    void setPt(final boolean p0);
    
    void xsetPt(final XmlBoolean p0);
    
    void unsetPt();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBreak newInstance() {
            return (CTBreak)getTypeLoader().newInstance(CTBreak.type, null);
        }
        
        public static CTBreak newInstance(final XmlOptions options) {
            return (CTBreak)getTypeLoader().newInstance(CTBreak.type, options);
        }
        
        public static CTBreak parse(final String xmlAsString) throws XmlException {
            return (CTBreak)getTypeLoader().parse(xmlAsString, CTBreak.type, null);
        }
        
        public static CTBreak parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBreak)getTypeLoader().parse(xmlAsString, CTBreak.type, options);
        }
        
        public static CTBreak parse(final File file) throws XmlException, IOException {
            return (CTBreak)getTypeLoader().parse(file, CTBreak.type, null);
        }
        
        public static CTBreak parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBreak)getTypeLoader().parse(file, CTBreak.type, options);
        }
        
        public static CTBreak parse(final URL u) throws XmlException, IOException {
            return (CTBreak)getTypeLoader().parse(u, CTBreak.type, null);
        }
        
        public static CTBreak parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBreak)getTypeLoader().parse(u, CTBreak.type, options);
        }
        
        public static CTBreak parse(final InputStream is) throws XmlException, IOException {
            return (CTBreak)getTypeLoader().parse(is, CTBreak.type, null);
        }
        
        public static CTBreak parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBreak)getTypeLoader().parse(is, CTBreak.type, options);
        }
        
        public static CTBreak parse(final Reader r) throws XmlException, IOException {
            return (CTBreak)getTypeLoader().parse(r, CTBreak.type, null);
        }
        
        public static CTBreak parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBreak)getTypeLoader().parse(r, CTBreak.type, options);
        }
        
        public static CTBreak parse(final XMLStreamReader sr) throws XmlException {
            return (CTBreak)getTypeLoader().parse(sr, CTBreak.type, null);
        }
        
        public static CTBreak parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBreak)getTypeLoader().parse(sr, CTBreak.type, options);
        }
        
        public static CTBreak parse(final Node node) throws XmlException {
            return (CTBreak)getTypeLoader().parse(node, CTBreak.type, null);
        }
        
        public static CTBreak parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBreak)getTypeLoader().parse(node, CTBreak.type, options);
        }
        
        private Factory() {
        }
    }
}
