// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.xpackage.x2006.digitalSignature;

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

public interface STValue extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stvalueb6e1type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STValue newValue(final Object obj) {
            return (STValue)STValue.type.newValue(obj);
        }
        
        public static STValue newInstance() {
            return (STValue)getTypeLoader().newInstance(STValue.type, null);
        }
        
        public static STValue newInstance(final XmlOptions options) {
            return (STValue)getTypeLoader().newInstance(STValue.type, options);
        }
        
        public static STValue parse(final String xmlAsString) throws XmlException {
            return (STValue)getTypeLoader().parse(xmlAsString, STValue.type, null);
        }
        
        public static STValue parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STValue)getTypeLoader().parse(xmlAsString, STValue.type, options);
        }
        
        public static STValue parse(final File file) throws XmlException, IOException {
            return (STValue)getTypeLoader().parse(file, STValue.type, null);
        }
        
        public static STValue parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STValue)getTypeLoader().parse(file, STValue.type, options);
        }
        
        public static STValue parse(final URL u) throws XmlException, IOException {
            return (STValue)getTypeLoader().parse(u, STValue.type, null);
        }
        
        public static STValue parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STValue)getTypeLoader().parse(u, STValue.type, options);
        }
        
        public static STValue parse(final InputStream is) throws XmlException, IOException {
            return (STValue)getTypeLoader().parse(is, STValue.type, null);
        }
        
        public static STValue parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STValue)getTypeLoader().parse(is, STValue.type, options);
        }
        
        public static STValue parse(final Reader r) throws XmlException, IOException {
            return (STValue)getTypeLoader().parse(r, STValue.type, null);
        }
        
        public static STValue parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STValue)getTypeLoader().parse(r, STValue.type, options);
        }
        
        public static STValue parse(final XMLStreamReader sr) throws XmlException {
            return (STValue)getTypeLoader().parse(sr, STValue.type, null);
        }
        
        public static STValue parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STValue)getTypeLoader().parse(sr, STValue.type, options);
        }
        
        public static STValue parse(final Node node) throws XmlException {
            return (STValue)getTypeLoader().parse(node, STValue.type, null);
        }
        
        public static STValue parse(final Node node, final XmlOptions options) throws XmlException {
            return (STValue)getTypeLoader().parse(node, STValue.type, options);
        }
        
        private Factory() {
        }
    }
}
