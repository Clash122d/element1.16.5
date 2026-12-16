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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTBooleanProperty extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbooleanproperty1f3ctype");
    
    boolean getVal();
    
    XmlBoolean xgetVal();
    
    boolean isSetVal();
    
    void setVal(final boolean p0);
    
    void xsetVal(final XmlBoolean p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBooleanProperty newInstance() {
            return (CTBooleanProperty)getTypeLoader().newInstance(CTBooleanProperty.type, null);
        }
        
        public static CTBooleanProperty newInstance(final XmlOptions options) {
            return (CTBooleanProperty)getTypeLoader().newInstance(CTBooleanProperty.type, options);
        }
        
        public static CTBooleanProperty parse(final String xmlAsString) throws XmlException {
            return (CTBooleanProperty)getTypeLoader().parse(xmlAsString, CTBooleanProperty.type, null);
        }
        
        public static CTBooleanProperty parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBooleanProperty)getTypeLoader().parse(xmlAsString, CTBooleanProperty.type, options);
        }
        
        public static CTBooleanProperty parse(final File file) throws XmlException, IOException {
            return (CTBooleanProperty)getTypeLoader().parse(file, CTBooleanProperty.type, null);
        }
        
        public static CTBooleanProperty parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBooleanProperty)getTypeLoader().parse(file, CTBooleanProperty.type, options);
        }
        
        public static CTBooleanProperty parse(final URL u) throws XmlException, IOException {
            return (CTBooleanProperty)getTypeLoader().parse(u, CTBooleanProperty.type, null);
        }
        
        public static CTBooleanProperty parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBooleanProperty)getTypeLoader().parse(u, CTBooleanProperty.type, options);
        }
        
        public static CTBooleanProperty parse(final InputStream is) throws XmlException, IOException {
            return (CTBooleanProperty)getTypeLoader().parse(is, CTBooleanProperty.type, null);
        }
        
        public static CTBooleanProperty parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBooleanProperty)getTypeLoader().parse(is, CTBooleanProperty.type, options);
        }
        
        public static CTBooleanProperty parse(final Reader r) throws XmlException, IOException {
            return (CTBooleanProperty)getTypeLoader().parse(r, CTBooleanProperty.type, null);
        }
        
        public static CTBooleanProperty parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBooleanProperty)getTypeLoader().parse(r, CTBooleanProperty.type, options);
        }
        
        public static CTBooleanProperty parse(final XMLStreamReader sr) throws XmlException {
            return (CTBooleanProperty)getTypeLoader().parse(sr, CTBooleanProperty.type, null);
        }
        
        public static CTBooleanProperty parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBooleanProperty)getTypeLoader().parse(sr, CTBooleanProperty.type, options);
        }
        
        public static CTBooleanProperty parse(final Node node) throws XmlException {
            return (CTBooleanProperty)getTypeLoader().parse(node, CTBooleanProperty.type, null);
        }
        
        public static CTBooleanProperty parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBooleanProperty)getTypeLoader().parse(node, CTBooleanProperty.type, options);
        }
        
        private Factory() {
        }
    }
}
