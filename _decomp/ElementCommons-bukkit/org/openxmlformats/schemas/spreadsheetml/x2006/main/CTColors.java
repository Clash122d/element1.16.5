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

public interface CTColors extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcolors6579type");
    
    CTIndexedColors getIndexedColors();
    
    boolean isSetIndexedColors();
    
    void setIndexedColors(final CTIndexedColors p0);
    
    CTIndexedColors addNewIndexedColors();
    
    void unsetIndexedColors();
    
    CTMRUColors getMruColors();
    
    boolean isSetMruColors();
    
    void setMruColors(final CTMRUColors p0);
    
    CTMRUColors addNewMruColors();
    
    void unsetMruColors();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTColors newInstance() {
            return (CTColors)getTypeLoader().newInstance(CTColors.type, null);
        }
        
        public static CTColors newInstance(final XmlOptions options) {
            return (CTColors)getTypeLoader().newInstance(CTColors.type, options);
        }
        
        public static CTColors parse(final String xmlAsString) throws XmlException {
            return (CTColors)getTypeLoader().parse(xmlAsString, CTColors.type, null);
        }
        
        public static CTColors parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTColors)getTypeLoader().parse(xmlAsString, CTColors.type, options);
        }
        
        public static CTColors parse(final File file) throws XmlException, IOException {
            return (CTColors)getTypeLoader().parse(file, CTColors.type, null);
        }
        
        public static CTColors parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTColors)getTypeLoader().parse(file, CTColors.type, options);
        }
        
        public static CTColors parse(final URL u) throws XmlException, IOException {
            return (CTColors)getTypeLoader().parse(u, CTColors.type, null);
        }
        
        public static CTColors parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTColors)getTypeLoader().parse(u, CTColors.type, options);
        }
        
        public static CTColors parse(final InputStream is) throws XmlException, IOException {
            return (CTColors)getTypeLoader().parse(is, CTColors.type, null);
        }
        
        public static CTColors parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTColors)getTypeLoader().parse(is, CTColors.type, options);
        }
        
        public static CTColors parse(final Reader r) throws XmlException, IOException {
            return (CTColors)getTypeLoader().parse(r, CTColors.type, null);
        }
        
        public static CTColors parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTColors)getTypeLoader().parse(r, CTColors.type, options);
        }
        
        public static CTColors parse(final XMLStreamReader sr) throws XmlException {
            return (CTColors)getTypeLoader().parse(sr, CTColors.type, null);
        }
        
        public static CTColors parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTColors)getTypeLoader().parse(sr, CTColors.type, options);
        }
        
        public static CTColors parse(final Node node) throws XmlException {
            return (CTColors)getTypeLoader().parse(node, CTColors.type, null);
        }
        
        public static CTColors parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTColors)getTypeLoader().parse(node, CTColors.type, options);
        }
        
        private Factory() {
        }
    }
}
