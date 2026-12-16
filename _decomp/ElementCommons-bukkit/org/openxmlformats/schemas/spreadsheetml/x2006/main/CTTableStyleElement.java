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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTableStyleElement extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablestyleelementa658type");
    
    STTableStyleType.Enum getType();
    
    STTableStyleType xgetType();
    
    void setType(final STTableStyleType.Enum p0);
    
    void xsetType(final STTableStyleType p0);
    
    long getSize();
    
    XmlUnsignedInt xgetSize();
    
    boolean isSetSize();
    
    void setSize(final long p0);
    
    void xsetSize(final XmlUnsignedInt p0);
    
    void unsetSize();
    
    long getDxfId();
    
    STDxfId xgetDxfId();
    
    boolean isSetDxfId();
    
    void setDxfId(final long p0);
    
    void xsetDxfId(final STDxfId p0);
    
    void unsetDxfId();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTableStyleElement newInstance() {
            return (CTTableStyleElement)getTypeLoader().newInstance(CTTableStyleElement.type, null);
        }
        
        public static CTTableStyleElement newInstance(final XmlOptions options) {
            return (CTTableStyleElement)getTypeLoader().newInstance(CTTableStyleElement.type, options);
        }
        
        public static CTTableStyleElement parse(final String xmlAsString) throws XmlException {
            return (CTTableStyleElement)getTypeLoader().parse(xmlAsString, CTTableStyleElement.type, null);
        }
        
        public static CTTableStyleElement parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableStyleElement)getTypeLoader().parse(xmlAsString, CTTableStyleElement.type, options);
        }
        
        public static CTTableStyleElement parse(final File file) throws XmlException, IOException {
            return (CTTableStyleElement)getTypeLoader().parse(file, CTTableStyleElement.type, null);
        }
        
        public static CTTableStyleElement parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleElement)getTypeLoader().parse(file, CTTableStyleElement.type, options);
        }
        
        public static CTTableStyleElement parse(final URL u) throws XmlException, IOException {
            return (CTTableStyleElement)getTypeLoader().parse(u, CTTableStyleElement.type, null);
        }
        
        public static CTTableStyleElement parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleElement)getTypeLoader().parse(u, CTTableStyleElement.type, options);
        }
        
        public static CTTableStyleElement parse(final InputStream is) throws XmlException, IOException {
            return (CTTableStyleElement)getTypeLoader().parse(is, CTTableStyleElement.type, null);
        }
        
        public static CTTableStyleElement parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleElement)getTypeLoader().parse(is, CTTableStyleElement.type, options);
        }
        
        public static CTTableStyleElement parse(final Reader r) throws XmlException, IOException {
            return (CTTableStyleElement)getTypeLoader().parse(r, CTTableStyleElement.type, null);
        }
        
        public static CTTableStyleElement parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleElement)getTypeLoader().parse(r, CTTableStyleElement.type, options);
        }
        
        public static CTTableStyleElement parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableStyleElement)getTypeLoader().parse(sr, CTTableStyleElement.type, null);
        }
        
        public static CTTableStyleElement parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableStyleElement)getTypeLoader().parse(sr, CTTableStyleElement.type, options);
        }
        
        public static CTTableStyleElement parse(final Node node) throws XmlException {
            return (CTTableStyleElement)getTypeLoader().parse(node, CTTableStyleElement.type, null);
        }
        
        public static CTTableStyleElement parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableStyleElement)getTypeLoader().parse(node, CTTableStyleElement.type, options);
        }
        
        private Factory() {
        }
    }
}
