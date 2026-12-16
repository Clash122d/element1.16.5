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
import org.apache.xmlbeans.XmlToken;

public interface STGuid extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stguid3883type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STGuid newValue(final Object obj) {
            return (STGuid)STGuid.type.newValue(obj);
        }
        
        public static STGuid newInstance() {
            return (STGuid)getTypeLoader().newInstance(STGuid.type, null);
        }
        
        public static STGuid newInstance(final XmlOptions options) {
            return (STGuid)getTypeLoader().newInstance(STGuid.type, options);
        }
        
        public static STGuid parse(final String xmlAsString) throws XmlException {
            return (STGuid)getTypeLoader().parse(xmlAsString, STGuid.type, null);
        }
        
        public static STGuid parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STGuid)getTypeLoader().parse(xmlAsString, STGuid.type, options);
        }
        
        public static STGuid parse(final File file) throws XmlException, IOException {
            return (STGuid)getTypeLoader().parse(file, STGuid.type, null);
        }
        
        public static STGuid parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STGuid)getTypeLoader().parse(file, STGuid.type, options);
        }
        
        public static STGuid parse(final URL u) throws XmlException, IOException {
            return (STGuid)getTypeLoader().parse(u, STGuid.type, null);
        }
        
        public static STGuid parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STGuid)getTypeLoader().parse(u, STGuid.type, options);
        }
        
        public static STGuid parse(final InputStream is) throws XmlException, IOException {
            return (STGuid)getTypeLoader().parse(is, STGuid.type, null);
        }
        
        public static STGuid parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STGuid)getTypeLoader().parse(is, STGuid.type, options);
        }
        
        public static STGuid parse(final Reader r) throws XmlException, IOException {
            return (STGuid)getTypeLoader().parse(r, STGuid.type, null);
        }
        
        public static STGuid parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STGuid)getTypeLoader().parse(r, STGuid.type, options);
        }
        
        public static STGuid parse(final XMLStreamReader sr) throws XmlException {
            return (STGuid)getTypeLoader().parse(sr, STGuid.type, null);
        }
        
        public static STGuid parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STGuid)getTypeLoader().parse(sr, STGuid.type, options);
        }
        
        public static STGuid parse(final Node node) throws XmlException {
            return (STGuid)getTypeLoader().parse(node, STGuid.type, null);
        }
        
        public static STGuid parse(final Node node, final XmlOptions options) throws XmlException {
            return (STGuid)getTypeLoader().parse(node, STGuid.type, options);
        }
        
        private Factory() {
        }
    }
}
