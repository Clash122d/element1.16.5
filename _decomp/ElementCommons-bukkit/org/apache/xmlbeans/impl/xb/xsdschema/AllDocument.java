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
import org.apache.xmlbeans.XmlObject;

public interface AllDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("all7214doctype");
    
    All getAll();
    
    void setAll(final All p0);
    
    All addNewAll();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static AllDocument newInstance() {
            return (AllDocument)getTypeLoader().newInstance(AllDocument.type, null);
        }
        
        public static AllDocument newInstance(final XmlOptions options) {
            return (AllDocument)getTypeLoader().newInstance(AllDocument.type, options);
        }
        
        public static AllDocument parse(final String xmlAsString) throws XmlException {
            return (AllDocument)getTypeLoader().parse(xmlAsString, AllDocument.type, null);
        }
        
        public static AllDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (AllDocument)getTypeLoader().parse(xmlAsString, AllDocument.type, options);
        }
        
        public static AllDocument parse(final File file) throws XmlException, IOException {
            return (AllDocument)getTypeLoader().parse(file, AllDocument.type, null);
        }
        
        public static AllDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (AllDocument)getTypeLoader().parse(file, AllDocument.type, options);
        }
        
        public static AllDocument parse(final URL u) throws XmlException, IOException {
            return (AllDocument)getTypeLoader().parse(u, AllDocument.type, null);
        }
        
        public static AllDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (AllDocument)getTypeLoader().parse(u, AllDocument.type, options);
        }
        
        public static AllDocument parse(final InputStream is) throws XmlException, IOException {
            return (AllDocument)getTypeLoader().parse(is, AllDocument.type, null);
        }
        
        public static AllDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (AllDocument)getTypeLoader().parse(is, AllDocument.type, options);
        }
        
        public static AllDocument parse(final Reader r) throws XmlException, IOException {
            return (AllDocument)getTypeLoader().parse(r, AllDocument.type, null);
        }
        
        public static AllDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (AllDocument)getTypeLoader().parse(r, AllDocument.type, options);
        }
        
        public static AllDocument parse(final XMLStreamReader sr) throws XmlException {
            return (AllDocument)getTypeLoader().parse(sr, AllDocument.type, null);
        }
        
        public static AllDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (AllDocument)getTypeLoader().parse(sr, AllDocument.type, options);
        }
        
        public static AllDocument parse(final Node node) throws XmlException {
            return (AllDocument)getTypeLoader().parse(node, AllDocument.type, null);
        }
        
        public static AllDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (AllDocument)getTypeLoader().parse(node, AllDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
