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

public interface ChoiceDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("choicedf82doctype");
    
    ExplicitGroup getChoice();
    
    void setChoice(final ExplicitGroup p0);
    
    ExplicitGroup addNewChoice();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ChoiceDocument newInstance() {
            return (ChoiceDocument)getTypeLoader().newInstance(ChoiceDocument.type, null);
        }
        
        public static ChoiceDocument newInstance(final XmlOptions options) {
            return (ChoiceDocument)getTypeLoader().newInstance(ChoiceDocument.type, options);
        }
        
        public static ChoiceDocument parse(final String xmlAsString) throws XmlException {
            return (ChoiceDocument)getTypeLoader().parse(xmlAsString, ChoiceDocument.type, null);
        }
        
        public static ChoiceDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ChoiceDocument)getTypeLoader().parse(xmlAsString, ChoiceDocument.type, options);
        }
        
        public static ChoiceDocument parse(final File file) throws XmlException, IOException {
            return (ChoiceDocument)getTypeLoader().parse(file, ChoiceDocument.type, null);
        }
        
        public static ChoiceDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ChoiceDocument)getTypeLoader().parse(file, ChoiceDocument.type, options);
        }
        
        public static ChoiceDocument parse(final URL u) throws XmlException, IOException {
            return (ChoiceDocument)getTypeLoader().parse(u, ChoiceDocument.type, null);
        }
        
        public static ChoiceDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ChoiceDocument)getTypeLoader().parse(u, ChoiceDocument.type, options);
        }
        
        public static ChoiceDocument parse(final InputStream is) throws XmlException, IOException {
            return (ChoiceDocument)getTypeLoader().parse(is, ChoiceDocument.type, null);
        }
        
        public static ChoiceDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ChoiceDocument)getTypeLoader().parse(is, ChoiceDocument.type, options);
        }
        
        public static ChoiceDocument parse(final Reader r) throws XmlException, IOException {
            return (ChoiceDocument)getTypeLoader().parse(r, ChoiceDocument.type, null);
        }
        
        public static ChoiceDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ChoiceDocument)getTypeLoader().parse(r, ChoiceDocument.type, options);
        }
        
        public static ChoiceDocument parse(final XMLStreamReader sr) throws XmlException {
            return (ChoiceDocument)getTypeLoader().parse(sr, ChoiceDocument.type, null);
        }
        
        public static ChoiceDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ChoiceDocument)getTypeLoader().parse(sr, ChoiceDocument.type, options);
        }
        
        public static ChoiceDocument parse(final Node node) throws XmlException {
            return (ChoiceDocument)getTypeLoader().parse(node, ChoiceDocument.type, null);
        }
        
        public static ChoiceDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (ChoiceDocument)getTypeLoader().parse(node, ChoiceDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
