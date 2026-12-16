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

public interface SequenceDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sequencecba2doctype");
    
    ExplicitGroup getSequence();
    
    void setSequence(final ExplicitGroup p0);
    
    ExplicitGroup addNewSequence();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SequenceDocument newInstance() {
            return (SequenceDocument)getTypeLoader().newInstance(SequenceDocument.type, null);
        }
        
        public static SequenceDocument newInstance(final XmlOptions options) {
            return (SequenceDocument)getTypeLoader().newInstance(SequenceDocument.type, options);
        }
        
        public static SequenceDocument parse(final String xmlAsString) throws XmlException {
            return (SequenceDocument)getTypeLoader().parse(xmlAsString, SequenceDocument.type, null);
        }
        
        public static SequenceDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SequenceDocument)getTypeLoader().parse(xmlAsString, SequenceDocument.type, options);
        }
        
        public static SequenceDocument parse(final File file) throws XmlException, IOException {
            return (SequenceDocument)getTypeLoader().parse(file, SequenceDocument.type, null);
        }
        
        public static SequenceDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SequenceDocument)getTypeLoader().parse(file, SequenceDocument.type, options);
        }
        
        public static SequenceDocument parse(final URL u) throws XmlException, IOException {
            return (SequenceDocument)getTypeLoader().parse(u, SequenceDocument.type, null);
        }
        
        public static SequenceDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SequenceDocument)getTypeLoader().parse(u, SequenceDocument.type, options);
        }
        
        public static SequenceDocument parse(final InputStream is) throws XmlException, IOException {
            return (SequenceDocument)getTypeLoader().parse(is, SequenceDocument.type, null);
        }
        
        public static SequenceDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SequenceDocument)getTypeLoader().parse(is, SequenceDocument.type, options);
        }
        
        public static SequenceDocument parse(final Reader r) throws XmlException, IOException {
            return (SequenceDocument)getTypeLoader().parse(r, SequenceDocument.type, null);
        }
        
        public static SequenceDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SequenceDocument)getTypeLoader().parse(r, SequenceDocument.type, options);
        }
        
        public static SequenceDocument parse(final XMLStreamReader sr) throws XmlException {
            return (SequenceDocument)getTypeLoader().parse(sr, SequenceDocument.type, null);
        }
        
        public static SequenceDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SequenceDocument)getTypeLoader().parse(sr, SequenceDocument.type, options);
        }
        
        public static SequenceDocument parse(final Node node) throws XmlException {
            return (SequenceDocument)getTypeLoader().parse(node, SequenceDocument.type, null);
        }
        
        public static SequenceDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (SequenceDocument)getTypeLoader().parse(node, SequenceDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
