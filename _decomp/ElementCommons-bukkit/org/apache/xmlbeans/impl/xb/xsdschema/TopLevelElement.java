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

public interface TopLevelElement extends Element
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("toplevelelement98d8type");
    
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
        
        public static TopLevelElement newInstance() {
            return (TopLevelElement)getTypeLoader().newInstance(TopLevelElement.type, null);
        }
        
        public static TopLevelElement newInstance(final XmlOptions options) {
            return (TopLevelElement)getTypeLoader().newInstance(TopLevelElement.type, options);
        }
        
        public static TopLevelElement parse(final String xmlAsString) throws XmlException {
            return (TopLevelElement)getTypeLoader().parse(xmlAsString, TopLevelElement.type, null);
        }
        
        public static TopLevelElement parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (TopLevelElement)getTypeLoader().parse(xmlAsString, TopLevelElement.type, options);
        }
        
        public static TopLevelElement parse(final File file) throws XmlException, IOException {
            return (TopLevelElement)getTypeLoader().parse(file, TopLevelElement.type, null);
        }
        
        public static TopLevelElement parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (TopLevelElement)getTypeLoader().parse(file, TopLevelElement.type, options);
        }
        
        public static TopLevelElement parse(final URL u) throws XmlException, IOException {
            return (TopLevelElement)getTypeLoader().parse(u, TopLevelElement.type, null);
        }
        
        public static TopLevelElement parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (TopLevelElement)getTypeLoader().parse(u, TopLevelElement.type, options);
        }
        
        public static TopLevelElement parse(final InputStream is) throws XmlException, IOException {
            return (TopLevelElement)getTypeLoader().parse(is, TopLevelElement.type, null);
        }
        
        public static TopLevelElement parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (TopLevelElement)getTypeLoader().parse(is, TopLevelElement.type, options);
        }
        
        public static TopLevelElement parse(final Reader r) throws XmlException, IOException {
            return (TopLevelElement)getTypeLoader().parse(r, TopLevelElement.type, null);
        }
        
        public static TopLevelElement parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (TopLevelElement)getTypeLoader().parse(r, TopLevelElement.type, options);
        }
        
        public static TopLevelElement parse(final XMLStreamReader sr) throws XmlException {
            return (TopLevelElement)getTypeLoader().parse(sr, TopLevelElement.type, null);
        }
        
        public static TopLevelElement parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (TopLevelElement)getTypeLoader().parse(sr, TopLevelElement.type, options);
        }
        
        public static TopLevelElement parse(final Node node) throws XmlException {
            return (TopLevelElement)getTypeLoader().parse(node, TopLevelElement.type, null);
        }
        
        public static TopLevelElement parse(final Node node, final XmlOptions options) throws XmlException {
            return (TopLevelElement)getTypeLoader().parse(node, TopLevelElement.type, options);
        }
        
        private Factory() {
        }
    }
}
