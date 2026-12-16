// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main;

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

public interface VisioDocumentDocument1 extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("visiodocumentd431doctype");
    
    VisioDocumentType getVisioDocument();
    
    void setVisioDocument(final VisioDocumentType p0);
    
    VisioDocumentType addNewVisioDocument();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static VisioDocumentDocument1 newInstance() {
            return (VisioDocumentDocument1)getTypeLoader().newInstance(VisioDocumentDocument1.type, null);
        }
        
        public static VisioDocumentDocument1 newInstance(final XmlOptions options) {
            return (VisioDocumentDocument1)getTypeLoader().newInstance(VisioDocumentDocument1.type, options);
        }
        
        public static VisioDocumentDocument1 parse(final String xmlAsString) throws XmlException {
            return (VisioDocumentDocument1)getTypeLoader().parse(xmlAsString, VisioDocumentDocument1.type, null);
        }
        
        public static VisioDocumentDocument1 parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (VisioDocumentDocument1)getTypeLoader().parse(xmlAsString, VisioDocumentDocument1.type, options);
        }
        
        public static VisioDocumentDocument1 parse(final File file) throws XmlException, IOException {
            return (VisioDocumentDocument1)getTypeLoader().parse(file, VisioDocumentDocument1.type, null);
        }
        
        public static VisioDocumentDocument1 parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (VisioDocumentDocument1)getTypeLoader().parse(file, VisioDocumentDocument1.type, options);
        }
        
        public static VisioDocumentDocument1 parse(final URL u) throws XmlException, IOException {
            return (VisioDocumentDocument1)getTypeLoader().parse(u, VisioDocumentDocument1.type, null);
        }
        
        public static VisioDocumentDocument1 parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (VisioDocumentDocument1)getTypeLoader().parse(u, VisioDocumentDocument1.type, options);
        }
        
        public static VisioDocumentDocument1 parse(final InputStream is) throws XmlException, IOException {
            return (VisioDocumentDocument1)getTypeLoader().parse(is, VisioDocumentDocument1.type, null);
        }
        
        public static VisioDocumentDocument1 parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (VisioDocumentDocument1)getTypeLoader().parse(is, VisioDocumentDocument1.type, options);
        }
        
        public static VisioDocumentDocument1 parse(final Reader r) throws XmlException, IOException {
            return (VisioDocumentDocument1)getTypeLoader().parse(r, VisioDocumentDocument1.type, null);
        }
        
        public static VisioDocumentDocument1 parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (VisioDocumentDocument1)getTypeLoader().parse(r, VisioDocumentDocument1.type, options);
        }
        
        public static VisioDocumentDocument1 parse(final XMLStreamReader sr) throws XmlException {
            return (VisioDocumentDocument1)getTypeLoader().parse(sr, VisioDocumentDocument1.type, null);
        }
        
        public static VisioDocumentDocument1 parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (VisioDocumentDocument1)getTypeLoader().parse(sr, VisioDocumentDocument1.type, options);
        }
        
        public static VisioDocumentDocument1 parse(final Node node) throws XmlException {
            return (VisioDocumentDocument1)getTypeLoader().parse(node, VisioDocumentDocument1.type, null);
        }
        
        public static VisioDocumentDocument1 parse(final Node node, final XmlOptions options) throws XmlException {
            return (VisioDocumentDocument1)getTypeLoader().parse(node, VisioDocumentDocument1.type, options);
        }
        
        private Factory() {
        }
    }
}
