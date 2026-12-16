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
import org.apache.xmlbeans.XmlString;

public interface STSignatureComments extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stsignaturecomments47batype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STSignatureComments newValue(final Object obj) {
            return (STSignatureComments)STSignatureComments.type.newValue(obj);
        }
        
        public static STSignatureComments newInstance() {
            return (STSignatureComments)getTypeLoader().newInstance(STSignatureComments.type, null);
        }
        
        public static STSignatureComments newInstance(final XmlOptions options) {
            return (STSignatureComments)getTypeLoader().newInstance(STSignatureComments.type, options);
        }
        
        public static STSignatureComments parse(final String xmlAsString) throws XmlException {
            return (STSignatureComments)getTypeLoader().parse(xmlAsString, STSignatureComments.type, null);
        }
        
        public static STSignatureComments parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STSignatureComments)getTypeLoader().parse(xmlAsString, STSignatureComments.type, options);
        }
        
        public static STSignatureComments parse(final File file) throws XmlException, IOException {
            return (STSignatureComments)getTypeLoader().parse(file, STSignatureComments.type, null);
        }
        
        public static STSignatureComments parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STSignatureComments)getTypeLoader().parse(file, STSignatureComments.type, options);
        }
        
        public static STSignatureComments parse(final URL u) throws XmlException, IOException {
            return (STSignatureComments)getTypeLoader().parse(u, STSignatureComments.type, null);
        }
        
        public static STSignatureComments parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STSignatureComments)getTypeLoader().parse(u, STSignatureComments.type, options);
        }
        
        public static STSignatureComments parse(final InputStream is) throws XmlException, IOException {
            return (STSignatureComments)getTypeLoader().parse(is, STSignatureComments.type, null);
        }
        
        public static STSignatureComments parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STSignatureComments)getTypeLoader().parse(is, STSignatureComments.type, options);
        }
        
        public static STSignatureComments parse(final Reader r) throws XmlException, IOException {
            return (STSignatureComments)getTypeLoader().parse(r, STSignatureComments.type, null);
        }
        
        public static STSignatureComments parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STSignatureComments)getTypeLoader().parse(r, STSignatureComments.type, options);
        }
        
        public static STSignatureComments parse(final XMLStreamReader sr) throws XmlException {
            return (STSignatureComments)getTypeLoader().parse(sr, STSignatureComments.type, null);
        }
        
        public static STSignatureComments parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STSignatureComments)getTypeLoader().parse(sr, STSignatureComments.type, options);
        }
        
        public static STSignatureComments parse(final Node node) throws XmlException {
            return (STSignatureComments)getTypeLoader().parse(node, STSignatureComments.type, null);
        }
        
        public static STSignatureComments parse(final Node node, final XmlOptions options) throws XmlException {
            return (STSignatureComments)getTypeLoader().parse(node, STSignatureComments.type, options);
        }
        
        private Factory() {
        }
    }
}
