// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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

public interface STName extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stnameadaatype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STName newValue(final Object obj) {
            return (STName)STName.type.newValue(obj);
        }
        
        public static STName newInstance() {
            return (STName)getTypeLoader().newInstance(STName.type, null);
        }
        
        public static STName newInstance(final XmlOptions options) {
            return (STName)getTypeLoader().newInstance(STName.type, options);
        }
        
        public static STName parse(final String xmlAsString) throws XmlException {
            return (STName)getTypeLoader().parse(xmlAsString, STName.type, null);
        }
        
        public static STName parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STName)getTypeLoader().parse(xmlAsString, STName.type, options);
        }
        
        public static STName parse(final File file) throws XmlException, IOException {
            return (STName)getTypeLoader().parse(file, STName.type, null);
        }
        
        public static STName parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STName)getTypeLoader().parse(file, STName.type, options);
        }
        
        public static STName parse(final URL u) throws XmlException, IOException {
            return (STName)getTypeLoader().parse(u, STName.type, null);
        }
        
        public static STName parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STName)getTypeLoader().parse(u, STName.type, options);
        }
        
        public static STName parse(final InputStream is) throws XmlException, IOException {
            return (STName)getTypeLoader().parse(is, STName.type, null);
        }
        
        public static STName parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STName)getTypeLoader().parse(is, STName.type, options);
        }
        
        public static STName parse(final Reader r) throws XmlException, IOException {
            return (STName)getTypeLoader().parse(r, STName.type, null);
        }
        
        public static STName parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STName)getTypeLoader().parse(r, STName.type, options);
        }
        
        public static STName parse(final XMLStreamReader sr) throws XmlException {
            return (STName)getTypeLoader().parse(sr, STName.type, null);
        }
        
        public static STName parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STName)getTypeLoader().parse(sr, STName.type, options);
        }
        
        public static STName parse(final Node node) throws XmlException {
            return (STName)getTypeLoader().parse(node, STName.type, null);
        }
        
        public static STName parse(final Node node, final XmlOptions options) throws XmlException {
            return (STName)getTypeLoader().parse(node, STName.type, options);
        }
        
        private Factory() {
        }
    }
}
