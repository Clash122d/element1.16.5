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

public interface CTErrValType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cterrvaltyped0e6type");
    
    STErrValType.Enum getVal();
    
    STErrValType xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STErrValType.Enum p0);
    
    void xsetVal(final STErrValType p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTErrValType newInstance() {
            return (CTErrValType)getTypeLoader().newInstance(CTErrValType.type, null);
        }
        
        public static CTErrValType newInstance(final XmlOptions options) {
            return (CTErrValType)getTypeLoader().newInstance(CTErrValType.type, options);
        }
        
        public static CTErrValType parse(final String xmlAsString) throws XmlException {
            return (CTErrValType)getTypeLoader().parse(xmlAsString, CTErrValType.type, null);
        }
        
        public static CTErrValType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTErrValType)getTypeLoader().parse(xmlAsString, CTErrValType.type, options);
        }
        
        public static CTErrValType parse(final File file) throws XmlException, IOException {
            return (CTErrValType)getTypeLoader().parse(file, CTErrValType.type, null);
        }
        
        public static CTErrValType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTErrValType)getTypeLoader().parse(file, CTErrValType.type, options);
        }
        
        public static CTErrValType parse(final URL u) throws XmlException, IOException {
            return (CTErrValType)getTypeLoader().parse(u, CTErrValType.type, null);
        }
        
        public static CTErrValType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTErrValType)getTypeLoader().parse(u, CTErrValType.type, options);
        }
        
        public static CTErrValType parse(final InputStream is) throws XmlException, IOException {
            return (CTErrValType)getTypeLoader().parse(is, CTErrValType.type, null);
        }
        
        public static CTErrValType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTErrValType)getTypeLoader().parse(is, CTErrValType.type, options);
        }
        
        public static CTErrValType parse(final Reader r) throws XmlException, IOException {
            return (CTErrValType)getTypeLoader().parse(r, CTErrValType.type, null);
        }
        
        public static CTErrValType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTErrValType)getTypeLoader().parse(r, CTErrValType.type, options);
        }
        
        public static CTErrValType parse(final XMLStreamReader sr) throws XmlException {
            return (CTErrValType)getTypeLoader().parse(sr, CTErrValType.type, null);
        }
        
        public static CTErrValType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTErrValType)getTypeLoader().parse(sr, CTErrValType.type, options);
        }
        
        public static CTErrValType parse(final Node node) throws XmlException {
            return (CTErrValType)getTypeLoader().parse(node, CTErrValType.type, null);
        }
        
        public static CTErrValType parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTErrValType)getTypeLoader().parse(node, CTErrValType.type, options);
        }
        
        private Factory() {
        }
    }
}
