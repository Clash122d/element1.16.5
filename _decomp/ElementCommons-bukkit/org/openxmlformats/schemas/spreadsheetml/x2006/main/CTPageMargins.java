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
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPageMargins extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpagemargins5455type");
    
    double getLeft();
    
    XmlDouble xgetLeft();
    
    void setLeft(final double p0);
    
    void xsetLeft(final XmlDouble p0);
    
    double getRight();
    
    XmlDouble xgetRight();
    
    void setRight(final double p0);
    
    void xsetRight(final XmlDouble p0);
    
    double getTop();
    
    XmlDouble xgetTop();
    
    void setTop(final double p0);
    
    void xsetTop(final XmlDouble p0);
    
    double getBottom();
    
    XmlDouble xgetBottom();
    
    void setBottom(final double p0);
    
    void xsetBottom(final XmlDouble p0);
    
    double getHeader();
    
    XmlDouble xgetHeader();
    
    void setHeader(final double p0);
    
    void xsetHeader(final XmlDouble p0);
    
    double getFooter();
    
    XmlDouble xgetFooter();
    
    void setFooter(final double p0);
    
    void xsetFooter(final XmlDouble p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPageMargins newInstance() {
            return (CTPageMargins)getTypeLoader().newInstance(CTPageMargins.type, null);
        }
        
        public static CTPageMargins newInstance(final XmlOptions options) {
            return (CTPageMargins)getTypeLoader().newInstance(CTPageMargins.type, options);
        }
        
        public static CTPageMargins parse(final String xmlAsString) throws XmlException {
            return (CTPageMargins)getTypeLoader().parse(xmlAsString, CTPageMargins.type, null);
        }
        
        public static CTPageMargins parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPageMargins)getTypeLoader().parse(xmlAsString, CTPageMargins.type, options);
        }
        
        public static CTPageMargins parse(final File file) throws XmlException, IOException {
            return (CTPageMargins)getTypeLoader().parse(file, CTPageMargins.type, null);
        }
        
        public static CTPageMargins parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPageMargins)getTypeLoader().parse(file, CTPageMargins.type, options);
        }
        
        public static CTPageMargins parse(final URL u) throws XmlException, IOException {
            return (CTPageMargins)getTypeLoader().parse(u, CTPageMargins.type, null);
        }
        
        public static CTPageMargins parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPageMargins)getTypeLoader().parse(u, CTPageMargins.type, options);
        }
        
        public static CTPageMargins parse(final InputStream is) throws XmlException, IOException {
            return (CTPageMargins)getTypeLoader().parse(is, CTPageMargins.type, null);
        }
        
        public static CTPageMargins parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPageMargins)getTypeLoader().parse(is, CTPageMargins.type, options);
        }
        
        public static CTPageMargins parse(final Reader r) throws XmlException, IOException {
            return (CTPageMargins)getTypeLoader().parse(r, CTPageMargins.type, null);
        }
        
        public static CTPageMargins parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPageMargins)getTypeLoader().parse(r, CTPageMargins.type, options);
        }
        
        public static CTPageMargins parse(final XMLStreamReader sr) throws XmlException {
            return (CTPageMargins)getTypeLoader().parse(sr, CTPageMargins.type, null);
        }
        
        public static CTPageMargins parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPageMargins)getTypeLoader().parse(sr, CTPageMargins.type, options);
        }
        
        public static CTPageMargins parse(final Node node) throws XmlException {
            return (CTPageMargins)getTypeLoader().parse(node, CTPageMargins.type, null);
        }
        
        public static CTPageMargins parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPageMargins)getTypeLoader().parse(node, CTPageMargins.type, options);
        }
        
        private Factory() {
        }
    }
}
