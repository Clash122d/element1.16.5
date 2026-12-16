// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.x2006.digsig;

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
import org.apache.xmlbeans.XmlInt;

public interface STSignatureType extends XmlInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stsignaturetypeae80type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STSignatureType newValue(final Object obj) {
            return (STSignatureType)STSignatureType.type.newValue(obj);
        }
        
        public static STSignatureType newInstance() {
            return (STSignatureType)getTypeLoader().newInstance(STSignatureType.type, null);
        }
        
        public static STSignatureType newInstance(final XmlOptions options) {
            return (STSignatureType)getTypeLoader().newInstance(STSignatureType.type, options);
        }
        
        public static STSignatureType parse(final String xmlAsString) throws XmlException {
            return (STSignatureType)getTypeLoader().parse(xmlAsString, STSignatureType.type, null);
        }
        
        public static STSignatureType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STSignatureType)getTypeLoader().parse(xmlAsString, STSignatureType.type, options);
        }
        
        public static STSignatureType parse(final File file) throws XmlException, IOException {
            return (STSignatureType)getTypeLoader().parse(file, STSignatureType.type, null);
        }
        
        public static STSignatureType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STSignatureType)getTypeLoader().parse(file, STSignatureType.type, options);
        }
        
        public static STSignatureType parse(final URL u) throws XmlException, IOException {
            return (STSignatureType)getTypeLoader().parse(u, STSignatureType.type, null);
        }
        
        public static STSignatureType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STSignatureType)getTypeLoader().parse(u, STSignatureType.type, options);
        }
        
        public static STSignatureType parse(final InputStream is) throws XmlException, IOException {
            return (STSignatureType)getTypeLoader().parse(is, STSignatureType.type, null);
        }
        
        public static STSignatureType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STSignatureType)getTypeLoader().parse(is, STSignatureType.type, options);
        }
        
        public static STSignatureType parse(final Reader r) throws XmlException, IOException {
            return (STSignatureType)getTypeLoader().parse(r, STSignatureType.type, null);
        }
        
        public static STSignatureType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STSignatureType)getTypeLoader().parse(r, STSignatureType.type, options);
        }
        
        public static STSignatureType parse(final XMLStreamReader sr) throws XmlException {
            return (STSignatureType)getTypeLoader().parse(sr, STSignatureType.type, null);
        }
        
        public static STSignatureType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STSignatureType)getTypeLoader().parse(sr, STSignatureType.type, options);
        }
        
        public static STSignatureType parse(final Node node) throws XmlException {
            return (STSignatureType)getTypeLoader().parse(node, STSignatureType.type, null);
        }
        
        public static STSignatureType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STSignatureType)getTypeLoader().parse(node, STSignatureType.type, options);
        }
        
        private Factory() {
        }
    }
}
