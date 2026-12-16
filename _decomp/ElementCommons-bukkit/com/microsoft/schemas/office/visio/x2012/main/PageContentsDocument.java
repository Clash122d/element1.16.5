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

public interface PageContentsDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("pagecontentsfc8bdoctype");
    
    PageContentsType getPageContents();
    
    void setPageContents(final PageContentsType p0);
    
    PageContentsType addNewPageContents();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static PageContentsDocument newInstance() {
            return (PageContentsDocument)getTypeLoader().newInstance(PageContentsDocument.type, null);
        }
        
        public static PageContentsDocument newInstance(final XmlOptions options) {
            return (PageContentsDocument)getTypeLoader().newInstance(PageContentsDocument.type, options);
        }
        
        public static PageContentsDocument parse(final String xmlAsString) throws XmlException {
            return (PageContentsDocument)getTypeLoader().parse(xmlAsString, PageContentsDocument.type, null);
        }
        
        public static PageContentsDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (PageContentsDocument)getTypeLoader().parse(xmlAsString, PageContentsDocument.type, options);
        }
        
        public static PageContentsDocument parse(final File file) throws XmlException, IOException {
            return (PageContentsDocument)getTypeLoader().parse(file, PageContentsDocument.type, null);
        }
        
        public static PageContentsDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (PageContentsDocument)getTypeLoader().parse(file, PageContentsDocument.type, options);
        }
        
        public static PageContentsDocument parse(final URL u) throws XmlException, IOException {
            return (PageContentsDocument)getTypeLoader().parse(u, PageContentsDocument.type, null);
        }
        
        public static PageContentsDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (PageContentsDocument)getTypeLoader().parse(u, PageContentsDocument.type, options);
        }
        
        public static PageContentsDocument parse(final InputStream is) throws XmlException, IOException {
            return (PageContentsDocument)getTypeLoader().parse(is, PageContentsDocument.type, null);
        }
        
        public static PageContentsDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (PageContentsDocument)getTypeLoader().parse(is, PageContentsDocument.type, options);
        }
        
        public static PageContentsDocument parse(final Reader r) throws XmlException, IOException {
            return (PageContentsDocument)getTypeLoader().parse(r, PageContentsDocument.type, null);
        }
        
        public static PageContentsDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (PageContentsDocument)getTypeLoader().parse(r, PageContentsDocument.type, options);
        }
        
        public static PageContentsDocument parse(final XMLStreamReader sr) throws XmlException {
            return (PageContentsDocument)getTypeLoader().parse(sr, PageContentsDocument.type, null);
        }
        
        public static PageContentsDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (PageContentsDocument)getTypeLoader().parse(sr, PageContentsDocument.type, options);
        }
        
        public static PageContentsDocument parse(final Node node) throws XmlException {
            return (PageContentsDocument)getTypeLoader().parse(node, PageContentsDocument.type, null);
        }
        
        public static PageContentsDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (PageContentsDocument)getTypeLoader().parse(node, PageContentsDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
