// 
// Decompiled by Procyon v0.6.0
// 

package org.w3.x2000.x09.xmldsig;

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
import org.apache.xmlbeans.XmlBase64Binary;

public interface DigestValueType extends XmlBase64Binary
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("digestvaluetype010atype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static DigestValueType newValue(final Object obj) {
            return (DigestValueType)DigestValueType.type.newValue(obj);
        }
        
        public static DigestValueType newInstance() {
            return (DigestValueType)getTypeLoader().newInstance(DigestValueType.type, null);
        }
        
        public static DigestValueType newInstance(final XmlOptions options) {
            return (DigestValueType)getTypeLoader().newInstance(DigestValueType.type, options);
        }
        
        public static DigestValueType parse(final String xmlAsString) throws XmlException {
            return (DigestValueType)getTypeLoader().parse(xmlAsString, DigestValueType.type, null);
        }
        
        public static DigestValueType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (DigestValueType)getTypeLoader().parse(xmlAsString, DigestValueType.type, options);
        }
        
        public static DigestValueType parse(final File file) throws XmlException, IOException {
            return (DigestValueType)getTypeLoader().parse(file, DigestValueType.type, null);
        }
        
        public static DigestValueType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (DigestValueType)getTypeLoader().parse(file, DigestValueType.type, options);
        }
        
        public static DigestValueType parse(final URL u) throws XmlException, IOException {
            return (DigestValueType)getTypeLoader().parse(u, DigestValueType.type, null);
        }
        
        public static DigestValueType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (DigestValueType)getTypeLoader().parse(u, DigestValueType.type, options);
        }
        
        public static DigestValueType parse(final InputStream is) throws XmlException, IOException {
            return (DigestValueType)getTypeLoader().parse(is, DigestValueType.type, null);
        }
        
        public static DigestValueType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (DigestValueType)getTypeLoader().parse(is, DigestValueType.type, options);
        }
        
        public static DigestValueType parse(final Reader r) throws XmlException, IOException {
            return (DigestValueType)getTypeLoader().parse(r, DigestValueType.type, null);
        }
        
        public static DigestValueType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (DigestValueType)getTypeLoader().parse(r, DigestValueType.type, options);
        }
        
        public static DigestValueType parse(final XMLStreamReader sr) throws XmlException {
            return (DigestValueType)getTypeLoader().parse(sr, DigestValueType.type, null);
        }
        
        public static DigestValueType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (DigestValueType)getTypeLoader().parse(sr, DigestValueType.type, options);
        }
        
        public static DigestValueType parse(final Node node) throws XmlException {
            return (DigestValueType)getTypeLoader().parse(node, DigestValueType.type, null);
        }
        
        public static DigestValueType parse(final Node node, final XmlOptions options) throws XmlException {
            return (DigestValueType)getTypeLoader().parse(node, DigestValueType.type, options);
        }
        
        private Factory() {
        }
    }
}
