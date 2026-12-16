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

public interface ExplicitGroup extends Group
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("explicitgroup4efatype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ExplicitGroup newInstance() {
            return (ExplicitGroup)getTypeLoader().newInstance(ExplicitGroup.type, null);
        }
        
        public static ExplicitGroup newInstance(final XmlOptions options) {
            return (ExplicitGroup)getTypeLoader().newInstance(ExplicitGroup.type, options);
        }
        
        public static ExplicitGroup parse(final String xmlAsString) throws XmlException {
            return (ExplicitGroup)getTypeLoader().parse(xmlAsString, ExplicitGroup.type, null);
        }
        
        public static ExplicitGroup parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ExplicitGroup)getTypeLoader().parse(xmlAsString, ExplicitGroup.type, options);
        }
        
        public static ExplicitGroup parse(final File file) throws XmlException, IOException {
            return (ExplicitGroup)getTypeLoader().parse(file, ExplicitGroup.type, null);
        }
        
        public static ExplicitGroup parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ExplicitGroup)getTypeLoader().parse(file, ExplicitGroup.type, options);
        }
        
        public static ExplicitGroup parse(final URL u) throws XmlException, IOException {
            return (ExplicitGroup)getTypeLoader().parse(u, ExplicitGroup.type, null);
        }
        
        public static ExplicitGroup parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ExplicitGroup)getTypeLoader().parse(u, ExplicitGroup.type, options);
        }
        
        public static ExplicitGroup parse(final InputStream is) throws XmlException, IOException {
            return (ExplicitGroup)getTypeLoader().parse(is, ExplicitGroup.type, null);
        }
        
        public static ExplicitGroup parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ExplicitGroup)getTypeLoader().parse(is, ExplicitGroup.type, options);
        }
        
        public static ExplicitGroup parse(final Reader r) throws XmlException, IOException {
            return (ExplicitGroup)getTypeLoader().parse(r, ExplicitGroup.type, null);
        }
        
        public static ExplicitGroup parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ExplicitGroup)getTypeLoader().parse(r, ExplicitGroup.type, options);
        }
        
        public static ExplicitGroup parse(final XMLStreamReader sr) throws XmlException {
            return (ExplicitGroup)getTypeLoader().parse(sr, ExplicitGroup.type, null);
        }
        
        public static ExplicitGroup parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ExplicitGroup)getTypeLoader().parse(sr, ExplicitGroup.type, options);
        }
        
        public static ExplicitGroup parse(final Node node) throws XmlException {
            return (ExplicitGroup)getTypeLoader().parse(node, ExplicitGroup.type, null);
        }
        
        public static ExplicitGroup parse(final Node node, final XmlOptions options) throws XmlException {
            return (ExplicitGroup)getTypeLoader().parse(node, ExplicitGroup.type, options);
        }
        
        private Factory() {
        }
    }
}
