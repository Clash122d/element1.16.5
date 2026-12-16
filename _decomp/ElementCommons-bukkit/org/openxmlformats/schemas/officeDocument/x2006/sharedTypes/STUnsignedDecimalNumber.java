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
import org.apache.xmlbeans.XmlUnsignedLong;

public interface STUnsignedDecimalNumber extends XmlUnsignedLong
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stunsigneddecimalnumber7db5type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STUnsignedDecimalNumber newValue(final Object obj) {
            return (STUnsignedDecimalNumber)STUnsignedDecimalNumber.type.newValue(obj);
        }
        
        public static STUnsignedDecimalNumber newInstance() {
            return (STUnsignedDecimalNumber)getTypeLoader().newInstance(STUnsignedDecimalNumber.type, null);
        }
        
        public static STUnsignedDecimalNumber newInstance(final XmlOptions options) {
            return (STUnsignedDecimalNumber)getTypeLoader().newInstance(STUnsignedDecimalNumber.type, options);
        }
        
        public static STUnsignedDecimalNumber parse(final String xmlAsString) throws XmlException {
            return (STUnsignedDecimalNumber)getTypeLoader().parse(xmlAsString, STUnsignedDecimalNumber.type, null);
        }
        
        public static STUnsignedDecimalNumber parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STUnsignedDecimalNumber)getTypeLoader().parse(xmlAsString, STUnsignedDecimalNumber.type, options);
        }
        
        public static STUnsignedDecimalNumber parse(final File file) throws XmlException, IOException {
            return (STUnsignedDecimalNumber)getTypeLoader().parse(file, STUnsignedDecimalNumber.type, null);
        }
        
        public static STUnsignedDecimalNumber parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STUnsignedDecimalNumber)getTypeLoader().parse(file, STUnsignedDecimalNumber.type, options);
        }
        
        public static STUnsignedDecimalNumber parse(final URL u) throws XmlException, IOException {
            return (STUnsignedDecimalNumber)getTypeLoader().parse(u, STUnsignedDecimalNumber.type, null);
        }
        
        public static STUnsignedDecimalNumber parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STUnsignedDecimalNumber)getTypeLoader().parse(u, STUnsignedDecimalNumber.type, options);
        }
        
        public static STUnsignedDecimalNumber parse(final InputStream is) throws XmlException, IOException {
            return (STUnsignedDecimalNumber)getTypeLoader().parse(is, STUnsignedDecimalNumber.type, null);
        }
        
        public static STUnsignedDecimalNumber parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STUnsignedDecimalNumber)getTypeLoader().parse(is, STUnsignedDecimalNumber.type, options);
        }
        
        public static STUnsignedDecimalNumber parse(final Reader r) throws XmlException, IOException {
            return (STUnsignedDecimalNumber)getTypeLoader().parse(r, STUnsignedDecimalNumber.type, null);
        }
        
        public static STUnsignedDecimalNumber parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STUnsignedDecimalNumber)getTypeLoader().parse(r, STUnsignedDecimalNumber.type, options);
        }
        
        public static STUnsignedDecimalNumber parse(final XMLStreamReader sr) throws XmlException {
            return (STUnsignedDecimalNumber)getTypeLoader().parse(sr, STUnsignedDecimalNumber.type, null);
        }
        
        public static STUnsignedDecimalNumber parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STUnsignedDecimalNumber)getTypeLoader().parse(sr, STUnsignedDecimalNumber.type, options);
        }
        
        public static STUnsignedDecimalNumber parse(final Node node) throws XmlException {
            return (STUnsignedDecimalNumber)getTypeLoader().parse(node, STUnsignedDecimalNumber.type, null);
        }
        
        public static STUnsignedDecimalNumber parse(final Node node, final XmlOptions options) throws XmlException {
            return (STUnsignedDecimalNumber)getTypeLoader().parse(node, STUnsignedDecimalNumber.type, options);
        }
        
        private Factory() {
        }
    }
}
