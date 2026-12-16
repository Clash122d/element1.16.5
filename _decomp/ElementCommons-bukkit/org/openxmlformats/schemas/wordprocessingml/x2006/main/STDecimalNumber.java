// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import org.apache.xmlbeans.XmlInteger;

public interface STDecimalNumber extends XmlInteger
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stdecimalnumber8d28type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STDecimalNumber newValue(final Object obj) {
            return (STDecimalNumber)STDecimalNumber.type.newValue(obj);
        }
        
        public static STDecimalNumber newInstance() {
            return (STDecimalNumber)getTypeLoader().newInstance(STDecimalNumber.type, null);
        }
        
        public static STDecimalNumber newInstance(final XmlOptions options) {
            return (STDecimalNumber)getTypeLoader().newInstance(STDecimalNumber.type, options);
        }
        
        public static STDecimalNumber parse(final String xmlAsString) throws XmlException {
            return (STDecimalNumber)getTypeLoader().parse(xmlAsString, STDecimalNumber.type, null);
        }
        
        public static STDecimalNumber parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STDecimalNumber)getTypeLoader().parse(xmlAsString, STDecimalNumber.type, options);
        }
        
        public static STDecimalNumber parse(final File file) throws XmlException, IOException {
            return (STDecimalNumber)getTypeLoader().parse(file, STDecimalNumber.type, null);
        }
        
        public static STDecimalNumber parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STDecimalNumber)getTypeLoader().parse(file, STDecimalNumber.type, options);
        }
        
        public static STDecimalNumber parse(final URL u) throws XmlException, IOException {
            return (STDecimalNumber)getTypeLoader().parse(u, STDecimalNumber.type, null);
        }
        
        public static STDecimalNumber parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STDecimalNumber)getTypeLoader().parse(u, STDecimalNumber.type, options);
        }
        
        public static STDecimalNumber parse(final InputStream is) throws XmlException, IOException {
            return (STDecimalNumber)getTypeLoader().parse(is, STDecimalNumber.type, null);
        }
        
        public static STDecimalNumber parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STDecimalNumber)getTypeLoader().parse(is, STDecimalNumber.type, options);
        }
        
        public static STDecimalNumber parse(final Reader r) throws XmlException, IOException {
            return (STDecimalNumber)getTypeLoader().parse(r, STDecimalNumber.type, null);
        }
        
        public static STDecimalNumber parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STDecimalNumber)getTypeLoader().parse(r, STDecimalNumber.type, options);
        }
        
        public static STDecimalNumber parse(final XMLStreamReader sr) throws XmlException {
            return (STDecimalNumber)getTypeLoader().parse(sr, STDecimalNumber.type, null);
        }
        
        public static STDecimalNumber parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STDecimalNumber)getTypeLoader().parse(sr, STDecimalNumber.type, options);
        }
        
        public static STDecimalNumber parse(final Node node) throws XmlException {
            return (STDecimalNumber)getTypeLoader().parse(node, STDecimalNumber.type, null);
        }
        
        public static STDecimalNumber parse(final Node node, final XmlOptions options) throws XmlException {
            return (STDecimalNumber)getTypeLoader().parse(node, STDecimalNumber.type, options);
        }
        
        private Factory() {
        }
    }
}
