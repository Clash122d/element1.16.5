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

public interface SimpleRestrictionType extends RestrictionType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("simplerestrictiontypeeab1type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SimpleRestrictionType newInstance() {
            return (SimpleRestrictionType)getTypeLoader().newInstance(SimpleRestrictionType.type, null);
        }
        
        public static SimpleRestrictionType newInstance(final XmlOptions options) {
            return (SimpleRestrictionType)getTypeLoader().newInstance(SimpleRestrictionType.type, options);
        }
        
        public static SimpleRestrictionType parse(final String xmlAsString) throws XmlException {
            return (SimpleRestrictionType)getTypeLoader().parse(xmlAsString, SimpleRestrictionType.type, null);
        }
        
        public static SimpleRestrictionType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SimpleRestrictionType)getTypeLoader().parse(xmlAsString, SimpleRestrictionType.type, options);
        }
        
        public static SimpleRestrictionType parse(final File file) throws XmlException, IOException {
            return (SimpleRestrictionType)getTypeLoader().parse(file, SimpleRestrictionType.type, null);
        }
        
        public static SimpleRestrictionType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SimpleRestrictionType)getTypeLoader().parse(file, SimpleRestrictionType.type, options);
        }
        
        public static SimpleRestrictionType parse(final URL u) throws XmlException, IOException {
            return (SimpleRestrictionType)getTypeLoader().parse(u, SimpleRestrictionType.type, null);
        }
        
        public static SimpleRestrictionType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SimpleRestrictionType)getTypeLoader().parse(u, SimpleRestrictionType.type, options);
        }
        
        public static SimpleRestrictionType parse(final InputStream is) throws XmlException, IOException {
            return (SimpleRestrictionType)getTypeLoader().parse(is, SimpleRestrictionType.type, null);
        }
        
        public static SimpleRestrictionType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SimpleRestrictionType)getTypeLoader().parse(is, SimpleRestrictionType.type, options);
        }
        
        public static SimpleRestrictionType parse(final Reader r) throws XmlException, IOException {
            return (SimpleRestrictionType)getTypeLoader().parse(r, SimpleRestrictionType.type, null);
        }
        
        public static SimpleRestrictionType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SimpleRestrictionType)getTypeLoader().parse(r, SimpleRestrictionType.type, options);
        }
        
        public static SimpleRestrictionType parse(final XMLStreamReader sr) throws XmlException {
            return (SimpleRestrictionType)getTypeLoader().parse(sr, SimpleRestrictionType.type, null);
        }
        
        public static SimpleRestrictionType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SimpleRestrictionType)getTypeLoader().parse(sr, SimpleRestrictionType.type, options);
        }
        
        public static SimpleRestrictionType parse(final Node node) throws XmlException {
            return (SimpleRestrictionType)getTypeLoader().parse(node, SimpleRestrictionType.type, null);
        }
        
        public static SimpleRestrictionType parse(final Node node, final XmlOptions options) throws XmlException {
            return (SimpleRestrictionType)getTypeLoader().parse(node, SimpleRestrictionType.type, options);
        }
        
        private Factory() {
        }
    }
}
