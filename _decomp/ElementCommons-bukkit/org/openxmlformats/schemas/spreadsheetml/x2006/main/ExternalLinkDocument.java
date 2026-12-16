// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.schemas.ooxml.system.ooxml.TypeSystemHolder;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface ExternalLinkDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("externallinkb4c2doctype");
    
    CTExternalLink getExternalLink();
    
    void setExternalLink(final CTExternalLink p0);
    
    CTExternalLink addNewExternalLink();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ExternalLinkDocument newInstance() {
            return (ExternalLinkDocument)getTypeLoader().newInstance(ExternalLinkDocument.type, null);
        }
        
        public static ExternalLinkDocument newInstance(final XmlOptions options) {
            return (ExternalLinkDocument)getTypeLoader().newInstance(ExternalLinkDocument.type, options);
        }
        
        public static ExternalLinkDocument parse(final String xmlAsString) throws XmlException {
            return (ExternalLinkDocument)getTypeLoader().parse(xmlAsString, ExternalLinkDocument.type, null);
        }
        
        public static ExternalLinkDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ExternalLinkDocument)getTypeLoader().parse(xmlAsString, ExternalLinkDocument.type, options);
        }
        
        public static ExternalLinkDocument parse(final File file) throws XmlException, IOException {
            return (ExternalLinkDocument)getTypeLoader().parse(file, ExternalLinkDocument.type, null);
        }
        
        public static ExternalLinkDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ExternalLinkDocument)getTypeLoader().parse(file, ExternalLinkDocument.type, options);
        }
        
        public static ExternalLinkDocument parse(final URL u) throws XmlException, IOException {
            return (ExternalLinkDocument)getTypeLoader().parse(u, ExternalLinkDocument.type, null);
        }
        
        public static ExternalLinkDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ExternalLinkDocument)getTypeLoader().parse(u, ExternalLinkDocument.type, options);
        }
        
        public static ExternalLinkDocument parse(final InputStream is) throws XmlException, IOException {
            return (ExternalLinkDocument)getTypeLoader().parse(is, ExternalLinkDocument.type, null);
        }
        
        public static ExternalLinkDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ExternalLinkDocument)getTypeLoader().parse(is, ExternalLinkDocument.type, options);
        }
        
        public static ExternalLinkDocument parse(final Reader r) throws XmlException, IOException {
            return (ExternalLinkDocument)getTypeLoader().parse(r, ExternalLinkDocument.type, null);
        }
        
        public static ExternalLinkDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ExternalLinkDocument)getTypeLoader().parse(r, ExternalLinkDocument.type, options);
        }
        
        public static ExternalLinkDocument parse(final XMLStreamReader sr) throws XmlException {
            return (ExternalLinkDocument)getTypeLoader().parse(sr, ExternalLinkDocument.type, null);
        }
        
        public static ExternalLinkDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ExternalLinkDocument)getTypeLoader().parse(sr, ExternalLinkDocument.type, options);
        }
        
        public static ExternalLinkDocument parse(final Node node) throws XmlException {
            return (ExternalLinkDocument)getTypeLoader().parse(node, ExternalLinkDocument.type, null);
        }
        
        public static ExternalLinkDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (ExternalLinkDocument)getTypeLoader().parse(node, ExternalLinkDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
