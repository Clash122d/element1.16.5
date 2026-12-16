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
import org.apache.xmlbeans.XmlHexBinary;

public interface STUnsignedIntHex extends XmlHexBinary
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stunsignedinthex27datype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STUnsignedIntHex newValue(final Object obj) {
            return (STUnsignedIntHex)STUnsignedIntHex.type.newValue(obj);
        }
        
        public static STUnsignedIntHex newInstance() {
            return (STUnsignedIntHex)getTypeLoader().newInstance(STUnsignedIntHex.type, null);
        }
        
        public static STUnsignedIntHex newInstance(final XmlOptions options) {
            return (STUnsignedIntHex)getTypeLoader().newInstance(STUnsignedIntHex.type, options);
        }
        
        public static STUnsignedIntHex parse(final String xmlAsString) throws XmlException {
            return (STUnsignedIntHex)getTypeLoader().parse(xmlAsString, STUnsignedIntHex.type, null);
        }
        
        public static STUnsignedIntHex parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STUnsignedIntHex)getTypeLoader().parse(xmlAsString, STUnsignedIntHex.type, options);
        }
        
        public static STUnsignedIntHex parse(final File file) throws XmlException, IOException {
            return (STUnsignedIntHex)getTypeLoader().parse(file, STUnsignedIntHex.type, null);
        }
        
        public static STUnsignedIntHex parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STUnsignedIntHex)getTypeLoader().parse(file, STUnsignedIntHex.type, options);
        }
        
        public static STUnsignedIntHex parse(final URL u) throws XmlException, IOException {
            return (STUnsignedIntHex)getTypeLoader().parse(u, STUnsignedIntHex.type, null);
        }
        
        public static STUnsignedIntHex parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STUnsignedIntHex)getTypeLoader().parse(u, STUnsignedIntHex.type, options);
        }
        
        public static STUnsignedIntHex parse(final InputStream is) throws XmlException, IOException {
            return (STUnsignedIntHex)getTypeLoader().parse(is, STUnsignedIntHex.type, null);
        }
        
        public static STUnsignedIntHex parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STUnsignedIntHex)getTypeLoader().parse(is, STUnsignedIntHex.type, options);
        }
        
        public static STUnsignedIntHex parse(final Reader r) throws XmlException, IOException {
            return (STUnsignedIntHex)getTypeLoader().parse(r, STUnsignedIntHex.type, null);
        }
        
        public static STUnsignedIntHex parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STUnsignedIntHex)getTypeLoader().parse(r, STUnsignedIntHex.type, options);
        }
        
        public static STUnsignedIntHex parse(final XMLStreamReader sr) throws XmlException {
            return (STUnsignedIntHex)getTypeLoader().parse(sr, STUnsignedIntHex.type, null);
        }
        
        public static STUnsignedIntHex parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STUnsignedIntHex)getTypeLoader().parse(sr, STUnsignedIntHex.type, options);
        }
        
        public static STUnsignedIntHex parse(final Node node) throws XmlException {
            return (STUnsignedIntHex)getTypeLoader().parse(node, STUnsignedIntHex.type, null);
        }
        
        public static STUnsignedIntHex parse(final Node node, final XmlOptions options) throws XmlException {
            return (STUnsignedIntHex)getTypeLoader().parse(node, STUnsignedIntHex.type, options);
        }
        
        private Factory() {
        }
    }
}
