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

public interface CTDispBlanksAs extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdispblanksas3069type");
    
    STDispBlanksAs.Enum getVal();
    
    STDispBlanksAs xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STDispBlanksAs.Enum p0);
    
    void xsetVal(final STDispBlanksAs p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDispBlanksAs newInstance() {
            return (CTDispBlanksAs)getTypeLoader().newInstance(CTDispBlanksAs.type, null);
        }
        
        public static CTDispBlanksAs newInstance(final XmlOptions options) {
            return (CTDispBlanksAs)getTypeLoader().newInstance(CTDispBlanksAs.type, options);
        }
        
        public static CTDispBlanksAs parse(final String xmlAsString) throws XmlException {
            return (CTDispBlanksAs)getTypeLoader().parse(xmlAsString, CTDispBlanksAs.type, null);
        }
        
        public static CTDispBlanksAs parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDispBlanksAs)getTypeLoader().parse(xmlAsString, CTDispBlanksAs.type, options);
        }
        
        public static CTDispBlanksAs parse(final File file) throws XmlException, IOException {
            return (CTDispBlanksAs)getTypeLoader().parse(file, CTDispBlanksAs.type, null);
        }
        
        public static CTDispBlanksAs parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDispBlanksAs)getTypeLoader().parse(file, CTDispBlanksAs.type, options);
        }
        
        public static CTDispBlanksAs parse(final URL u) throws XmlException, IOException {
            return (CTDispBlanksAs)getTypeLoader().parse(u, CTDispBlanksAs.type, null);
        }
        
        public static CTDispBlanksAs parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDispBlanksAs)getTypeLoader().parse(u, CTDispBlanksAs.type, options);
        }
        
        public static CTDispBlanksAs parse(final InputStream is) throws XmlException, IOException {
            return (CTDispBlanksAs)getTypeLoader().parse(is, CTDispBlanksAs.type, null);
        }
        
        public static CTDispBlanksAs parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDispBlanksAs)getTypeLoader().parse(is, CTDispBlanksAs.type, options);
        }
        
        public static CTDispBlanksAs parse(final Reader r) throws XmlException, IOException {
            return (CTDispBlanksAs)getTypeLoader().parse(r, CTDispBlanksAs.type, null);
        }
        
        public static CTDispBlanksAs parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDispBlanksAs)getTypeLoader().parse(r, CTDispBlanksAs.type, options);
        }
        
        public static CTDispBlanksAs parse(final XMLStreamReader sr) throws XmlException {
            return (CTDispBlanksAs)getTypeLoader().parse(sr, CTDispBlanksAs.type, null);
        }
        
        public static CTDispBlanksAs parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDispBlanksAs)getTypeLoader().parse(sr, CTDispBlanksAs.type, options);
        }
        
        public static CTDispBlanksAs parse(final Node node) throws XmlException {
            return (CTDispBlanksAs)getTypeLoader().parse(node, CTDispBlanksAs.type, null);
        }
        
        public static CTDispBlanksAs parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDispBlanksAs)getTypeLoader().parse(node, CTDispBlanksAs.type, options);
        }
        
        private Factory() {
        }
    }
}
