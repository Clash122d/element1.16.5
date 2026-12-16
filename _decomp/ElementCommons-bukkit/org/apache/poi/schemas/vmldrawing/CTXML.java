// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.schemas.vmldrawing;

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
import org.apache.xmlbeans.XmlObject;

public interface CTXML extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctxml2989type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTXML newInstance() {
            return (CTXML)getTypeLoader().newInstance(CTXML.type, null);
        }
        
        public static CTXML newInstance(final XmlOptions options) {
            return (CTXML)getTypeLoader().newInstance(CTXML.type, options);
        }
        
        public static CTXML parse(final String xmlAsString) throws XmlException {
            return (CTXML)getTypeLoader().parse(xmlAsString, CTXML.type, null);
        }
        
        public static CTXML parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTXML)getTypeLoader().parse(xmlAsString, CTXML.type, options);
        }
        
        public static CTXML parse(final File file) throws XmlException, IOException {
            return (CTXML)getTypeLoader().parse(file, CTXML.type, null);
        }
        
        public static CTXML parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTXML)getTypeLoader().parse(file, CTXML.type, options);
        }
        
        public static CTXML parse(final URL u) throws XmlException, IOException {
            return (CTXML)getTypeLoader().parse(u, CTXML.type, null);
        }
        
        public static CTXML parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTXML)getTypeLoader().parse(u, CTXML.type, options);
        }
        
        public static CTXML parse(final InputStream is) throws XmlException, IOException {
            return (CTXML)getTypeLoader().parse(is, CTXML.type, null);
        }
        
        public static CTXML parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTXML)getTypeLoader().parse(is, CTXML.type, options);
        }
        
        public static CTXML parse(final Reader r) throws XmlException, IOException {
            return (CTXML)getTypeLoader().parse(r, CTXML.type, null);
        }
        
        public static CTXML parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTXML)getTypeLoader().parse(r, CTXML.type, options);
        }
        
        public static CTXML parse(final XMLStreamReader sr) throws XmlException {
            return (CTXML)getTypeLoader().parse(sr, CTXML.type, null);
        }
        
        public static CTXML parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTXML)getTypeLoader().parse(sr, CTXML.type, options);
        }
        
        public static CTXML parse(final Node node) throws XmlException {
            return (CTXML)getTypeLoader().parse(node, CTXML.type, null);
        }
        
        public static CTXML parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTXML)getTypeLoader().parse(node, CTXML.type, options);
        }
        
        private Factory() {
        }
    }
}
