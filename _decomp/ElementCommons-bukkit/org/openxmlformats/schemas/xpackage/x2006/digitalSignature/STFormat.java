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

public interface STFormat extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stformat98d1type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STFormat newValue(final Object obj) {
            return (STFormat)STFormat.type.newValue(obj);
        }
        
        public static STFormat newInstance() {
            return (STFormat)getTypeLoader().newInstance(STFormat.type, null);
        }
        
        public static STFormat newInstance(final XmlOptions options) {
            return (STFormat)getTypeLoader().newInstance(STFormat.type, options);
        }
        
        public static STFormat parse(final String xmlAsString) throws XmlException {
            return (STFormat)getTypeLoader().parse(xmlAsString, STFormat.type, null);
        }
        
        public static STFormat parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STFormat)getTypeLoader().parse(xmlAsString, STFormat.type, options);
        }
        
        public static STFormat parse(final File file) throws XmlException, IOException {
            return (STFormat)getTypeLoader().parse(file, STFormat.type, null);
        }
        
        public static STFormat parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STFormat)getTypeLoader().parse(file, STFormat.type, options);
        }
        
        public static STFormat parse(final URL u) throws XmlException, IOException {
            return (STFormat)getTypeLoader().parse(u, STFormat.type, null);
        }
        
        public static STFormat parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STFormat)getTypeLoader().parse(u, STFormat.type, options);
        }
        
        public static STFormat parse(final InputStream is) throws XmlException, IOException {
            return (STFormat)getTypeLoader().parse(is, STFormat.type, null);
        }
        
        public static STFormat parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STFormat)getTypeLoader().parse(is, STFormat.type, options);
        }
        
        public static STFormat parse(final Reader r) throws XmlException, IOException {
            return (STFormat)getTypeLoader().parse(r, STFormat.type, null);
        }
        
        public static STFormat parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STFormat)getTypeLoader().parse(r, STFormat.type, options);
        }
        
        public static STFormat parse(final XMLStreamReader sr) throws XmlException {
            return (STFormat)getTypeLoader().parse(sr, STFormat.type, null);
        }
        
        public static STFormat parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STFormat)getTypeLoader().parse(sr, STFormat.type, options);
        }
        
        public static STFormat parse(final Node node) throws XmlException {
            return (STFormat)getTypeLoader().parse(node, STFormat.type, null);
        }
        
        public static STFormat parse(final Node node, final XmlOptions options) throws XmlException {
            return (STFormat)getTypeLoader().parse(node, STFormat.type, options);
        }
        
        private Factory() {
        }
    }
}
