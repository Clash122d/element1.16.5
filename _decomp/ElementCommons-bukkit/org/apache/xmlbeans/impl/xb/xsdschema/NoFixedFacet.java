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

public interface NoFixedFacet extends Facet
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("nofixedfacet250ftype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static NoFixedFacet newInstance() {
            return (NoFixedFacet)getTypeLoader().newInstance(NoFixedFacet.type, null);
        }
        
        public static NoFixedFacet newInstance(final XmlOptions options) {
            return (NoFixedFacet)getTypeLoader().newInstance(NoFixedFacet.type, options);
        }
        
        public static NoFixedFacet parse(final String xmlAsString) throws XmlException {
            return (NoFixedFacet)getTypeLoader().parse(xmlAsString, NoFixedFacet.type, null);
        }
        
        public static NoFixedFacet parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (NoFixedFacet)getTypeLoader().parse(xmlAsString, NoFixedFacet.type, options);
        }
        
        public static NoFixedFacet parse(final File file) throws XmlException, IOException {
            return (NoFixedFacet)getTypeLoader().parse(file, NoFixedFacet.type, null);
        }
        
        public static NoFixedFacet parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (NoFixedFacet)getTypeLoader().parse(file, NoFixedFacet.type, options);
        }
        
        public static NoFixedFacet parse(final URL u) throws XmlException, IOException {
            return (NoFixedFacet)getTypeLoader().parse(u, NoFixedFacet.type, null);
        }
        
        public static NoFixedFacet parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (NoFixedFacet)getTypeLoader().parse(u, NoFixedFacet.type, options);
        }
        
        public static NoFixedFacet parse(final InputStream is) throws XmlException, IOException {
            return (NoFixedFacet)getTypeLoader().parse(is, NoFixedFacet.type, null);
        }
        
        public static NoFixedFacet parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (NoFixedFacet)getTypeLoader().parse(is, NoFixedFacet.type, options);
        }
        
        public static NoFixedFacet parse(final Reader r) throws XmlException, IOException {
            return (NoFixedFacet)getTypeLoader().parse(r, NoFixedFacet.type, null);
        }
        
        public static NoFixedFacet parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (NoFixedFacet)getTypeLoader().parse(r, NoFixedFacet.type, options);
        }
        
        public static NoFixedFacet parse(final XMLStreamReader sr) throws XmlException {
            return (NoFixedFacet)getTypeLoader().parse(sr, NoFixedFacet.type, null);
        }
        
        public static NoFixedFacet parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (NoFixedFacet)getTypeLoader().parse(sr, NoFixedFacet.type, options);
        }
        
        public static NoFixedFacet parse(final Node node) throws XmlException {
            return (NoFixedFacet)getTypeLoader().parse(node, NoFixedFacet.type, null);
        }
        
        public static NoFixedFacet parse(final Node node, final XmlOptions options) throws XmlException {
            return (NoFixedFacet)getTypeLoader().parse(node, NoFixedFacet.type, options);
        }
        
        private Factory() {
        }
    }
}
