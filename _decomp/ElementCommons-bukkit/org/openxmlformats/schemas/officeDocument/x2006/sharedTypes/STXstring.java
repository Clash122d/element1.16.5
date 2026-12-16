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

public interface STXstring extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stxstringf179type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STXstring newValue(final Object obj) {
            return (STXstring)STXstring.type.newValue(obj);
        }
        
        public static STXstring newInstance() {
            return (STXstring)getTypeLoader().newInstance(STXstring.type, null);
        }
        
        public static STXstring newInstance(final XmlOptions options) {
            return (STXstring)getTypeLoader().newInstance(STXstring.type, options);
        }
        
        public static STXstring parse(final String xmlAsString) throws XmlException {
            return (STXstring)getTypeLoader().parse(xmlAsString, STXstring.type, null);
        }
        
        public static STXstring parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STXstring)getTypeLoader().parse(xmlAsString, STXstring.type, options);
        }
        
        public static STXstring parse(final File file) throws XmlException, IOException {
            return (STXstring)getTypeLoader().parse(file, STXstring.type, null);
        }
        
        public static STXstring parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STXstring)getTypeLoader().parse(file, STXstring.type, options);
        }
        
        public static STXstring parse(final URL u) throws XmlException, IOException {
            return (STXstring)getTypeLoader().parse(u, STXstring.type, null);
        }
        
        public static STXstring parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STXstring)getTypeLoader().parse(u, STXstring.type, options);
        }
        
        public static STXstring parse(final InputStream is) throws XmlException, IOException {
            return (STXstring)getTypeLoader().parse(is, STXstring.type, null);
        }
        
        public static STXstring parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STXstring)getTypeLoader().parse(is, STXstring.type, options);
        }
        
        public static STXstring parse(final Reader r) throws XmlException, IOException {
            return (STXstring)getTypeLoader().parse(r, STXstring.type, null);
        }
        
        public static STXstring parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STXstring)getTypeLoader().parse(r, STXstring.type, options);
        }
        
        public static STXstring parse(final XMLStreamReader sr) throws XmlException {
            return (STXstring)getTypeLoader().parse(sr, STXstring.type, null);
        }
        
        public static STXstring parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STXstring)getTypeLoader().parse(sr, STXstring.type, options);
        }
        
        public static STXstring parse(final Node node) throws XmlException {
            return (STXstring)getTypeLoader().parse(node, STXstring.type, null);
        }
        
        public static STXstring parse(final Node node, final XmlOptions options) throws XmlException {
            return (STXstring)getTypeLoader().parse(node, STXstring.type, options);
        }
        
        private Factory() {
        }
    }
}
