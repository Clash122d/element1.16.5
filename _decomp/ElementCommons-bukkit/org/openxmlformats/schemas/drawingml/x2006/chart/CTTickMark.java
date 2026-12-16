// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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

public interface CTTickMark extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttickmarke7f2type");
    
    STTickMark.Enum getVal();
    
    STTickMark xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STTickMark.Enum p0);
    
    void xsetVal(final STTickMark p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTickMark newInstance() {
            return (CTTickMark)getTypeLoader().newInstance(CTTickMark.type, null);
        }
        
        public static CTTickMark newInstance(final XmlOptions options) {
            return (CTTickMark)getTypeLoader().newInstance(CTTickMark.type, options);
        }
        
        public static CTTickMark parse(final String xmlAsString) throws XmlException {
            return (CTTickMark)getTypeLoader().parse(xmlAsString, CTTickMark.type, null);
        }
        
        public static CTTickMark parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTickMark)getTypeLoader().parse(xmlAsString, CTTickMark.type, options);
        }
        
        public static CTTickMark parse(final File file) throws XmlException, IOException {
            return (CTTickMark)getTypeLoader().parse(file, CTTickMark.type, null);
        }
        
        public static CTTickMark parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTickMark)getTypeLoader().parse(file, CTTickMark.type, options);
        }
        
        public static CTTickMark parse(final URL u) throws XmlException, IOException {
            return (CTTickMark)getTypeLoader().parse(u, CTTickMark.type, null);
        }
        
        public static CTTickMark parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTickMark)getTypeLoader().parse(u, CTTickMark.type, options);
        }
        
        public static CTTickMark parse(final InputStream is) throws XmlException, IOException {
            return (CTTickMark)getTypeLoader().parse(is, CTTickMark.type, null);
        }
        
        public static CTTickMark parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTickMark)getTypeLoader().parse(is, CTTickMark.type, options);
        }
        
        public static CTTickMark parse(final Reader r) throws XmlException, IOException {
            return (CTTickMark)getTypeLoader().parse(r, CTTickMark.type, null);
        }
        
        public static CTTickMark parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTickMark)getTypeLoader().parse(r, CTTickMark.type, options);
        }
        
        public static CTTickMark parse(final XMLStreamReader sr) throws XmlException {
            return (CTTickMark)getTypeLoader().parse(sr, CTTickMark.type, null);
        }
        
        public static CTTickMark parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTickMark)getTypeLoader().parse(sr, CTTickMark.type, options);
        }
        
        public static CTTickMark parse(final Node node) throws XmlException {
            return (CTTickMark)getTypeLoader().parse(node, CTTickMark.type, null);
        }
        
        public static CTTickMark parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTickMark)getTypeLoader().parse(node, CTTickMark.type, options);
        }
        
        private Factory() {
        }
    }
}
