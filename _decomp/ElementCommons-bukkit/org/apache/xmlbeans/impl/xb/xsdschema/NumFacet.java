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

public interface NumFacet extends Facet
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("numfacet93a2type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static NumFacet newInstance() {
            return (NumFacet)getTypeLoader().newInstance(NumFacet.type, null);
        }
        
        public static NumFacet newInstance(final XmlOptions options) {
            return (NumFacet)getTypeLoader().newInstance(NumFacet.type, options);
        }
        
        public static NumFacet parse(final String xmlAsString) throws XmlException {
            return (NumFacet)getTypeLoader().parse(xmlAsString, NumFacet.type, null);
        }
        
        public static NumFacet parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (NumFacet)getTypeLoader().parse(xmlAsString, NumFacet.type, options);
        }
        
        public static NumFacet parse(final File file) throws XmlException, IOException {
            return (NumFacet)getTypeLoader().parse(file, NumFacet.type, null);
        }
        
        public static NumFacet parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (NumFacet)getTypeLoader().parse(file, NumFacet.type, options);
        }
        
        public static NumFacet parse(final URL u) throws XmlException, IOException {
            return (NumFacet)getTypeLoader().parse(u, NumFacet.type, null);
        }
        
        public static NumFacet parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (NumFacet)getTypeLoader().parse(u, NumFacet.type, options);
        }
        
        public static NumFacet parse(final InputStream is) throws XmlException, IOException {
            return (NumFacet)getTypeLoader().parse(is, NumFacet.type, null);
        }
        
        public static NumFacet parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (NumFacet)getTypeLoader().parse(is, NumFacet.type, options);
        }
        
        public static NumFacet parse(final Reader r) throws XmlException, IOException {
            return (NumFacet)getTypeLoader().parse(r, NumFacet.type, null);
        }
        
        public static NumFacet parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (NumFacet)getTypeLoader().parse(r, NumFacet.type, options);
        }
        
        public static NumFacet parse(final XMLStreamReader sr) throws XmlException {
            return (NumFacet)getTypeLoader().parse(sr, NumFacet.type, null);
        }
        
        public static NumFacet parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (NumFacet)getTypeLoader().parse(sr, NumFacet.type, options);
        }
        
        public static NumFacet parse(final Node node) throws XmlException {
            return (NumFacet)getTypeLoader().parse(node, NumFacet.type, null);
        }
        
        public static NumFacet parse(final Node node, final XmlOptions options) throws XmlException {
            return (NumFacet)getTypeLoader().parse(node, NumFacet.type, options);
        }
        
        private Factory() {
        }
    }
}
