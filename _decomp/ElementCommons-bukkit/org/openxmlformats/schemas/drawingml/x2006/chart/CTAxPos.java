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

public interface CTAxPos extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctaxposff69type");
    
    STAxPos.Enum getVal();
    
    STAxPos xgetVal();
    
    void setVal(final STAxPos.Enum p0);
    
    void xsetVal(final STAxPos p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTAxPos newInstance() {
            return (CTAxPos)getTypeLoader().newInstance(CTAxPos.type, null);
        }
        
        public static CTAxPos newInstance(final XmlOptions options) {
            return (CTAxPos)getTypeLoader().newInstance(CTAxPos.type, options);
        }
        
        public static CTAxPos parse(final String xmlAsString) throws XmlException {
            return (CTAxPos)getTypeLoader().parse(xmlAsString, CTAxPos.type, null);
        }
        
        public static CTAxPos parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTAxPos)getTypeLoader().parse(xmlAsString, CTAxPos.type, options);
        }
        
        public static CTAxPos parse(final File file) throws XmlException, IOException {
            return (CTAxPos)getTypeLoader().parse(file, CTAxPos.type, null);
        }
        
        public static CTAxPos parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTAxPos)getTypeLoader().parse(file, CTAxPos.type, options);
        }
        
        public static CTAxPos parse(final URL u) throws XmlException, IOException {
            return (CTAxPos)getTypeLoader().parse(u, CTAxPos.type, null);
        }
        
        public static CTAxPos parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTAxPos)getTypeLoader().parse(u, CTAxPos.type, options);
        }
        
        public static CTAxPos parse(final InputStream is) throws XmlException, IOException {
            return (CTAxPos)getTypeLoader().parse(is, CTAxPos.type, null);
        }
        
        public static CTAxPos parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTAxPos)getTypeLoader().parse(is, CTAxPos.type, options);
        }
        
        public static CTAxPos parse(final Reader r) throws XmlException, IOException {
            return (CTAxPos)getTypeLoader().parse(r, CTAxPos.type, null);
        }
        
        public static CTAxPos parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTAxPos)getTypeLoader().parse(r, CTAxPos.type, options);
        }
        
        public static CTAxPos parse(final XMLStreamReader sr) throws XmlException {
            return (CTAxPos)getTypeLoader().parse(sr, CTAxPos.type, null);
        }
        
        public static CTAxPos parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTAxPos)getTypeLoader().parse(sr, CTAxPos.type, options);
        }
        
        public static CTAxPos parse(final Node node) throws XmlException {
            return (CTAxPos)getTypeLoader().parse(node, CTAxPos.type, null);
        }
        
        public static CTAxPos parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTAxPos)getTypeLoader().parse(node, CTAxPos.type, options);
        }
        
        private Factory() {
        }
    }
}
