// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xmlschema;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.metadata.system.sXMLLANG.TypeSystemHolder;
import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface BaseAttribute extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("basece23attrtypetype");
    
    String getBase();
    
    XmlAnyURI xgetBase();
    
    boolean isSetBase();
    
    void setBase(final String p0);
    
    void xsetBase(final XmlAnyURI p0);
    
    void unsetBase();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static BaseAttribute newInstance() {
            return (BaseAttribute)getTypeLoader().newInstance(BaseAttribute.type, null);
        }
        
        public static BaseAttribute newInstance(final XmlOptions options) {
            return (BaseAttribute)getTypeLoader().newInstance(BaseAttribute.type, options);
        }
        
        public static BaseAttribute parse(final String xmlAsString) throws XmlException {
            return (BaseAttribute)getTypeLoader().parse(xmlAsString, BaseAttribute.type, null);
        }
        
        public static BaseAttribute parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (BaseAttribute)getTypeLoader().parse(xmlAsString, BaseAttribute.type, options);
        }
        
        public static BaseAttribute parse(final File file) throws XmlException, IOException {
            return (BaseAttribute)getTypeLoader().parse(file, BaseAttribute.type, null);
        }
        
        public static BaseAttribute parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (BaseAttribute)getTypeLoader().parse(file, BaseAttribute.type, options);
        }
        
        public static BaseAttribute parse(final URL u) throws XmlException, IOException {
            return (BaseAttribute)getTypeLoader().parse(u, BaseAttribute.type, null);
        }
        
        public static BaseAttribute parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (BaseAttribute)getTypeLoader().parse(u, BaseAttribute.type, options);
        }
        
        public static BaseAttribute parse(final InputStream is) throws XmlException, IOException {
            return (BaseAttribute)getTypeLoader().parse(is, BaseAttribute.type, null);
        }
        
        public static BaseAttribute parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (BaseAttribute)getTypeLoader().parse(is, BaseAttribute.type, options);
        }
        
        public static BaseAttribute parse(final Reader r) throws XmlException, IOException {
            return (BaseAttribute)getTypeLoader().parse(r, BaseAttribute.type, null);
        }
        
        public static BaseAttribute parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (BaseAttribute)getTypeLoader().parse(r, BaseAttribute.type, options);
        }
        
        public static BaseAttribute parse(final XMLStreamReader sr) throws XmlException {
            return (BaseAttribute)getTypeLoader().parse(sr, BaseAttribute.type, null);
        }
        
        public static BaseAttribute parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (BaseAttribute)getTypeLoader().parse(sr, BaseAttribute.type, options);
        }
        
        public static BaseAttribute parse(final Node node) throws XmlException {
            return (BaseAttribute)getTypeLoader().parse(node, BaseAttribute.type, null);
        }
        
        public static BaseAttribute parse(final Node node, final XmlOptions options) throws XmlException {
            return (BaseAttribute)getTypeLoader().parse(node, BaseAttribute.type, options);
        }
        
        private Factory() {
        }
    }
}
