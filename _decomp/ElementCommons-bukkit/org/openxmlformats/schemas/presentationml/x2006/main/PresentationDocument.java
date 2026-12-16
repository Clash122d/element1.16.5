// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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

public interface PresentationDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("presentation02f7doctype");
    
    CTPresentation getPresentation();
    
    void setPresentation(final CTPresentation p0);
    
    CTPresentation addNewPresentation();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static PresentationDocument newInstance() {
            return (PresentationDocument)getTypeLoader().newInstance(PresentationDocument.type, null);
        }
        
        public static PresentationDocument newInstance(final XmlOptions options) {
            return (PresentationDocument)getTypeLoader().newInstance(PresentationDocument.type, options);
        }
        
        public static PresentationDocument parse(final String xmlAsString) throws XmlException {
            return (PresentationDocument)getTypeLoader().parse(xmlAsString, PresentationDocument.type, null);
        }
        
        public static PresentationDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (PresentationDocument)getTypeLoader().parse(xmlAsString, PresentationDocument.type, options);
        }
        
        public static PresentationDocument parse(final File file) throws XmlException, IOException {
            return (PresentationDocument)getTypeLoader().parse(file, PresentationDocument.type, null);
        }
        
        public static PresentationDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (PresentationDocument)getTypeLoader().parse(file, PresentationDocument.type, options);
        }
        
        public static PresentationDocument parse(final URL u) throws XmlException, IOException {
            return (PresentationDocument)getTypeLoader().parse(u, PresentationDocument.type, null);
        }
        
        public static PresentationDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (PresentationDocument)getTypeLoader().parse(u, PresentationDocument.type, options);
        }
        
        public static PresentationDocument parse(final InputStream is) throws XmlException, IOException {
            return (PresentationDocument)getTypeLoader().parse(is, PresentationDocument.type, null);
        }
        
        public static PresentationDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (PresentationDocument)getTypeLoader().parse(is, PresentationDocument.type, options);
        }
        
        public static PresentationDocument parse(final Reader r) throws XmlException, IOException {
            return (PresentationDocument)getTypeLoader().parse(r, PresentationDocument.type, null);
        }
        
        public static PresentationDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (PresentationDocument)getTypeLoader().parse(r, PresentationDocument.type, options);
        }
        
        public static PresentationDocument parse(final XMLStreamReader sr) throws XmlException {
            return (PresentationDocument)getTypeLoader().parse(sr, PresentationDocument.type, null);
        }
        
        public static PresentationDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (PresentationDocument)getTypeLoader().parse(sr, PresentationDocument.type, options);
        }
        
        public static PresentationDocument parse(final Node node) throws XmlException {
            return (PresentationDocument)getTypeLoader().parse(node, PresentationDocument.type, null);
        }
        
        public static PresentationDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (PresentationDocument)getTypeLoader().parse(node, PresentationDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
