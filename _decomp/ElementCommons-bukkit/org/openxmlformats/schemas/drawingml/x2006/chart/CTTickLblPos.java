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

public interface CTTickLblPos extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctticklblposff61type");
    
    STTickLblPos.Enum getVal();
    
    STTickLblPos xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STTickLblPos.Enum p0);
    
    void xsetVal(final STTickLblPos p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTickLblPos newInstance() {
            return (CTTickLblPos)getTypeLoader().newInstance(CTTickLblPos.type, null);
        }
        
        public static CTTickLblPos newInstance(final XmlOptions options) {
            return (CTTickLblPos)getTypeLoader().newInstance(CTTickLblPos.type, options);
        }
        
        public static CTTickLblPos parse(final String xmlAsString) throws XmlException {
            return (CTTickLblPos)getTypeLoader().parse(xmlAsString, CTTickLblPos.type, null);
        }
        
        public static CTTickLblPos parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTickLblPos)getTypeLoader().parse(xmlAsString, CTTickLblPos.type, options);
        }
        
        public static CTTickLblPos parse(final File file) throws XmlException, IOException {
            return (CTTickLblPos)getTypeLoader().parse(file, CTTickLblPos.type, null);
        }
        
        public static CTTickLblPos parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTickLblPos)getTypeLoader().parse(file, CTTickLblPos.type, options);
        }
        
        public static CTTickLblPos parse(final URL u) throws XmlException, IOException {
            return (CTTickLblPos)getTypeLoader().parse(u, CTTickLblPos.type, null);
        }
        
        public static CTTickLblPos parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTickLblPos)getTypeLoader().parse(u, CTTickLblPos.type, options);
        }
        
        public static CTTickLblPos parse(final InputStream is) throws XmlException, IOException {
            return (CTTickLblPos)getTypeLoader().parse(is, CTTickLblPos.type, null);
        }
        
        public static CTTickLblPos parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTickLblPos)getTypeLoader().parse(is, CTTickLblPos.type, options);
        }
        
        public static CTTickLblPos parse(final Reader r) throws XmlException, IOException {
            return (CTTickLblPos)getTypeLoader().parse(r, CTTickLblPos.type, null);
        }
        
        public static CTTickLblPos parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTickLblPos)getTypeLoader().parse(r, CTTickLblPos.type, options);
        }
        
        public static CTTickLblPos parse(final XMLStreamReader sr) throws XmlException {
            return (CTTickLblPos)getTypeLoader().parse(sr, CTTickLblPos.type, null);
        }
        
        public static CTTickLblPos parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTickLblPos)getTypeLoader().parse(sr, CTTickLblPos.type, options);
        }
        
        public static CTTickLblPos parse(final Node node) throws XmlException {
            return (CTTickLblPos)getTypeLoader().parse(node, CTTickLblPos.type, null);
        }
        
        public static CTTickLblPos parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTickLblPos)getTypeLoader().parse(node, CTTickLblPos.type, options);
        }
        
        private Factory() {
        }
    }
}
