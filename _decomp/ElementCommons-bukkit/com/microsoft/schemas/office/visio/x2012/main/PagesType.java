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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface PagesType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("pagestypef2e7type");
    
    List<PageType> getPageList();
    
    PageType[] getPageArray();
    
    PageType getPageArray(final int p0);
    
    int sizeOfPageArray();
    
    void setPageArray(final PageType[] p0);
    
    void setPageArray(final int p0, final PageType p1);
    
    PageType insertNewPage(final int p0);
    
    PageType addNewPage();
    
    void removePage(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static PagesType newInstance() {
            return (PagesType)getTypeLoader().newInstance(PagesType.type, null);
        }
        
        public static PagesType newInstance(final XmlOptions options) {
            return (PagesType)getTypeLoader().newInstance(PagesType.type, options);
        }
        
        public static PagesType parse(final String xmlAsString) throws XmlException {
            return (PagesType)getTypeLoader().parse(xmlAsString, PagesType.type, null);
        }
        
        public static PagesType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (PagesType)getTypeLoader().parse(xmlAsString, PagesType.type, options);
        }
        
        public static PagesType parse(final File file) throws XmlException, IOException {
            return (PagesType)getTypeLoader().parse(file, PagesType.type, null);
        }
        
        public static PagesType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (PagesType)getTypeLoader().parse(file, PagesType.type, options);
        }
        
        public static PagesType parse(final URL u) throws XmlException, IOException {
            return (PagesType)getTypeLoader().parse(u, PagesType.type, null);
        }
        
        public static PagesType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (PagesType)getTypeLoader().parse(u, PagesType.type, options);
        }
        
        public static PagesType parse(final InputStream is) throws XmlException, IOException {
            return (PagesType)getTypeLoader().parse(is, PagesType.type, null);
        }
        
        public static PagesType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (PagesType)getTypeLoader().parse(is, PagesType.type, options);
        }
        
        public static PagesType parse(final Reader r) throws XmlException, IOException {
            return (PagesType)getTypeLoader().parse(r, PagesType.type, null);
        }
        
        public static PagesType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (PagesType)getTypeLoader().parse(r, PagesType.type, options);
        }
        
        public static PagesType parse(final XMLStreamReader sr) throws XmlException {
            return (PagesType)getTypeLoader().parse(sr, PagesType.type, null);
        }
        
        public static PagesType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (PagesType)getTypeLoader().parse(sr, PagesType.type, options);
        }
        
        public static PagesType parse(final Node node) throws XmlException {
            return (PagesType)getTypeLoader().parse(node, PagesType.type, null);
        }
        
        public static PagesType parse(final Node node, final XmlOptions options) throws XmlException {
            return (PagesType)getTypeLoader().parse(node, PagesType.type, options);
        }
        
        private Factory() {
        }
    }
}
