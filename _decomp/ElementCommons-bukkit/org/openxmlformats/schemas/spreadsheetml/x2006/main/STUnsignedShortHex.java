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

public interface STUnsignedShortHex extends XmlHexBinary
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stunsignedshorthex0bedtype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STUnsignedShortHex newValue(final Object obj) {
            return (STUnsignedShortHex)STUnsignedShortHex.type.newValue(obj);
        }
        
        public static STUnsignedShortHex newInstance() {
            return (STUnsignedShortHex)getTypeLoader().newInstance(STUnsignedShortHex.type, null);
        }
        
        public static STUnsignedShortHex newInstance(final XmlOptions options) {
            return (STUnsignedShortHex)getTypeLoader().newInstance(STUnsignedShortHex.type, options);
        }
        
        public static STUnsignedShortHex parse(final String xmlAsString) throws XmlException {
            return (STUnsignedShortHex)getTypeLoader().parse(xmlAsString, STUnsignedShortHex.type, null);
        }
        
        public static STUnsignedShortHex parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STUnsignedShortHex)getTypeLoader().parse(xmlAsString, STUnsignedShortHex.type, options);
        }
        
        public static STUnsignedShortHex parse(final File file) throws XmlException, IOException {
            return (STUnsignedShortHex)getTypeLoader().parse(file, STUnsignedShortHex.type, null);
        }
        
        public static STUnsignedShortHex parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STUnsignedShortHex)getTypeLoader().parse(file, STUnsignedShortHex.type, options);
        }
        
        public static STUnsignedShortHex parse(final URL u) throws XmlException, IOException {
            return (STUnsignedShortHex)getTypeLoader().parse(u, STUnsignedShortHex.type, null);
        }
        
        public static STUnsignedShortHex parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STUnsignedShortHex)getTypeLoader().parse(u, STUnsignedShortHex.type, options);
        }
        
        public static STUnsignedShortHex parse(final InputStream is) throws XmlException, IOException {
            return (STUnsignedShortHex)getTypeLoader().parse(is, STUnsignedShortHex.type, null);
        }
        
        public static STUnsignedShortHex parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STUnsignedShortHex)getTypeLoader().parse(is, STUnsignedShortHex.type, options);
        }
        
        public static STUnsignedShortHex parse(final Reader r) throws XmlException, IOException {
            return (STUnsignedShortHex)getTypeLoader().parse(r, STUnsignedShortHex.type, null);
        }
        
        public static STUnsignedShortHex parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STUnsignedShortHex)getTypeLoader().parse(r, STUnsignedShortHex.type, options);
        }
        
        public static STUnsignedShortHex parse(final XMLStreamReader sr) throws XmlException {
            return (STUnsignedShortHex)getTypeLoader().parse(sr, STUnsignedShortHex.type, null);
        }
        
        public static STUnsignedShortHex parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STUnsignedShortHex)getTypeLoader().parse(sr, STUnsignedShortHex.type, options);
        }
        
        public static STUnsignedShortHex parse(final Node node) throws XmlException {
            return (STUnsignedShortHex)getTypeLoader().parse(node, STUnsignedShortHex.type, null);
        }
        
        public static STUnsignedShortHex parse(final Node node, final XmlOptions options) throws XmlException {
            return (STUnsignedShortHex)getTypeLoader().parse(node, STUnsignedShortHex.type, options);
        }
        
        private Factory() {
        }
    }
}
