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

public interface PagesDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("pages52f4doctype");
    
    PagesType getPages();
    
    void setPages(final PagesType p0);
    
    PagesType addNewPages();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static PagesDocument newInstance() {
            return (PagesDocument)getTypeLoader().newInstance(PagesDocument.type, null);
        }
        
        public static PagesDocument newInstance(final XmlOptions options) {
            return (PagesDocument)getTypeLoader().newInstance(PagesDocument.type, options);
        }
        
        public static PagesDocument parse(final String xmlAsString) throws XmlException {
            return (PagesDocument)getTypeLoader().parse(xmlAsString, PagesDocument.type, null);
        }
        
        public static PagesDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (PagesDocument)getTypeLoader().parse(xmlAsString, PagesDocument.type, options);
        }
        
        public static PagesDocument parse(final File file) throws XmlException, IOException {
            return (PagesDocument)getTypeLoader().parse(file, PagesDocument.type, null);
        }
        
        public static PagesDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (PagesDocument)getTypeLoader().parse(file, PagesDocument.type, options);
        }
        
        public static PagesDocument parse(final URL u) throws XmlException, IOException {
            return (PagesDocument)getTypeLoader().parse(u, PagesDocument.type, null);
        }
        
        public static PagesDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (PagesDocument)getTypeLoader().parse(u, PagesDocument.type, options);
        }
        
        public static PagesDocument parse(final InputStream is) throws XmlException, IOException {
            return (PagesDocument)getTypeLoader().parse(is, PagesDocument.type, null);
        }
        
        public static PagesDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (PagesDocument)getTypeLoader().parse(is, PagesDocument.type, options);
        }
        
        public static PagesDocument parse(final Reader r) throws XmlException, IOException {
            return (PagesDocument)getTypeLoader().parse(r, PagesDocument.type, null);
        }
        
        public static PagesDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (PagesDocument)getTypeLoader().parse(r, PagesDocument.type, options);
        }
        
        public static PagesDocument parse(final XMLStreamReader sr) throws XmlException {
            return (PagesDocument)getTypeLoader().parse(sr, PagesDocument.type, null);
        }
        
        public static PagesDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (PagesDocument)getTypeLoader().parse(sr, PagesDocument.type, options);
        }
        
        public static PagesDocument parse(final Node node) throws XmlException {
            return (PagesDocument)getTypeLoader().parse(node, PagesDocument.type, null);
        }
        
        public static PagesDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (PagesDocument)getTypeLoader().parse(node, PagesDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
