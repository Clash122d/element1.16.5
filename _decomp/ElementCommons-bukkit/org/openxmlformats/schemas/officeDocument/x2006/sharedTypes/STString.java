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

public interface STString extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ststring76cbtype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STString newValue(final Object obj) {
            return (STString)STString.type.newValue(obj);
        }
        
        public static STString newInstance() {
            return (STString)getTypeLoader().newInstance(STString.type, null);
        }
        
        public static STString newInstance(final XmlOptions options) {
            return (STString)getTypeLoader().newInstance(STString.type, options);
        }
        
        public static STString parse(final String xmlAsString) throws XmlException {
            return (STString)getTypeLoader().parse(xmlAsString, STString.type, null);
        }
        
        public static STString parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STString)getTypeLoader().parse(xmlAsString, STString.type, options);
        }
        
        public static STString parse(final File file) throws XmlException, IOException {
            return (STString)getTypeLoader().parse(file, STString.type, null);
        }
        
        public static STString parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STString)getTypeLoader().parse(file, STString.type, options);
        }
        
        public static STString parse(final URL u) throws XmlException, IOException {
            return (STString)getTypeLoader().parse(u, STString.type, null);
        }
        
        public static STString parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STString)getTypeLoader().parse(u, STString.type, options);
        }
        
        public static STString parse(final InputStream is) throws XmlException, IOException {
            return (STString)getTypeLoader().parse(is, STString.type, null);
        }
        
        public static STString parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STString)getTypeLoader().parse(is, STString.type, options);
        }
        
        public static STString parse(final Reader r) throws XmlException, IOException {
            return (STString)getTypeLoader().parse(r, STString.type, null);
        }
        
        public static STString parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STString)getTypeLoader().parse(r, STString.type, options);
        }
        
        public static STString parse(final XMLStreamReader sr) throws XmlException {
            return (STString)getTypeLoader().parse(sr, STString.type, null);
        }
        
        public static STString parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STString)getTypeLoader().parse(sr, STString.type, options);
        }
        
        public static STString parse(final Node node) throws XmlException {
            return (STString)getTypeLoader().parse(node, STString.type, null);
        }
        
        public static STString parse(final Node node, final XmlOptions options) throws XmlException {
            return (STString)getTypeLoader().parse(node, STString.type, options);
        }
        
        private Factory() {
        }
    }
}
