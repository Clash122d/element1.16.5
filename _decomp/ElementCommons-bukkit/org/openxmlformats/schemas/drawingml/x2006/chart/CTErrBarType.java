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

public interface CTErrBarType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cterrbartypedcb4type");
    
    STErrBarType.Enum getVal();
    
    STErrBarType xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STErrBarType.Enum p0);
    
    void xsetVal(final STErrBarType p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTErrBarType newInstance() {
            return (CTErrBarType)getTypeLoader().newInstance(CTErrBarType.type, null);
        }
        
        public static CTErrBarType newInstance(final XmlOptions options) {
            return (CTErrBarType)getTypeLoader().newInstance(CTErrBarType.type, options);
        }
        
        public static CTErrBarType parse(final String xmlAsString) throws XmlException {
            return (CTErrBarType)getTypeLoader().parse(xmlAsString, CTErrBarType.type, null);
        }
        
        public static CTErrBarType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTErrBarType)getTypeLoader().parse(xmlAsString, CTErrBarType.type, options);
        }
        
        public static CTErrBarType parse(final File file) throws XmlException, IOException {
            return (CTErrBarType)getTypeLoader().parse(file, CTErrBarType.type, null);
        }
        
        public static CTErrBarType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTErrBarType)getTypeLoader().parse(file, CTErrBarType.type, options);
        }
        
        public static CTErrBarType parse(final URL u) throws XmlException, IOException {
            return (CTErrBarType)getTypeLoader().parse(u, CTErrBarType.type, null);
        }
        
        public static CTErrBarType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTErrBarType)getTypeLoader().parse(u, CTErrBarType.type, options);
        }
        
        public static CTErrBarType parse(final InputStream is) throws XmlException, IOException {
            return (CTErrBarType)getTypeLoader().parse(is, CTErrBarType.type, null);
        }
        
        public static CTErrBarType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTErrBarType)getTypeLoader().parse(is, CTErrBarType.type, options);
        }
        
        public static CTErrBarType parse(final Reader r) throws XmlException, IOException {
            return (CTErrBarType)getTypeLoader().parse(r, CTErrBarType.type, null);
        }
        
        public static CTErrBarType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTErrBarType)getTypeLoader().parse(r, CTErrBarType.type, options);
        }
        
        public static CTErrBarType parse(final XMLStreamReader sr) throws XmlException {
            return (CTErrBarType)getTypeLoader().parse(sr, CTErrBarType.type, null);
        }
        
        public static CTErrBarType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTErrBarType)getTypeLoader().parse(sr, CTErrBarType.type, options);
        }
        
        public static CTErrBarType parse(final Node node) throws XmlException {
            return (CTErrBarType)getTypeLoader().parse(node, CTErrBarType.type, null);
        }
        
        public static CTErrBarType parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTErrBarType)getTypeLoader().parse(node, CTErrBarType.type, options);
        }
        
        private Factory() {
        }
    }
}
