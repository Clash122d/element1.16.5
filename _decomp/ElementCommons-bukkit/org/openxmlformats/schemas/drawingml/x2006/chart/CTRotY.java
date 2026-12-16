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

public interface CTRotY extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctroty8f1atype");
    
    int getVal();
    
    STRotY xgetVal();
    
    boolean isSetVal();
    
    void setVal(final int p0);
    
    void xsetVal(final STRotY p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRotY newInstance() {
            return (CTRotY)getTypeLoader().newInstance(CTRotY.type, null);
        }
        
        public static CTRotY newInstance(final XmlOptions options) {
            return (CTRotY)getTypeLoader().newInstance(CTRotY.type, options);
        }
        
        public static CTRotY parse(final String xmlAsString) throws XmlException {
            return (CTRotY)getTypeLoader().parse(xmlAsString, CTRotY.type, null);
        }
        
        public static CTRotY parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRotY)getTypeLoader().parse(xmlAsString, CTRotY.type, options);
        }
        
        public static CTRotY parse(final File file) throws XmlException, IOException {
            return (CTRotY)getTypeLoader().parse(file, CTRotY.type, null);
        }
        
        public static CTRotY parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRotY)getTypeLoader().parse(file, CTRotY.type, options);
        }
        
        public static CTRotY parse(final URL u) throws XmlException, IOException {
            return (CTRotY)getTypeLoader().parse(u, CTRotY.type, null);
        }
        
        public static CTRotY parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRotY)getTypeLoader().parse(u, CTRotY.type, options);
        }
        
        public static CTRotY parse(final InputStream is) throws XmlException, IOException {
            return (CTRotY)getTypeLoader().parse(is, CTRotY.type, null);
        }
        
        public static CTRotY parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRotY)getTypeLoader().parse(is, CTRotY.type, options);
        }
        
        public static CTRotY parse(final Reader r) throws XmlException, IOException {
            return (CTRotY)getTypeLoader().parse(r, CTRotY.type, null);
        }
        
        public static CTRotY parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRotY)getTypeLoader().parse(r, CTRotY.type, options);
        }
        
        public static CTRotY parse(final XMLStreamReader sr) throws XmlException {
            return (CTRotY)getTypeLoader().parse(sr, CTRotY.type, null);
        }
        
        public static CTRotY parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRotY)getTypeLoader().parse(sr, CTRotY.type, options);
        }
        
        public static CTRotY parse(final Node node) throws XmlException {
            return (CTRotY)getTypeLoader().parse(node, CTRotY.type, null);
        }
        
        public static CTRotY parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRotY)getTypeLoader().parse(node, CTRotY.type, options);
        }
        
        private Factory() {
        }
    }
}
