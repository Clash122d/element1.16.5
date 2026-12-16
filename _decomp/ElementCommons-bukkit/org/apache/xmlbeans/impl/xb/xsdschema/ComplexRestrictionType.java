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

public interface ComplexRestrictionType extends RestrictionType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("complexrestrictiontype1b7dtype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ComplexRestrictionType newInstance() {
            return (ComplexRestrictionType)getTypeLoader().newInstance(ComplexRestrictionType.type, null);
        }
        
        public static ComplexRestrictionType newInstance(final XmlOptions options) {
            return (ComplexRestrictionType)getTypeLoader().newInstance(ComplexRestrictionType.type, options);
        }
        
        public static ComplexRestrictionType parse(final String xmlAsString) throws XmlException {
            return (ComplexRestrictionType)getTypeLoader().parse(xmlAsString, ComplexRestrictionType.type, null);
        }
        
        public static ComplexRestrictionType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ComplexRestrictionType)getTypeLoader().parse(xmlAsString, ComplexRestrictionType.type, options);
        }
        
        public static ComplexRestrictionType parse(final File file) throws XmlException, IOException {
            return (ComplexRestrictionType)getTypeLoader().parse(file, ComplexRestrictionType.type, null);
        }
        
        public static ComplexRestrictionType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ComplexRestrictionType)getTypeLoader().parse(file, ComplexRestrictionType.type, options);
        }
        
        public static ComplexRestrictionType parse(final URL u) throws XmlException, IOException {
            return (ComplexRestrictionType)getTypeLoader().parse(u, ComplexRestrictionType.type, null);
        }
        
        public static ComplexRestrictionType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ComplexRestrictionType)getTypeLoader().parse(u, ComplexRestrictionType.type, options);
        }
        
        public static ComplexRestrictionType parse(final InputStream is) throws XmlException, IOException {
            return (ComplexRestrictionType)getTypeLoader().parse(is, ComplexRestrictionType.type, null);
        }
        
        public static ComplexRestrictionType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ComplexRestrictionType)getTypeLoader().parse(is, ComplexRestrictionType.type, options);
        }
        
        public static ComplexRestrictionType parse(final Reader r) throws XmlException, IOException {
            return (ComplexRestrictionType)getTypeLoader().parse(r, ComplexRestrictionType.type, null);
        }
        
        public static ComplexRestrictionType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ComplexRestrictionType)getTypeLoader().parse(r, ComplexRestrictionType.type, options);
        }
        
        public static ComplexRestrictionType parse(final XMLStreamReader sr) throws XmlException {
            return (ComplexRestrictionType)getTypeLoader().parse(sr, ComplexRestrictionType.type, null);
        }
        
        public static ComplexRestrictionType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ComplexRestrictionType)getTypeLoader().parse(sr, ComplexRestrictionType.type, options);
        }
        
        public static ComplexRestrictionType parse(final Node node) throws XmlException {
            return (ComplexRestrictionType)getTypeLoader().parse(node, ComplexRestrictionType.type, null);
        }
        
        public static ComplexRestrictionType parse(final Node node, final XmlOptions options) throws XmlException {
            return (ComplexRestrictionType)getTypeLoader().parse(node, ComplexRestrictionType.type, options);
        }
        
        private Factory() {
        }
    }
}
