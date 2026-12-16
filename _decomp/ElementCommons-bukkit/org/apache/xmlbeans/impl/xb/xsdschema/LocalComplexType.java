// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xsdschema;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.metadata.system.sXMLSCHEMA.TypeSystemHolder;
import org.apache.xmlbeans.SchemaType;

public interface LocalComplexType extends ComplexType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("localcomplextype6494type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static LocalComplexType newInstance() {
            return (LocalComplexType)getTypeLoader().newInstance(LocalComplexType.type, null);
        }
        
        public static LocalComplexType newInstance(final XmlOptions options) {
            return (LocalComplexType)getTypeLoader().newInstance(LocalComplexType.type, options);
        }
        
        public static LocalComplexType parse(final String xmlAsString) throws XmlException {
            return (LocalComplexType)getTypeLoader().parse(xmlAsString, LocalComplexType.type, null);
        }
        
        public static LocalComplexType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (LocalComplexType)getTypeLoader().parse(xmlAsString, LocalComplexType.type, options);
        }
        
        public static LocalComplexType parse(final File file) throws XmlException, IOException {
            return (LocalComplexType)getTypeLoader().parse(file, LocalComplexType.type, null);
        }
        
        public static LocalComplexType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (LocalComplexType)getTypeLoader().parse(file, LocalComplexType.type, options);
        }
        
        public static LocalComplexType parse(final URL u) throws XmlException, IOException {
            return (LocalComplexType)getTypeLoader().parse(u, LocalComplexType.type, null);
        }
        
        public static LocalComplexType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (LocalComplexType)getTypeLoader().parse(u, LocalComplexType.type, options);
        }
        
        public static LocalComplexType parse(final InputStream is) throws XmlException, IOException {
            return (LocalComplexType)getTypeLoader().parse(is, LocalComplexType.type, null);
        }
        
        public static LocalComplexType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (LocalComplexType)getTypeLoader().parse(is, LocalComplexType.type, options);
        }
        
        public static LocalComplexType parse(final Reader r) throws XmlException, IOException {
            return (LocalComplexType)getTypeLoader().parse(r, LocalComplexType.type, null);
        }
        
        public static LocalComplexType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (LocalComplexType)getTypeLoader().parse(r, LocalComplexType.type, options);
        }
        
        public static LocalComplexType parse(final XMLStreamReader sr) throws XmlException {
            return (LocalComplexType)getTypeLoader().parse(sr, LocalComplexType.type, null);
        }
        
        public static LocalComplexType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (LocalComplexType)getTypeLoader().parse(sr, LocalComplexType.type, options);
        }
        
        public static LocalComplexType parse(final Node node) throws XmlException {
            return (LocalComplexType)getTypeLoader().parse(node, LocalComplexType.type, null);
        }
        
        public static LocalComplexType parse(final Node node, final XmlOptions options) throws XmlException {
            return (LocalComplexType)getTypeLoader().parse(node, LocalComplexType.type, options);
        }
        
        private Factory() {
        }
    }
}
