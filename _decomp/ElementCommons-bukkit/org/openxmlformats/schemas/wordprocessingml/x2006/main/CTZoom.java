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

public interface CTZoom extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctzoomc275type");
    
    STZoom.Enum getVal();
    
    STZoom xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STZoom.Enum p0);
    
    void xsetVal(final STZoom p0);
    
    void unsetVal();
    
    Object getPercent();
    
    STDecimalNumberOrPercent xgetPercent();
    
    void setPercent(final Object p0);
    
    void xsetPercent(final STDecimalNumberOrPercent p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTZoom newInstance() {
            return (CTZoom)getTypeLoader().newInstance(CTZoom.type, null);
        }
        
        public static CTZoom newInstance(final XmlOptions options) {
            return (CTZoom)getTypeLoader().newInstance(CTZoom.type, options);
        }
        
        public static CTZoom parse(final String xmlAsString) throws XmlException {
            return (CTZoom)getTypeLoader().parse(xmlAsString, CTZoom.type, null);
        }
        
        public static CTZoom parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTZoom)getTypeLoader().parse(xmlAsString, CTZoom.type, options);
        }
        
        public static CTZoom parse(final File file) throws XmlException, IOException {
            return (CTZoom)getTypeLoader().parse(file, CTZoom.type, null);
        }
        
        public static CTZoom parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTZoom)getTypeLoader().parse(file, CTZoom.type, options);
        }
        
        public static CTZoom parse(final URL u) throws XmlException, IOException {
            return (CTZoom)getTypeLoader().parse(u, CTZoom.type, null);
        }
        
        public static CTZoom parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTZoom)getTypeLoader().parse(u, CTZoom.type, options);
        }
        
        public static CTZoom parse(final InputStream is) throws XmlException, IOException {
            return (CTZoom)getTypeLoader().parse(is, CTZoom.type, null);
        }
        
        public static CTZoom parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTZoom)getTypeLoader().parse(is, CTZoom.type, options);
        }
        
        public static CTZoom parse(final Reader r) throws XmlException, IOException {
            return (CTZoom)getTypeLoader().parse(r, CTZoom.type, null);
        }
        
        public static CTZoom parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTZoom)getTypeLoader().parse(r, CTZoom.type, options);
        }
        
        public static CTZoom parse(final XMLStreamReader sr) throws XmlException {
            return (CTZoom)getTypeLoader().parse(sr, CTZoom.type, null);
        }
        
        public static CTZoom parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTZoom)getTypeLoader().parse(sr, CTZoom.type, options);
        }
        
        public static CTZoom parse(final Node node) throws XmlException {
            return (CTZoom)getTypeLoader().parse(node, CTZoom.type, null);
        }
        
        public static CTZoom parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTZoom)getTypeLoader().parse(node, CTZoom.type, options);
        }
        
        private Factory() {
        }
    }
}
