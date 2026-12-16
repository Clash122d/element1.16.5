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

public interface CTOverlap extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctoverlapfd3ftype");
    
    Object getVal();
    
    STOverlap xgetVal();
    
    boolean isSetVal();
    
    void setVal(final Object p0);
    
    void xsetVal(final STOverlap p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTOverlap newInstance() {
            return (CTOverlap)getTypeLoader().newInstance(CTOverlap.type, null);
        }
        
        public static CTOverlap newInstance(final XmlOptions options) {
            return (CTOverlap)getTypeLoader().newInstance(CTOverlap.type, options);
        }
        
        public static CTOverlap parse(final String xmlAsString) throws XmlException {
            return (CTOverlap)getTypeLoader().parse(xmlAsString, CTOverlap.type, null);
        }
        
        public static CTOverlap parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTOverlap)getTypeLoader().parse(xmlAsString, CTOverlap.type, options);
        }
        
        public static CTOverlap parse(final File file) throws XmlException, IOException {
            return (CTOverlap)getTypeLoader().parse(file, CTOverlap.type, null);
        }
        
        public static CTOverlap parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTOverlap)getTypeLoader().parse(file, CTOverlap.type, options);
        }
        
        public static CTOverlap parse(final URL u) throws XmlException, IOException {
            return (CTOverlap)getTypeLoader().parse(u, CTOverlap.type, null);
        }
        
        public static CTOverlap parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTOverlap)getTypeLoader().parse(u, CTOverlap.type, options);
        }
        
        public static CTOverlap parse(final InputStream is) throws XmlException, IOException {
            return (CTOverlap)getTypeLoader().parse(is, CTOverlap.type, null);
        }
        
        public static CTOverlap parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTOverlap)getTypeLoader().parse(is, CTOverlap.type, options);
        }
        
        public static CTOverlap parse(final Reader r) throws XmlException, IOException {
            return (CTOverlap)getTypeLoader().parse(r, CTOverlap.type, null);
        }
        
        public static CTOverlap parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTOverlap)getTypeLoader().parse(r, CTOverlap.type, options);
        }
        
        public static CTOverlap parse(final XMLStreamReader sr) throws XmlException {
            return (CTOverlap)getTypeLoader().parse(sr, CTOverlap.type, null);
        }
        
        public static CTOverlap parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTOverlap)getTypeLoader().parse(sr, CTOverlap.type, options);
        }
        
        public static CTOverlap parse(final Node node) throws XmlException {
            return (CTOverlap)getTypeLoader().parse(node, CTOverlap.type, null);
        }
        
        public static CTOverlap parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTOverlap)getTypeLoader().parse(node, CTOverlap.type, options);
        }
        
        private Factory() {
        }
    }
}
