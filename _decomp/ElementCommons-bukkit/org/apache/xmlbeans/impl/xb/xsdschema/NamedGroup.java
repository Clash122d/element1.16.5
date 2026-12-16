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

public interface NamedGroup extends RealGroup
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("namedgroup878dtype");
    
    String getName();
    
    XmlNCName xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlNCName p0);
    
    void unsetName();
    
    public interface All extends org.apache.xmlbeans.impl.xb.xsdschema.All
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("all82daelemtype");
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static All newInstance() {
                return (All)getTypeLoader().newInstance(All.type, null);
            }
            
            public static All newInstance(final XmlOptions options) {
                return (All)getTypeLoader().newInstance(All.type, options);
            }
            
            private Factory() {
            }
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static NamedGroup newInstance() {
            return (NamedGroup)getTypeLoader().newInstance(NamedGroup.type, null);
        }
        
        public static NamedGroup newInstance(final XmlOptions options) {
            return (NamedGroup)getTypeLoader().newInstance(NamedGroup.type, options);
        }
        
        public static NamedGroup parse(final String xmlAsString) throws XmlException {
            return (NamedGroup)getTypeLoader().parse(xmlAsString, NamedGroup.type, null);
        }
        
        public static NamedGroup parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (NamedGroup)getTypeLoader().parse(xmlAsString, NamedGroup.type, options);
        }
        
        public static NamedGroup parse(final File file) throws XmlException, IOException {
            return (NamedGroup)getTypeLoader().parse(file, NamedGroup.type, null);
        }
        
        public static NamedGroup parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (NamedGroup)getTypeLoader().parse(file, NamedGroup.type, options);
        }
        
        public static NamedGroup parse(final URL u) throws XmlException, IOException {
            return (NamedGroup)getTypeLoader().parse(u, NamedGroup.type, null);
        }
        
        public static NamedGroup parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (NamedGroup)getTypeLoader().parse(u, NamedGroup.type, options);
        }
        
        public static NamedGroup parse(final InputStream is) throws XmlException, IOException {
            return (NamedGroup)getTypeLoader().parse(is, NamedGroup.type, null);
        }
        
        public static NamedGroup parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (NamedGroup)getTypeLoader().parse(is, NamedGroup.type, options);
        }
        
        public static NamedGroup parse(final Reader r) throws XmlException, IOException {
            return (NamedGroup)getTypeLoader().parse(r, NamedGroup.type, null);
        }
        
        public static NamedGroup parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (NamedGroup)getTypeLoader().parse(r, NamedGroup.type, options);
        }
        
        public static NamedGroup parse(final XMLStreamReader sr) throws XmlException {
            return (NamedGroup)getTypeLoader().parse(sr, NamedGroup.type, null);
        }
        
        public static NamedGroup parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (NamedGroup)getTypeLoader().parse(sr, NamedGroup.type, options);
        }
        
        public static NamedGroup parse(final Node node) throws XmlException {
            return (NamedGroup)getTypeLoader().parse(node, NamedGroup.type, null);
        }
        
        public static NamedGroup parse(final Node node, final XmlOptions options) throws XmlException {
            return (NamedGroup)getTypeLoader().parse(node, NamedGroup.type, options);
        }
        
        private Factory() {
        }
    }
}
