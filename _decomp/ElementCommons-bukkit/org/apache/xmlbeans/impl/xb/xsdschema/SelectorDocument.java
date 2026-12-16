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
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface SelectorDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("selectorcb44doctype");
    
    Selector getSelector();
    
    void setSelector(final Selector p0);
    
    Selector addNewSelector();
    
    public interface Selector extends Annotated
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("selector233felemtype");
        
        String getXpath();
        
        Xpath xgetXpath();
        
        void setXpath(final String p0);
        
        void xsetXpath(final Xpath p0);
        
        public interface Xpath extends XmlToken
        {
            public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("xpath6f9aattrtype");
            
            public static final class Factory
            {
                private static synchronized TypeSystemHolder getTypeLoader() {
                    return TypeSystemHolder.typeSystem;
                }
                
                public static Xpath newValue(final Object obj) {
                    return (Xpath)Xpath.type.newValue(obj);
                }
                
                public static Xpath newInstance() {
                    return (Xpath)getTypeLoader().newInstance(Xpath.type, null);
                }
                
                public static Xpath newInstance(final XmlOptions options) {
                    return (Xpath)getTypeLoader().newInstance(Xpath.type, options);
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
            
            public static Selector newInstance() {
                return (Selector)getTypeLoader().newInstance(Selector.type, null);
            }
            
            public static Selector newInstance(final XmlOptions options) {
                return (Selector)getTypeLoader().newInstance(Selector.type, options);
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
        
        public static SelectorDocument newInstance() {
            return (SelectorDocument)getTypeLoader().newInstance(SelectorDocument.type, null);
        }
        
        public static SelectorDocument newInstance(final XmlOptions options) {
            return (SelectorDocument)getTypeLoader().newInstance(SelectorDocument.type, options);
        }
        
        public static SelectorDocument parse(final String xmlAsString) throws XmlException {
            return (SelectorDocument)getTypeLoader().parse(xmlAsString, SelectorDocument.type, null);
        }
        
        public static SelectorDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SelectorDocument)getTypeLoader().parse(xmlAsString, SelectorDocument.type, options);
        }
        
        public static SelectorDocument parse(final File file) throws XmlException, IOException {
            return (SelectorDocument)getTypeLoader().parse(file, SelectorDocument.type, null);
        }
        
        public static SelectorDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SelectorDocument)getTypeLoader().parse(file, SelectorDocument.type, options);
        }
        
        public static SelectorDocument parse(final URL u) throws XmlException, IOException {
            return (SelectorDocument)getTypeLoader().parse(u, SelectorDocument.type, null);
        }
        
        public static SelectorDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SelectorDocument)getTypeLoader().parse(u, SelectorDocument.type, options);
        }
        
        public static SelectorDocument parse(final InputStream is) throws XmlException, IOException {
            return (SelectorDocument)getTypeLoader().parse(is, SelectorDocument.type, null);
        }
        
        public static SelectorDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SelectorDocument)getTypeLoader().parse(is, SelectorDocument.type, options);
        }
        
        public static SelectorDocument parse(final Reader r) throws XmlException, IOException {
            return (SelectorDocument)getTypeLoader().parse(r, SelectorDocument.type, null);
        }
        
        public static SelectorDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SelectorDocument)getTypeLoader().parse(r, SelectorDocument.type, options);
        }
        
        public static SelectorDocument parse(final XMLStreamReader sr) throws XmlException {
            return (SelectorDocument)getTypeLoader().parse(sr, SelectorDocument.type, null);
        }
        
        public static SelectorDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SelectorDocument)getTypeLoader().parse(sr, SelectorDocument.type, options);
        }
        
        public static SelectorDocument parse(final Node node) throws XmlException {
            return (SelectorDocument)getTypeLoader().parse(node, SelectorDocument.type, null);
        }
        
        public static SelectorDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (SelectorDocument)getTypeLoader().parse(node, SelectorDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
