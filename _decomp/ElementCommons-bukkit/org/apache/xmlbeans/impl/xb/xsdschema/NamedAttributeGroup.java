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
import org.apache.xmlbeans.XmlNCName;
import org.apache.xmlbeans.SchemaType;

public interface NamedAttributeGroup extends AttributeGroup
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("namedattributegroup2e29type");
    
    String getName();
    
    XmlNCName xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlNCName p0);
    
    void unsetName();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static NamedAttributeGroup newInstance() {
            return (NamedAttributeGroup)getTypeLoader().newInstance(NamedAttributeGroup.type, null);
        }
        
        public static NamedAttributeGroup newInstance(final XmlOptions options) {
            return (NamedAttributeGroup)getTypeLoader().newInstance(NamedAttributeGroup.type, options);
        }
        
        public static NamedAttributeGroup parse(final String xmlAsString) throws XmlException {
            return (NamedAttributeGroup)getTypeLoader().parse(xmlAsString, NamedAttributeGroup.type, null);
        }
        
        public static NamedAttributeGroup parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (NamedAttributeGroup)getTypeLoader().parse(xmlAsString, NamedAttributeGroup.type, options);
        }
        
        public static NamedAttributeGroup parse(final File file) throws XmlException, IOException {
            return (NamedAttributeGroup)getTypeLoader().parse(file, NamedAttributeGroup.type, null);
        }
        
        public static NamedAttributeGroup parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (NamedAttributeGroup)getTypeLoader().parse(file, NamedAttributeGroup.type, options);
        }
        
        public static NamedAttributeGroup parse(final URL u) throws XmlException, IOException {
            return (NamedAttributeGroup)getTypeLoader().parse(u, NamedAttributeGroup.type, null);
        }
        
        public static NamedAttributeGroup parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (NamedAttributeGroup)getTypeLoader().parse(u, NamedAttributeGroup.type, options);
        }
        
        public static NamedAttributeGroup parse(final InputStream is) throws XmlException, IOException {
            return (NamedAttributeGroup)getTypeLoader().parse(is, NamedAttributeGroup.type, null);
        }
        
        public static NamedAttributeGroup parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (NamedAttributeGroup)getTypeLoader().parse(is, NamedAttributeGroup.type, options);
        }
        
        public static NamedAttributeGroup parse(final Reader r) throws XmlException, IOException {
            return (NamedAttributeGroup)getTypeLoader().parse(r, NamedAttributeGroup.type, null);
        }
        
        public static NamedAttributeGroup parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (NamedAttributeGroup)getTypeLoader().parse(r, NamedAttributeGroup.type, options);
        }
        
        public static NamedAttributeGroup parse(final XMLStreamReader sr) throws XmlException {
            return (NamedAttributeGroup)getTypeLoader().parse(sr, NamedAttributeGroup.type, null);
        }
        
        public static NamedAttributeGroup parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (NamedAttributeGroup)getTypeLoader().parse(sr, NamedAttributeGroup.type, options);
        }
        
        public static NamedAttributeGroup parse(final Node node) throws XmlException {
            return (NamedAttributeGroup)getTypeLoader().parse(node, NamedAttributeGroup.type, null);
        }
        
        public static NamedAttributeGroup parse(final Node node, final XmlOptions options) throws XmlException {
            return (NamedAttributeGroup)getTypeLoader().parse(node, NamedAttributeGroup.type, options);
        }
        
        private Factory() {
        }
    }
}
