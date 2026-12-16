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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;

public interface PageSheetType extends SheetType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("pagesheettype679btype");
    
    String getUniqueID();
    
    XmlString xgetUniqueID();
    
    boolean isSetUniqueID();
    
    void setUniqueID(final String p0);
    
    void xsetUniqueID(final XmlString p0);
    
    void unsetUniqueID();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static PageSheetType newInstance() {
            return (PageSheetType)getTypeLoader().newInstance(PageSheetType.type, null);
        }
        
        public static PageSheetType newInstance(final XmlOptions options) {
            return (PageSheetType)getTypeLoader().newInstance(PageSheetType.type, options);
        }
        
        public static PageSheetType parse(final String xmlAsString) throws XmlException {
            return (PageSheetType)getTypeLoader().parse(xmlAsString, PageSheetType.type, null);
        }
        
        public static PageSheetType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (PageSheetType)getTypeLoader().parse(xmlAsString, PageSheetType.type, options);
        }
        
        public static PageSheetType parse(final File file) throws XmlException, IOException {
            return (PageSheetType)getTypeLoader().parse(file, PageSheetType.type, null);
        }
        
        public static PageSheetType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (PageSheetType)getTypeLoader().parse(file, PageSheetType.type, options);
        }
        
        public static PageSheetType parse(final URL u) throws XmlException, IOException {
            return (PageSheetType)getTypeLoader().parse(u, PageSheetType.type, null);
        }
        
        public static PageSheetType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (PageSheetType)getTypeLoader().parse(u, PageSheetType.type, options);
        }
        
        public static PageSheetType parse(final InputStream is) throws XmlException, IOException {
            return (PageSheetType)getTypeLoader().parse(is, PageSheetType.type, null);
        }
        
        public static PageSheetType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (PageSheetType)getTypeLoader().parse(is, PageSheetType.type, options);
        }
        
        public static PageSheetType parse(final Reader r) throws XmlException, IOException {
            return (PageSheetType)getTypeLoader().parse(r, PageSheetType.type, null);
        }
        
        public static PageSheetType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (PageSheetType)getTypeLoader().parse(r, PageSheetType.type, options);
        }
        
        public static PageSheetType parse(final XMLStreamReader sr) throws XmlException {
            return (PageSheetType)getTypeLoader().parse(sr, PageSheetType.type, null);
        }
        
        public static PageSheetType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (PageSheetType)getTypeLoader().parse(sr, PageSheetType.type, options);
        }
        
        public static PageSheetType parse(final Node node) throws XmlException {
            return (PageSheetType)getTypeLoader().parse(node, PageSheetType.type, null);
        }
        
        public static PageSheetType parse(final Node node, final XmlOptions options) throws XmlException {
            return (PageSheetType)getTypeLoader().parse(node, PageSheetType.type, options);
        }
        
        private Factory() {
        }
    }
}
