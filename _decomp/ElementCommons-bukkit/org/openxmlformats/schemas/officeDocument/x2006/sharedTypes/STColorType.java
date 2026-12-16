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
import org.apache.xmlbeans.XmlString;

public interface STColorType extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcolortypea86dtype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STColorType newValue(final Object obj) {
            return (STColorType)STColorType.type.newValue(obj);
        }
        
        public static STColorType newInstance() {
            return (STColorType)getTypeLoader().newInstance(STColorType.type, null);
        }
        
        public static STColorType newInstance(final XmlOptions options) {
            return (STColorType)getTypeLoader().newInstance(STColorType.type, options);
        }
        
        public static STColorType parse(final String xmlAsString) throws XmlException {
            return (STColorType)getTypeLoader().parse(xmlAsString, STColorType.type, null);
        }
        
        public static STColorType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STColorType)getTypeLoader().parse(xmlAsString, STColorType.type, options);
        }
        
        public static STColorType parse(final File file) throws XmlException, IOException {
            return (STColorType)getTypeLoader().parse(file, STColorType.type, null);
        }
        
        public static STColorType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STColorType)getTypeLoader().parse(file, STColorType.type, options);
        }
        
        public static STColorType parse(final URL u) throws XmlException, IOException {
            return (STColorType)getTypeLoader().parse(u, STColorType.type, null);
        }
        
        public static STColorType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STColorType)getTypeLoader().parse(u, STColorType.type, options);
        }
        
        public static STColorType parse(final InputStream is) throws XmlException, IOException {
            return (STColorType)getTypeLoader().parse(is, STColorType.type, null);
        }
        
        public static STColorType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STColorType)getTypeLoader().parse(is, STColorType.type, options);
        }
        
        public static STColorType parse(final Reader r) throws XmlException, IOException {
            return (STColorType)getTypeLoader().parse(r, STColorType.type, null);
        }
        
        public static STColorType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STColorType)getTypeLoader().parse(r, STColorType.type, options);
        }
        
        public static STColorType parse(final XMLStreamReader sr) throws XmlException {
            return (STColorType)getTypeLoader().parse(sr, STColorType.type, null);
        }
        
        public static STColorType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STColorType)getTypeLoader().parse(sr, STColorType.type, options);
        }
        
        public static STColorType parse(final Node node) throws XmlException {
            return (STColorType)getTypeLoader().parse(node, STColorType.type, null);
        }
        
        public static STColorType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STColorType)getTypeLoader().parse(node, STColorType.type, options);
        }
        
        private Factory() {
        }
    }
}
