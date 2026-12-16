// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface STRef extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stref90a2type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STRef newValue(final Object obj) {
            return (STRef)STRef.type.newValue(obj);
        }
        
        public static STRef newInstance() {
            return (STRef)getTypeLoader().newInstance(STRef.type, null);
        }
        
        public static STRef newInstance(final XmlOptions options) {
            return (STRef)getTypeLoader().newInstance(STRef.type, options);
        }
        
        public static STRef parse(final String xmlAsString) throws XmlException {
            return (STRef)getTypeLoader().parse(xmlAsString, STRef.type, null);
        }
        
        public static STRef parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STRef)getTypeLoader().parse(xmlAsString, STRef.type, options);
        }
        
        public static STRef parse(final File file) throws XmlException, IOException {
            return (STRef)getTypeLoader().parse(file, STRef.type, null);
        }
        
        public static STRef parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STRef)getTypeLoader().parse(file, STRef.type, options);
        }
        
        public static STRef parse(final URL u) throws XmlException, IOException {
            return (STRef)getTypeLoader().parse(u, STRef.type, null);
        }
        
        public static STRef parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STRef)getTypeLoader().parse(u, STRef.type, options);
        }
        
        public static STRef parse(final InputStream is) throws XmlException, IOException {
            return (STRef)getTypeLoader().parse(is, STRef.type, null);
        }
        
        public static STRef parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STRef)getTypeLoader().parse(is, STRef.type, options);
        }
        
        public static STRef parse(final Reader r) throws XmlException, IOException {
            return (STRef)getTypeLoader().parse(r, STRef.type, null);
        }
        
        public static STRef parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STRef)getTypeLoader().parse(r, STRef.type, options);
        }
        
        public static STRef parse(final XMLStreamReader sr) throws XmlException {
            return (STRef)getTypeLoader().parse(sr, STRef.type, null);
        }
        
        public static STRef parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STRef)getTypeLoader().parse(sr, STRef.type, options);
        }
        
        public static STRef parse(final Node node) throws XmlException {
            return (STRef)getTypeLoader().parse(node, STRef.type, null);
        }
        
        public static STRef parse(final Node node, final XmlOptions options) throws XmlException {
            return (STRef)getTypeLoader().parse(node, STRef.type, options);
        }
        
        private Factory() {
        }
    }
}
