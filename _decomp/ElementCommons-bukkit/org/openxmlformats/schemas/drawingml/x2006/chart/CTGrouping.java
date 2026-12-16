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

public interface CTGrouping extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgroupingdcd9type");
    
    STGrouping.Enum getVal();
    
    STGrouping xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STGrouping.Enum p0);
    
    void xsetVal(final STGrouping p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGrouping newInstance() {
            return (CTGrouping)getTypeLoader().newInstance(CTGrouping.type, null);
        }
        
        public static CTGrouping newInstance(final XmlOptions options) {
            return (CTGrouping)getTypeLoader().newInstance(CTGrouping.type, options);
        }
        
        public static CTGrouping parse(final String xmlAsString) throws XmlException {
            return (CTGrouping)getTypeLoader().parse(xmlAsString, CTGrouping.type, null);
        }
        
        public static CTGrouping parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGrouping)getTypeLoader().parse(xmlAsString, CTGrouping.type, options);
        }
        
        public static CTGrouping parse(final File file) throws XmlException, IOException {
            return (CTGrouping)getTypeLoader().parse(file, CTGrouping.type, null);
        }
        
        public static CTGrouping parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGrouping)getTypeLoader().parse(file, CTGrouping.type, options);
        }
        
        public static CTGrouping parse(final URL u) throws XmlException, IOException {
            return (CTGrouping)getTypeLoader().parse(u, CTGrouping.type, null);
        }
        
        public static CTGrouping parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGrouping)getTypeLoader().parse(u, CTGrouping.type, options);
        }
        
        public static CTGrouping parse(final InputStream is) throws XmlException, IOException {
            return (CTGrouping)getTypeLoader().parse(is, CTGrouping.type, null);
        }
        
        public static CTGrouping parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGrouping)getTypeLoader().parse(is, CTGrouping.type, options);
        }
        
        public static CTGrouping parse(final Reader r) throws XmlException, IOException {
            return (CTGrouping)getTypeLoader().parse(r, CTGrouping.type, null);
        }
        
        public static CTGrouping parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGrouping)getTypeLoader().parse(r, CTGrouping.type, options);
        }
        
        public static CTGrouping parse(final XMLStreamReader sr) throws XmlException {
            return (CTGrouping)getTypeLoader().parse(sr, CTGrouping.type, null);
        }
        
        public static CTGrouping parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGrouping)getTypeLoader().parse(sr, CTGrouping.type, options);
        }
        
        public static CTGrouping parse(final Node node) throws XmlException {
            return (CTGrouping)getTypeLoader().parse(node, CTGrouping.type, null);
        }
        
        public static CTGrouping parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGrouping)getTypeLoader().parse(node, CTGrouping.type, options);
        }
        
        private Factory() {
        }
    }
}
