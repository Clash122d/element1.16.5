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

public interface CTField extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfieldc999type");
    
    int getX();
    
    XmlInt xgetX();
    
    void setX(final int p0);
    
    void xsetX(final XmlInt p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTField newInstance() {
            return (CTField)getTypeLoader().newInstance(CTField.type, null);
        }
        
        public static CTField newInstance(final XmlOptions options) {
            return (CTField)getTypeLoader().newInstance(CTField.type, options);
        }
        
        public static CTField parse(final String xmlAsString) throws XmlException {
            return (CTField)getTypeLoader().parse(xmlAsString, CTField.type, null);
        }
        
        public static CTField parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTField)getTypeLoader().parse(xmlAsString, CTField.type, options);
        }
        
        public static CTField parse(final File file) throws XmlException, IOException {
            return (CTField)getTypeLoader().parse(file, CTField.type, null);
        }
        
        public static CTField parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTField)getTypeLoader().parse(file, CTField.type, options);
        }
        
        public static CTField parse(final URL u) throws XmlException, IOException {
            return (CTField)getTypeLoader().parse(u, CTField.type, null);
        }
        
        public static CTField parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTField)getTypeLoader().parse(u, CTField.type, options);
        }
        
        public static CTField parse(final InputStream is) throws XmlException, IOException {
            return (CTField)getTypeLoader().parse(is, CTField.type, null);
        }
        
        public static CTField parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTField)getTypeLoader().parse(is, CTField.type, options);
        }
        
        public static CTField parse(final Reader r) throws XmlException, IOException {
            return (CTField)getTypeLoader().parse(r, CTField.type, null);
        }
        
        public static CTField parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTField)getTypeLoader().parse(r, CTField.type, options);
        }
        
        public static CTField parse(final XMLStreamReader sr) throws XmlException {
            return (CTField)getTypeLoader().parse(sr, CTField.type, null);
        }
        
        public static CTField parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTField)getTypeLoader().parse(sr, CTField.type, options);
        }
        
        public static CTField parse(final Node node) throws XmlException {
            return (CTField)getTypeLoader().parse(node, CTField.type, null);
        }
        
        public static CTField parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTField)getTypeLoader().parse(node, CTField.type, options);
        }
        
        private Factory() {
        }
    }
}
