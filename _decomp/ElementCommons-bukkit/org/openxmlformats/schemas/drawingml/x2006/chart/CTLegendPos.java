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

public interface CTLegendPos extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlegendpos053ftype");
    
    STLegendPos.Enum getVal();
    
    STLegendPos xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STLegendPos.Enum p0);
    
    void xsetVal(final STLegendPos p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLegendPos newInstance() {
            return (CTLegendPos)getTypeLoader().newInstance(CTLegendPos.type, null);
        }
        
        public static CTLegendPos newInstance(final XmlOptions options) {
            return (CTLegendPos)getTypeLoader().newInstance(CTLegendPos.type, options);
        }
        
        public static CTLegendPos parse(final String xmlAsString) throws XmlException {
            return (CTLegendPos)getTypeLoader().parse(xmlAsString, CTLegendPos.type, null);
        }
        
        public static CTLegendPos parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLegendPos)getTypeLoader().parse(xmlAsString, CTLegendPos.type, options);
        }
        
        public static CTLegendPos parse(final File file) throws XmlException, IOException {
            return (CTLegendPos)getTypeLoader().parse(file, CTLegendPos.type, null);
        }
        
        public static CTLegendPos parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLegendPos)getTypeLoader().parse(file, CTLegendPos.type, options);
        }
        
        public static CTLegendPos parse(final URL u) throws XmlException, IOException {
            return (CTLegendPos)getTypeLoader().parse(u, CTLegendPos.type, null);
        }
        
        public static CTLegendPos parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLegendPos)getTypeLoader().parse(u, CTLegendPos.type, options);
        }
        
        public static CTLegendPos parse(final InputStream is) throws XmlException, IOException {
            return (CTLegendPos)getTypeLoader().parse(is, CTLegendPos.type, null);
        }
        
        public static CTLegendPos parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLegendPos)getTypeLoader().parse(is, CTLegendPos.type, options);
        }
        
        public static CTLegendPos parse(final Reader r) throws XmlException, IOException {
            return (CTLegendPos)getTypeLoader().parse(r, CTLegendPos.type, null);
        }
        
        public static CTLegendPos parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLegendPos)getTypeLoader().parse(r, CTLegendPos.type, options);
        }
        
        public static CTLegendPos parse(final XMLStreamReader sr) throws XmlException {
            return (CTLegendPos)getTypeLoader().parse(sr, CTLegendPos.type, null);
        }
        
        public static CTLegendPos parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLegendPos)getTypeLoader().parse(sr, CTLegendPos.type, options);
        }
        
        public static CTLegendPos parse(final Node node) throws XmlException {
            return (CTLegendPos)getTypeLoader().parse(node, CTLegendPos.type, null);
        }
        
        public static CTLegendPos parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLegendPos)getTypeLoader().parse(node, CTLegendPos.type, options);
        }
        
        private Factory() {
        }
    }
}
