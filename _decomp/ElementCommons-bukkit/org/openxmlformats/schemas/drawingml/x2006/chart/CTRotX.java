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

public interface CTRotX extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctrotx3c3btype");
    
    byte getVal();
    
    STRotX xgetVal();
    
    boolean isSetVal();
    
    void setVal(final byte p0);
    
    void xsetVal(final STRotX p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRotX newInstance() {
            return (CTRotX)getTypeLoader().newInstance(CTRotX.type, null);
        }
        
        public static CTRotX newInstance(final XmlOptions options) {
            return (CTRotX)getTypeLoader().newInstance(CTRotX.type, options);
        }
        
        public static CTRotX parse(final String xmlAsString) throws XmlException {
            return (CTRotX)getTypeLoader().parse(xmlAsString, CTRotX.type, null);
        }
        
        public static CTRotX parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRotX)getTypeLoader().parse(xmlAsString, CTRotX.type, options);
        }
        
        public static CTRotX parse(final File file) throws XmlException, IOException {
            return (CTRotX)getTypeLoader().parse(file, CTRotX.type, null);
        }
        
        public static CTRotX parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRotX)getTypeLoader().parse(file, CTRotX.type, options);
        }
        
        public static CTRotX parse(final URL u) throws XmlException, IOException {
            return (CTRotX)getTypeLoader().parse(u, CTRotX.type, null);
        }
        
        public static CTRotX parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRotX)getTypeLoader().parse(u, CTRotX.type, options);
        }
        
        public static CTRotX parse(final InputStream is) throws XmlException, IOException {
            return (CTRotX)getTypeLoader().parse(is, CTRotX.type, null);
        }
        
        public static CTRotX parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRotX)getTypeLoader().parse(is, CTRotX.type, options);
        }
        
        public static CTRotX parse(final Reader r) throws XmlException, IOException {
            return (CTRotX)getTypeLoader().parse(r, CTRotX.type, null);
        }
        
        public static CTRotX parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRotX)getTypeLoader().parse(r, CTRotX.type, options);
        }
        
        public static CTRotX parse(final XMLStreamReader sr) throws XmlException {
            return (CTRotX)getTypeLoader().parse(sr, CTRotX.type, null);
        }
        
        public static CTRotX parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRotX)getTypeLoader().parse(sr, CTRotX.type, options);
        }
        
        public static CTRotX parse(final Node node) throws XmlException {
            return (CTRotX)getTypeLoader().parse(node, CTRotX.type, null);
        }
        
        public static CTRotX parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRotX)getTypeLoader().parse(node, CTRotX.type, options);
        }
        
        private Factory() {
        }
    }
}
