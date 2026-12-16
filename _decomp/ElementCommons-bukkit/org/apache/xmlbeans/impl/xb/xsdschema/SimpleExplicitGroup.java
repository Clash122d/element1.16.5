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

public interface SimpleExplicitGroup extends ExplicitGroup
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("simpleexplicitgroup428ctype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SimpleExplicitGroup newInstance() {
            return (SimpleExplicitGroup)getTypeLoader().newInstance(SimpleExplicitGroup.type, null);
        }
        
        public static SimpleExplicitGroup newInstance(final XmlOptions options) {
            return (SimpleExplicitGroup)getTypeLoader().newInstance(SimpleExplicitGroup.type, options);
        }
        
        public static SimpleExplicitGroup parse(final String xmlAsString) throws XmlException {
            return (SimpleExplicitGroup)getTypeLoader().parse(xmlAsString, SimpleExplicitGroup.type, null);
        }
        
        public static SimpleExplicitGroup parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SimpleExplicitGroup)getTypeLoader().parse(xmlAsString, SimpleExplicitGroup.type, options);
        }
        
        public static SimpleExplicitGroup parse(final File file) throws XmlException, IOException {
            return (SimpleExplicitGroup)getTypeLoader().parse(file, SimpleExplicitGroup.type, null);
        }
        
        public static SimpleExplicitGroup parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SimpleExplicitGroup)getTypeLoader().parse(file, SimpleExplicitGroup.type, options);
        }
        
        public static SimpleExplicitGroup parse(final URL u) throws XmlException, IOException {
            return (SimpleExplicitGroup)getTypeLoader().parse(u, SimpleExplicitGroup.type, null);
        }
        
        public static SimpleExplicitGroup parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SimpleExplicitGroup)getTypeLoader().parse(u, SimpleExplicitGroup.type, options);
        }
        
        public static SimpleExplicitGroup parse(final InputStream is) throws XmlException, IOException {
            return (SimpleExplicitGroup)getTypeLoader().parse(is, SimpleExplicitGroup.type, null);
        }
        
        public static SimpleExplicitGroup parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SimpleExplicitGroup)getTypeLoader().parse(is, SimpleExplicitGroup.type, options);
        }
        
        public static SimpleExplicitGroup parse(final Reader r) throws XmlException, IOException {
            return (SimpleExplicitGroup)getTypeLoader().parse(r, SimpleExplicitGroup.type, null);
        }
        
        public static SimpleExplicitGroup parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SimpleExplicitGroup)getTypeLoader().parse(r, SimpleExplicitGroup.type, options);
        }
        
        public static SimpleExplicitGroup parse(final XMLStreamReader sr) throws XmlException {
            return (SimpleExplicitGroup)getTypeLoader().parse(sr, SimpleExplicitGroup.type, null);
        }
        
        public static SimpleExplicitGroup parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SimpleExplicitGroup)getTypeLoader().parse(sr, SimpleExplicitGroup.type, options);
        }
        
        public static SimpleExplicitGroup parse(final Node node) throws XmlException {
            return (SimpleExplicitGroup)getTypeLoader().parse(node, SimpleExplicitGroup.type, null);
        }
        
        public static SimpleExplicitGroup parse(final Node node, final XmlOptions options) throws XmlException {
            return (SimpleExplicitGroup)getTypeLoader().parse(node, SimpleExplicitGroup.type, options);
        }
        
        private Factory() {
        }
    }
}
