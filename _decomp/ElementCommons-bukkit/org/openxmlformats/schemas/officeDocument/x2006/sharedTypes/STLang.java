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

public interface STLang extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stlang46a8type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STLang newValue(final Object obj) {
            return (STLang)STLang.type.newValue(obj);
        }
        
        public static STLang newInstance() {
            return (STLang)getTypeLoader().newInstance(STLang.type, null);
        }
        
        public static STLang newInstance(final XmlOptions options) {
            return (STLang)getTypeLoader().newInstance(STLang.type, options);
        }
        
        public static STLang parse(final String xmlAsString) throws XmlException {
            return (STLang)getTypeLoader().parse(xmlAsString, STLang.type, null);
        }
        
        public static STLang parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STLang)getTypeLoader().parse(xmlAsString, STLang.type, options);
        }
        
        public static STLang parse(final File file) throws XmlException, IOException {
            return (STLang)getTypeLoader().parse(file, STLang.type, null);
        }
        
        public static STLang parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STLang)getTypeLoader().parse(file, STLang.type, options);
        }
        
        public static STLang parse(final URL u) throws XmlException, IOException {
            return (STLang)getTypeLoader().parse(u, STLang.type, null);
        }
        
        public static STLang parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STLang)getTypeLoader().parse(u, STLang.type, options);
        }
        
        public static STLang parse(final InputStream is) throws XmlException, IOException {
            return (STLang)getTypeLoader().parse(is, STLang.type, null);
        }
        
        public static STLang parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STLang)getTypeLoader().parse(is, STLang.type, options);
        }
        
        public static STLang parse(final Reader r) throws XmlException, IOException {
            return (STLang)getTypeLoader().parse(r, STLang.type, null);
        }
        
        public static STLang parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STLang)getTypeLoader().parse(r, STLang.type, options);
        }
        
        public static STLang parse(final XMLStreamReader sr) throws XmlException {
            return (STLang)getTypeLoader().parse(sr, STLang.type, null);
        }
        
        public static STLang parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STLang)getTypeLoader().parse(sr, STLang.type, options);
        }
        
        public static STLang parse(final Node node) throws XmlException {
            return (STLang)getTypeLoader().parse(node, STLang.type, null);
        }
        
        public static STLang parse(final Node node, final XmlOptions options) throws XmlException {
            return (STLang)getTypeLoader().parse(node, STLang.type, options);
        }
        
        private Factory() {
        }
    }
}
