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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlString;

public interface STXmlDataType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stxmldatatyped64atype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STXmlDataType newValue(final Object obj) {
            return (STXmlDataType)STXmlDataType.type.newValue(obj);
        }
        
        public static STXmlDataType newInstance() {
            return (STXmlDataType)getTypeLoader().newInstance(STXmlDataType.type, null);
        }
        
        public static STXmlDataType newInstance(final XmlOptions options) {
            return (STXmlDataType)getTypeLoader().newInstance(STXmlDataType.type, options);
        }
        
        public static STXmlDataType parse(final String xmlAsString) throws XmlException {
            return (STXmlDataType)getTypeLoader().parse(xmlAsString, STXmlDataType.type, null);
        }
        
        public static STXmlDataType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STXmlDataType)getTypeLoader().parse(xmlAsString, STXmlDataType.type, options);
        }
        
        public static STXmlDataType parse(final File file) throws XmlException, IOException {
            return (STXmlDataType)getTypeLoader().parse(file, STXmlDataType.type, null);
        }
        
        public static STXmlDataType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STXmlDataType)getTypeLoader().parse(file, STXmlDataType.type, options);
        }
        
        public static STXmlDataType parse(final URL u) throws XmlException, IOException {
            return (STXmlDataType)getTypeLoader().parse(u, STXmlDataType.type, null);
        }
        
        public static STXmlDataType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STXmlDataType)getTypeLoader().parse(u, STXmlDataType.type, options);
        }
        
        public static STXmlDataType parse(final InputStream is) throws XmlException, IOException {
            return (STXmlDataType)getTypeLoader().parse(is, STXmlDataType.type, null);
        }
        
        public static STXmlDataType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STXmlDataType)getTypeLoader().parse(is, STXmlDataType.type, options);
        }
        
        public static STXmlDataType parse(final Reader r) throws XmlException, IOException {
            return (STXmlDataType)getTypeLoader().parse(r, STXmlDataType.type, null);
        }
        
        public static STXmlDataType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STXmlDataType)getTypeLoader().parse(r, STXmlDataType.type, options);
        }
        
        public static STXmlDataType parse(final XMLStreamReader sr) throws XmlException {
            return (STXmlDataType)getTypeLoader().parse(sr, STXmlDataType.type, null);
        }
        
        public static STXmlDataType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STXmlDataType)getTypeLoader().parse(sr, STXmlDataType.type, options);
        }
        
        public static STXmlDataType parse(final Node node) throws XmlException {
            return (STXmlDataType)getTypeLoader().parse(node, STXmlDataType.type, null);
        }
        
        public static STXmlDataType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STXmlDataType)getTypeLoader().parse(node, STXmlDataType.type, options);
        }
        
        private Factory() {
        }
    }
}
