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
import org.apache.xmlbeans.XmlQName;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;

public interface AttributeGroupRef extends AttributeGroup
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("attributegroupref8375type");
    
    QName getRef();
    
    XmlQName xgetRef();
    
    boolean isSetRef();
    
    void setRef(final QName p0);
    
    void xsetRef(final XmlQName p0);
    
    void unsetRef();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static AttributeGroupRef newInstance() {
            return (AttributeGroupRef)getTypeLoader().newInstance(AttributeGroupRef.type, null);
        }
        
        public static AttributeGroupRef newInstance(final XmlOptions options) {
            return (AttributeGroupRef)getTypeLoader().newInstance(AttributeGroupRef.type, options);
        }
        
        public static AttributeGroupRef parse(final String xmlAsString) throws XmlException {
            return (AttributeGroupRef)getTypeLoader().parse(xmlAsString, AttributeGroupRef.type, null);
        }
        
        public static AttributeGroupRef parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (AttributeGroupRef)getTypeLoader().parse(xmlAsString, AttributeGroupRef.type, options);
        }
        
        public static AttributeGroupRef parse(final File file) throws XmlException, IOException {
            return (AttributeGroupRef)getTypeLoader().parse(file, AttributeGroupRef.type, null);
        }
        
        public static AttributeGroupRef parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (AttributeGroupRef)getTypeLoader().parse(file, AttributeGroupRef.type, options);
        }
        
        public static AttributeGroupRef parse(final URL u) throws XmlException, IOException {
            return (AttributeGroupRef)getTypeLoader().parse(u, AttributeGroupRef.type, null);
        }
        
        public static AttributeGroupRef parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (AttributeGroupRef)getTypeLoader().parse(u, AttributeGroupRef.type, options);
        }
        
        public static AttributeGroupRef parse(final InputStream is) throws XmlException, IOException {
            return (AttributeGroupRef)getTypeLoader().parse(is, AttributeGroupRef.type, null);
        }
        
        public static AttributeGroupRef parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (AttributeGroupRef)getTypeLoader().parse(is, AttributeGroupRef.type, options);
        }
        
        public static AttributeGroupRef parse(final Reader r) throws XmlException, IOException {
            return (AttributeGroupRef)getTypeLoader().parse(r, AttributeGroupRef.type, null);
        }
        
        public static AttributeGroupRef parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (AttributeGroupRef)getTypeLoader().parse(r, AttributeGroupRef.type, options);
        }
        
        public static AttributeGroupRef parse(final XMLStreamReader sr) throws XmlException {
            return (AttributeGroupRef)getTypeLoader().parse(sr, AttributeGroupRef.type, null);
        }
        
        public static AttributeGroupRef parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (AttributeGroupRef)getTypeLoader().parse(sr, AttributeGroupRef.type, options);
        }
        
        public static AttributeGroupRef parse(final Node node) throws XmlException {
            return (AttributeGroupRef)getTypeLoader().parse(node, AttributeGroupRef.type, null);
        }
        
        public static AttributeGroupRef parse(final Node node, final XmlOptions options) throws XmlException {
            return (AttributeGroupRef)getTypeLoader().parse(node, AttributeGroupRef.type, options);
        }
        
        private Factory() {
        }
    }
}
