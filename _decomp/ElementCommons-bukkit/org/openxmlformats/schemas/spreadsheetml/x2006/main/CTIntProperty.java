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
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTIntProperty extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctintproperty32c3type");
    
    int getVal();
    
    XmlInt xgetVal();
    
    void setVal(final int p0);
    
    void xsetVal(final XmlInt p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTIntProperty newInstance() {
            return (CTIntProperty)getTypeLoader().newInstance(CTIntProperty.type, null);
        }
        
        public static CTIntProperty newInstance(final XmlOptions options) {
            return (CTIntProperty)getTypeLoader().newInstance(CTIntProperty.type, options);
        }
        
        public static CTIntProperty parse(final String xmlAsString) throws XmlException {
            return (CTIntProperty)getTypeLoader().parse(xmlAsString, CTIntProperty.type, null);
        }
        
        public static CTIntProperty parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTIntProperty)getTypeLoader().parse(xmlAsString, CTIntProperty.type, options);
        }
        
        public static CTIntProperty parse(final File file) throws XmlException, IOException {
            return (CTIntProperty)getTypeLoader().parse(file, CTIntProperty.type, null);
        }
        
        public static CTIntProperty parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTIntProperty)getTypeLoader().parse(file, CTIntProperty.type, options);
        }
        
        public static CTIntProperty parse(final URL u) throws XmlException, IOException {
            return (CTIntProperty)getTypeLoader().parse(u, CTIntProperty.type, null);
        }
        
        public static CTIntProperty parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTIntProperty)getTypeLoader().parse(u, CTIntProperty.type, options);
        }
        
        public static CTIntProperty parse(final InputStream is) throws XmlException, IOException {
            return (CTIntProperty)getTypeLoader().parse(is, CTIntProperty.type, null);
        }
        
        public static CTIntProperty parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTIntProperty)getTypeLoader().parse(is, CTIntProperty.type, options);
        }
        
        public static CTIntProperty parse(final Reader r) throws XmlException, IOException {
            return (CTIntProperty)getTypeLoader().parse(r, CTIntProperty.type, null);
        }
        
        public static CTIntProperty parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTIntProperty)getTypeLoader().parse(r, CTIntProperty.type, options);
        }
        
        public static CTIntProperty parse(final XMLStreamReader sr) throws XmlException {
            return (CTIntProperty)getTypeLoader().parse(sr, CTIntProperty.type, null);
        }
        
        public static CTIntProperty parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTIntProperty)getTypeLoader().parse(sr, CTIntProperty.type, options);
        }
        
        public static CTIntProperty parse(final Node node) throws XmlException {
            return (CTIntProperty)getTypeLoader().parse(node, CTIntProperty.type, null);
        }
        
        public static CTIntProperty parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTIntProperty)getTypeLoader().parse(node, CTIntProperty.type, options);
        }
        
        private Factory() {
        }
    }
}
