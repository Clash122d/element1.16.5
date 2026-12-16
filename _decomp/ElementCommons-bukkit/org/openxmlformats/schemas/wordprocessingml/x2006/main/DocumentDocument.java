// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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

public interface DocumentDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("document2bd9doctype");
    
    CTDocument1 getDocument();
    
    void setDocument(final CTDocument1 p0);
    
    CTDocument1 addNewDocument();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static DocumentDocument newInstance() {
            return (DocumentDocument)getTypeLoader().newInstance(DocumentDocument.type, null);
        }
        
        public static DocumentDocument newInstance(final XmlOptions options) {
            return (DocumentDocument)getTypeLoader().newInstance(DocumentDocument.type, options);
        }
        
        public static DocumentDocument parse(final String xmlAsString) throws XmlException {
            return (DocumentDocument)getTypeLoader().parse(xmlAsString, DocumentDocument.type, null);
        }
        
        public static DocumentDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (DocumentDocument)getTypeLoader().parse(xmlAsString, DocumentDocument.type, options);
        }
        
        public static DocumentDocument parse(final File file) throws XmlException, IOException {
            return (DocumentDocument)getTypeLoader().parse(file, DocumentDocument.type, null);
        }
        
        public static DocumentDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (DocumentDocument)getTypeLoader().parse(file, DocumentDocument.type, options);
        }
        
        public static DocumentDocument parse(final URL u) throws XmlException, IOException {
            return (DocumentDocument)getTypeLoader().parse(u, DocumentDocument.type, null);
        }
        
        public static DocumentDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (DocumentDocument)getTypeLoader().parse(u, DocumentDocument.type, options);
        }
        
        public static DocumentDocument parse(final InputStream is) throws XmlException, IOException {
            return (DocumentDocument)getTypeLoader().parse(is, DocumentDocument.type, null);
        }
        
        public static DocumentDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (DocumentDocument)getTypeLoader().parse(is, DocumentDocument.type, options);
        }
        
        public static DocumentDocument parse(final Reader r) throws XmlException, IOException {
            return (DocumentDocument)getTypeLoader().parse(r, DocumentDocument.type, null);
        }
        
        public static DocumentDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (DocumentDocument)getTypeLoader().parse(r, DocumentDocument.type, options);
        }
        
        public static DocumentDocument parse(final XMLStreamReader sr) throws XmlException {
            return (DocumentDocument)getTypeLoader().parse(sr, DocumentDocument.type, null);
        }
        
        public static DocumentDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (DocumentDocument)getTypeLoader().parse(sr, DocumentDocument.type, options);
        }
        
        public static DocumentDocument parse(final Node node) throws XmlException {
            return (DocumentDocument)getTypeLoader().parse(node, DocumentDocument.type, null);
        }
        
        public static DocumentDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (DocumentDocument)getTypeLoader().parse(node, DocumentDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
