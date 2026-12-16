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

public interface CTCrossBetween extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcrossbetweeneb14type");
    
    STCrossBetween.Enum getVal();
    
    STCrossBetween xgetVal();
    
    void setVal(final STCrossBetween.Enum p0);
    
    void xsetVal(final STCrossBetween p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCrossBetween newInstance() {
            return (CTCrossBetween)getTypeLoader().newInstance(CTCrossBetween.type, null);
        }
        
        public static CTCrossBetween newInstance(final XmlOptions options) {
            return (CTCrossBetween)getTypeLoader().newInstance(CTCrossBetween.type, options);
        }
        
        public static CTCrossBetween parse(final String xmlAsString) throws XmlException {
            return (CTCrossBetween)getTypeLoader().parse(xmlAsString, CTCrossBetween.type, null);
        }
        
        public static CTCrossBetween parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCrossBetween)getTypeLoader().parse(xmlAsString, CTCrossBetween.type, options);
        }
        
        public static CTCrossBetween parse(final File file) throws XmlException, IOException {
            return (CTCrossBetween)getTypeLoader().parse(file, CTCrossBetween.type, null);
        }
        
        public static CTCrossBetween parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCrossBetween)getTypeLoader().parse(file, CTCrossBetween.type, options);
        }
        
        public static CTCrossBetween parse(final URL u) throws XmlException, IOException {
            return (CTCrossBetween)getTypeLoader().parse(u, CTCrossBetween.type, null);
        }
        
        public static CTCrossBetween parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCrossBetween)getTypeLoader().parse(u, CTCrossBetween.type, options);
        }
        
        public static CTCrossBetween parse(final InputStream is) throws XmlException, IOException {
            return (CTCrossBetween)getTypeLoader().parse(is, CTCrossBetween.type, null);
        }
        
        public static CTCrossBetween parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCrossBetween)getTypeLoader().parse(is, CTCrossBetween.type, options);
        }
        
        public static CTCrossBetween parse(final Reader r) throws XmlException, IOException {
            return (CTCrossBetween)getTypeLoader().parse(r, CTCrossBetween.type, null);
        }
        
        public static CTCrossBetween parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCrossBetween)getTypeLoader().parse(r, CTCrossBetween.type, options);
        }
        
        public static CTCrossBetween parse(final XMLStreamReader sr) throws XmlException {
            return (CTCrossBetween)getTypeLoader().parse(sr, CTCrossBetween.type, null);
        }
        
        public static CTCrossBetween parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCrossBetween)getTypeLoader().parse(sr, CTCrossBetween.type, options);
        }
        
        public static CTCrossBetween parse(final Node node) throws XmlException {
            return (CTCrossBetween)getTypeLoader().parse(node, CTCrossBetween.type, null);
        }
        
        public static CTCrossBetween parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCrossBetween)getTypeLoader().parse(node, CTCrossBetween.type, options);
        }
        
        private Factory() {
        }
    }
}
