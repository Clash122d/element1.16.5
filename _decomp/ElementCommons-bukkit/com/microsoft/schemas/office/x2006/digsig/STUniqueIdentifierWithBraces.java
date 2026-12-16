// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.x2006.digsig;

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

public interface STUniqueIdentifierWithBraces extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stuniqueidentifierwithbraces0a78type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STUniqueIdentifierWithBraces newValue(final Object obj) {
            return (STUniqueIdentifierWithBraces)STUniqueIdentifierWithBraces.type.newValue(obj);
        }
        
        public static STUniqueIdentifierWithBraces newInstance() {
            return (STUniqueIdentifierWithBraces)getTypeLoader().newInstance(STUniqueIdentifierWithBraces.type, null);
        }
        
        public static STUniqueIdentifierWithBraces newInstance(final XmlOptions options) {
            return (STUniqueIdentifierWithBraces)getTypeLoader().newInstance(STUniqueIdentifierWithBraces.type, options);
        }
        
        public static STUniqueIdentifierWithBraces parse(final String xmlAsString) throws XmlException {
            return (STUniqueIdentifierWithBraces)getTypeLoader().parse(xmlAsString, STUniqueIdentifierWithBraces.type, null);
        }
        
        public static STUniqueIdentifierWithBraces parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STUniqueIdentifierWithBraces)getTypeLoader().parse(xmlAsString, STUniqueIdentifierWithBraces.type, options);
        }
        
        public static STUniqueIdentifierWithBraces parse(final File file) throws XmlException, IOException {
            return (STUniqueIdentifierWithBraces)getTypeLoader().parse(file, STUniqueIdentifierWithBraces.type, null);
        }
        
        public static STUniqueIdentifierWithBraces parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STUniqueIdentifierWithBraces)getTypeLoader().parse(file, STUniqueIdentifierWithBraces.type, options);
        }
        
        public static STUniqueIdentifierWithBraces parse(final URL u) throws XmlException, IOException {
            return (STUniqueIdentifierWithBraces)getTypeLoader().parse(u, STUniqueIdentifierWithBraces.type, null);
        }
        
        public static STUniqueIdentifierWithBraces parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STUniqueIdentifierWithBraces)getTypeLoader().parse(u, STUniqueIdentifierWithBraces.type, options);
        }
        
        public static STUniqueIdentifierWithBraces parse(final InputStream is) throws XmlException, IOException {
            return (STUniqueIdentifierWithBraces)getTypeLoader().parse(is, STUniqueIdentifierWithBraces.type, null);
        }
        
        public static STUniqueIdentifierWithBraces parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STUniqueIdentifierWithBraces)getTypeLoader().parse(is, STUniqueIdentifierWithBraces.type, options);
        }
        
        public static STUniqueIdentifierWithBraces parse(final Reader r) throws XmlException, IOException {
            return (STUniqueIdentifierWithBraces)getTypeLoader().parse(r, STUniqueIdentifierWithBraces.type, null);
        }
        
        public static STUniqueIdentifierWithBraces parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STUniqueIdentifierWithBraces)getTypeLoader().parse(r, STUniqueIdentifierWithBraces.type, options);
        }
        
        public static STUniqueIdentifierWithBraces parse(final XMLStreamReader sr) throws XmlException {
            return (STUniqueIdentifierWithBraces)getTypeLoader().parse(sr, STUniqueIdentifierWithBraces.type, null);
        }
        
        public static STUniqueIdentifierWithBraces parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STUniqueIdentifierWithBraces)getTypeLoader().parse(sr, STUniqueIdentifierWithBraces.type, options);
        }
        
        public static STUniqueIdentifierWithBraces parse(final Node node) throws XmlException {
            return (STUniqueIdentifierWithBraces)getTypeLoader().parse(node, STUniqueIdentifierWithBraces.type, null);
        }
        
        public static STUniqueIdentifierWithBraces parse(final Node node, final XmlOptions options) throws XmlException {
            return (STUniqueIdentifierWithBraces)getTypeLoader().parse(node, STUniqueIdentifierWithBraces.type, options);
        }
        
        private Factory() {
        }
    }
}
