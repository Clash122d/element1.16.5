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

public interface TopLevelSimpleType extends SimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("toplevelsimpletypec958type");
    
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
        
        public static TopLevelSimpleType newInstance() {
            return (TopLevelSimpleType)getTypeLoader().newInstance(TopLevelSimpleType.type, null);
        }
        
        public static TopLevelSimpleType newInstance(final XmlOptions options) {
            return (TopLevelSimpleType)getTypeLoader().newInstance(TopLevelSimpleType.type, options);
        }
        
        public static TopLevelSimpleType parse(final String xmlAsString) throws XmlException {
            return (TopLevelSimpleType)getTypeLoader().parse(xmlAsString, TopLevelSimpleType.type, null);
        }
        
        public static TopLevelSimpleType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (TopLevelSimpleType)getTypeLoader().parse(xmlAsString, TopLevelSimpleType.type, options);
        }
        
        public static TopLevelSimpleType parse(final File file) throws XmlException, IOException {
            return (TopLevelSimpleType)getTypeLoader().parse(file, TopLevelSimpleType.type, null);
        }
        
        public static TopLevelSimpleType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (TopLevelSimpleType)getTypeLoader().parse(file, TopLevelSimpleType.type, options);
        }
        
        public static TopLevelSimpleType parse(final URL u) throws XmlException, IOException {
            return (TopLevelSimpleType)getTypeLoader().parse(u, TopLevelSimpleType.type, null);
        }
        
        public static TopLevelSimpleType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (TopLevelSimpleType)getTypeLoader().parse(u, TopLevelSimpleType.type, options);
        }
        
        public static TopLevelSimpleType parse(final InputStream is) throws XmlException, IOException {
            return (TopLevelSimpleType)getTypeLoader().parse(is, TopLevelSimpleType.type, null);
        }
        
        public static TopLevelSimpleType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (TopLevelSimpleType)getTypeLoader().parse(is, TopLevelSimpleType.type, options);
        }
        
        public static TopLevelSimpleType parse(final Reader r) throws XmlException, IOException {
            return (TopLevelSimpleType)getTypeLoader().parse(r, TopLevelSimpleType.type, null);
        }
        
        public static TopLevelSimpleType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (TopLevelSimpleType)getTypeLoader().parse(r, TopLevelSimpleType.type, options);
        }
        
        public static TopLevelSimpleType parse(final XMLStreamReader sr) throws XmlException {
            return (TopLevelSimpleType)getTypeLoader().parse(sr, TopLevelSimpleType.type, null);
        }
        
        public static TopLevelSimpleType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (TopLevelSimpleType)getTypeLoader().parse(sr, TopLevelSimpleType.type, options);
        }
        
        public static TopLevelSimpleType parse(final Node node) throws XmlException {
            return (TopLevelSimpleType)getTypeLoader().parse(node, TopLevelSimpleType.type, null);
        }
        
        public static TopLevelSimpleType parse(final Node node, final XmlOptions options) throws XmlException {
            return (TopLevelSimpleType)getTypeLoader().parse(node, TopLevelSimpleType.type, options);
        }
        
        private Factory() {
        }
    }
}
