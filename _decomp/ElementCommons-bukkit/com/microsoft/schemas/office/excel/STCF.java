// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.excel;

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

public interface STCF extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcffa3dtype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCF newValue(final Object obj) {
            return (STCF)STCF.type.newValue(obj);
        }
        
        public static STCF newInstance() {
            return (STCF)getTypeLoader().newInstance(STCF.type, null);
        }
        
        public static STCF newInstance(final XmlOptions options) {
            return (STCF)getTypeLoader().newInstance(STCF.type, options);
        }
        
        public static STCF parse(final String xmlAsString) throws XmlException {
            return (STCF)getTypeLoader().parse(xmlAsString, STCF.type, null);
        }
        
        public static STCF parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCF)getTypeLoader().parse(xmlAsString, STCF.type, options);
        }
        
        public static STCF parse(final File file) throws XmlException, IOException {
            return (STCF)getTypeLoader().parse(file, STCF.type, null);
        }
        
        public static STCF parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCF)getTypeLoader().parse(file, STCF.type, options);
        }
        
        public static STCF parse(final URL u) throws XmlException, IOException {
            return (STCF)getTypeLoader().parse(u, STCF.type, null);
        }
        
        public static STCF parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCF)getTypeLoader().parse(u, STCF.type, options);
        }
        
        public static STCF parse(final InputStream is) throws XmlException, IOException {
            return (STCF)getTypeLoader().parse(is, STCF.type, null);
        }
        
        public static STCF parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCF)getTypeLoader().parse(is, STCF.type, options);
        }
        
        public static STCF parse(final Reader r) throws XmlException, IOException {
            return (STCF)getTypeLoader().parse(r, STCF.type, null);
        }
        
        public static STCF parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCF)getTypeLoader().parse(r, STCF.type, options);
        }
        
        public static STCF parse(final XMLStreamReader sr) throws XmlException {
            return (STCF)getTypeLoader().parse(sr, STCF.type, null);
        }
        
        public static STCF parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCF)getTypeLoader().parse(sr, STCF.type, options);
        }
        
        public static STCF parse(final Node node) throws XmlException {
            return (STCF)getTypeLoader().parse(node, STCF.type, null);
        }
        
        public static STCF parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCF)getTypeLoader().parse(node, STCF.type, options);
        }
        
        private Factory() {
        }
    }
}
