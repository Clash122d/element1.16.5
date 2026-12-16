// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.sharedTypes;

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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;

public interface STOnOff extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stonoff9300type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STOnOff newValue(final Object obj) {
            return (STOnOff)STOnOff.type.newValue(obj);
        }
        
        public static STOnOff newInstance() {
            return (STOnOff)getTypeLoader().newInstance(STOnOff.type, null);
        }
        
        public static STOnOff newInstance(final XmlOptions options) {
            return (STOnOff)getTypeLoader().newInstance(STOnOff.type, options);
        }
        
        public static STOnOff parse(final String xmlAsString) throws XmlException {
            return (STOnOff)getTypeLoader().parse(xmlAsString, STOnOff.type, null);
        }
        
        public static STOnOff parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STOnOff)getTypeLoader().parse(xmlAsString, STOnOff.type, options);
        }
        
        public static STOnOff parse(final File file) throws XmlException, IOException {
            return (STOnOff)getTypeLoader().parse(file, STOnOff.type, null);
        }
        
        public static STOnOff parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STOnOff)getTypeLoader().parse(file, STOnOff.type, options);
        }
        
        public static STOnOff parse(final URL u) throws XmlException, IOException {
            return (STOnOff)getTypeLoader().parse(u, STOnOff.type, null);
        }
        
        public static STOnOff parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STOnOff)getTypeLoader().parse(u, STOnOff.type, options);
        }
        
        public static STOnOff parse(final InputStream is) throws XmlException, IOException {
            return (STOnOff)getTypeLoader().parse(is, STOnOff.type, null);
        }
        
        public static STOnOff parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STOnOff)getTypeLoader().parse(is, STOnOff.type, options);
        }
        
        public static STOnOff parse(final Reader r) throws XmlException, IOException {
            return (STOnOff)getTypeLoader().parse(r, STOnOff.type, null);
        }
        
        public static STOnOff parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STOnOff)getTypeLoader().parse(r, STOnOff.type, options);
        }
        
        public static STOnOff parse(final XMLStreamReader sr) throws XmlException {
            return (STOnOff)getTypeLoader().parse(sr, STOnOff.type, null);
        }
        
        public static STOnOff parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STOnOff)getTypeLoader().parse(sr, STOnOff.type, options);
        }
        
        public static STOnOff parse(final Node node) throws XmlException {
            return (STOnOff)getTypeLoader().parse(node, STOnOff.type, null);
        }
        
        public static STOnOff parse(final Node node, final XmlOptions options) throws XmlException {
            return (STOnOff)getTypeLoader().parse(node, STOnOff.type, options);
        }
        
        private Factory() {
        }
    }
}
