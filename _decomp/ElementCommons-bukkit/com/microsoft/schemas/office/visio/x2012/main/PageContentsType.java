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

public interface PageContentsType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("pagecontentstypea5d0type");
    
    ShapesType getShapes();
    
    boolean isSetShapes();
    
    void setShapes(final ShapesType p0);
    
    ShapesType addNewShapes();
    
    void unsetShapes();
    
    ConnectsType getConnects();
    
    boolean isSetConnects();
    
    void setConnects(final ConnectsType p0);
    
    ConnectsType addNewConnects();
    
    void unsetConnects();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static PageContentsType newInstance() {
            return (PageContentsType)getTypeLoader().newInstance(PageContentsType.type, null);
        }
        
        public static PageContentsType newInstance(final XmlOptions options) {
            return (PageContentsType)getTypeLoader().newInstance(PageContentsType.type, options);
        }
        
        public static PageContentsType parse(final String xmlAsString) throws XmlException {
            return (PageContentsType)getTypeLoader().parse(xmlAsString, PageContentsType.type, null);
        }
        
        public static PageContentsType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (PageContentsType)getTypeLoader().parse(xmlAsString, PageContentsType.type, options);
        }
        
        public static PageContentsType parse(final File file) throws XmlException, IOException {
            return (PageContentsType)getTypeLoader().parse(file, PageContentsType.type, null);
        }
        
        public static PageContentsType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (PageContentsType)getTypeLoader().parse(file, PageContentsType.type, options);
        }
        
        public static PageContentsType parse(final URL u) throws XmlException, IOException {
            return (PageContentsType)getTypeLoader().parse(u, PageContentsType.type, null);
        }
        
        public static PageContentsType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (PageContentsType)getTypeLoader().parse(u, PageContentsType.type, options);
        }
        
        public static PageContentsType parse(final InputStream is) throws XmlException, IOException {
            return (PageContentsType)getTypeLoader().parse(is, PageContentsType.type, null);
        }
        
        public static PageContentsType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (PageContentsType)getTypeLoader().parse(is, PageContentsType.type, options);
        }
        
        public static PageContentsType parse(final Reader r) throws XmlException, IOException {
            return (PageContentsType)getTypeLoader().parse(r, PageContentsType.type, null);
        }
        
        public static PageContentsType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (PageContentsType)getTypeLoader().parse(r, PageContentsType.type, options);
        }
        
        public static PageContentsType parse(final XMLStreamReader sr) throws XmlException {
            return (PageContentsType)getTypeLoader().parse(sr, PageContentsType.type, null);
        }
        
        public static PageContentsType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (PageContentsType)getTypeLoader().parse(sr, PageContentsType.type, options);
        }
        
        public static PageContentsType parse(final Node node) throws XmlException {
            return (PageContentsType)getTypeLoader().parse(node, PageContentsType.type, null);
        }
        
        public static PageContentsType parse(final Node node, final XmlOptions options) throws XmlException {
            return (PageContentsType)getTypeLoader().parse(node, PageContentsType.type, options);
        }
        
        private Factory() {
        }
    }
}
