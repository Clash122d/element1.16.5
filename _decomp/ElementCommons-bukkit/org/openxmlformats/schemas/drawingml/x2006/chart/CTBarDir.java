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

public interface CTBarDir extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbardir5f42type");
    
    STBarDir.Enum getVal();
    
    STBarDir xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STBarDir.Enum p0);
    
    void xsetVal(final STBarDir p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBarDir newInstance() {
            return (CTBarDir)getTypeLoader().newInstance(CTBarDir.type, null);
        }
        
        public static CTBarDir newInstance(final XmlOptions options) {
            return (CTBarDir)getTypeLoader().newInstance(CTBarDir.type, options);
        }
        
        public static CTBarDir parse(final String xmlAsString) throws XmlException {
            return (CTBarDir)getTypeLoader().parse(xmlAsString, CTBarDir.type, null);
        }
        
        public static CTBarDir parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBarDir)getTypeLoader().parse(xmlAsString, CTBarDir.type, options);
        }
        
        public static CTBarDir parse(final File file) throws XmlException, IOException {
            return (CTBarDir)getTypeLoader().parse(file, CTBarDir.type, null);
        }
        
        public static CTBarDir parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBarDir)getTypeLoader().parse(file, CTBarDir.type, options);
        }
        
        public static CTBarDir parse(final URL u) throws XmlException, IOException {
            return (CTBarDir)getTypeLoader().parse(u, CTBarDir.type, null);
        }
        
        public static CTBarDir parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBarDir)getTypeLoader().parse(u, CTBarDir.type, options);
        }
        
        public static CTBarDir parse(final InputStream is) throws XmlException, IOException {
            return (CTBarDir)getTypeLoader().parse(is, CTBarDir.type, null);
        }
        
        public static CTBarDir parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBarDir)getTypeLoader().parse(is, CTBarDir.type, options);
        }
        
        public static CTBarDir parse(final Reader r) throws XmlException, IOException {
            return (CTBarDir)getTypeLoader().parse(r, CTBarDir.type, null);
        }
        
        public static CTBarDir parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBarDir)getTypeLoader().parse(r, CTBarDir.type, options);
        }
        
        public static CTBarDir parse(final XMLStreamReader sr) throws XmlException {
            return (CTBarDir)getTypeLoader().parse(sr, CTBarDir.type, null);
        }
        
        public static CTBarDir parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBarDir)getTypeLoader().parse(sr, CTBarDir.type, options);
        }
        
        public static CTBarDir parse(final Node node) throws XmlException {
            return (CTBarDir)getTypeLoader().parse(node, CTBarDir.type, null);
        }
        
        public static CTBarDir parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBarDir)getTypeLoader().parse(node, CTBarDir.type, options);
        }
        
        private Factory() {
        }
    }
}
