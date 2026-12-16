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

public interface CTLogBase extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlogbase9191type");
    
    double getVal();
    
    STLogBase xgetVal();
    
    void setVal(final double p0);
    
    void xsetVal(final STLogBase p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLogBase newInstance() {
            return (CTLogBase)getTypeLoader().newInstance(CTLogBase.type, null);
        }
        
        public static CTLogBase newInstance(final XmlOptions options) {
            return (CTLogBase)getTypeLoader().newInstance(CTLogBase.type, options);
        }
        
        public static CTLogBase parse(final String xmlAsString) throws XmlException {
            return (CTLogBase)getTypeLoader().parse(xmlAsString, CTLogBase.type, null);
        }
        
        public static CTLogBase parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLogBase)getTypeLoader().parse(xmlAsString, CTLogBase.type, options);
        }
        
        public static CTLogBase parse(final File file) throws XmlException, IOException {
            return (CTLogBase)getTypeLoader().parse(file, CTLogBase.type, null);
        }
        
        public static CTLogBase parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLogBase)getTypeLoader().parse(file, CTLogBase.type, options);
        }
        
        public static CTLogBase parse(final URL u) throws XmlException, IOException {
            return (CTLogBase)getTypeLoader().parse(u, CTLogBase.type, null);
        }
        
        public static CTLogBase parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLogBase)getTypeLoader().parse(u, CTLogBase.type, options);
        }
        
        public static CTLogBase parse(final InputStream is) throws XmlException, IOException {
            return (CTLogBase)getTypeLoader().parse(is, CTLogBase.type, null);
        }
        
        public static CTLogBase parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLogBase)getTypeLoader().parse(is, CTLogBase.type, options);
        }
        
        public static CTLogBase parse(final Reader r) throws XmlException, IOException {
            return (CTLogBase)getTypeLoader().parse(r, CTLogBase.type, null);
        }
        
        public static CTLogBase parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLogBase)getTypeLoader().parse(r, CTLogBase.type, options);
        }
        
        public static CTLogBase parse(final XMLStreamReader sr) throws XmlException {
            return (CTLogBase)getTypeLoader().parse(sr, CTLogBase.type, null);
        }
        
        public static CTLogBase parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLogBase)getTypeLoader().parse(sr, CTLogBase.type, options);
        }
        
        public static CTLogBase parse(final Node node) throws XmlException {
            return (CTLogBase)getTypeLoader().parse(node, CTLogBase.type, null);
        }
        
        public static CTLogBase parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLogBase)getTypeLoader().parse(node, CTLogBase.type, options);
        }
        
        private Factory() {
        }
    }
}
