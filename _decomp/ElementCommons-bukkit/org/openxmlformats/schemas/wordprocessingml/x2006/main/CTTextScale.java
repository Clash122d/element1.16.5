// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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

public interface CTTextScale extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextscale3455type");
    
    Object getVal();
    
    STTextScale xgetVal();
    
    boolean isSetVal();
    
    void setVal(final Object p0);
    
    void xsetVal(final STTextScale p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextScale newInstance() {
            return (CTTextScale)getTypeLoader().newInstance(CTTextScale.type, null);
        }
        
        public static CTTextScale newInstance(final XmlOptions options) {
            return (CTTextScale)getTypeLoader().newInstance(CTTextScale.type, options);
        }
        
        public static CTTextScale parse(final String xmlAsString) throws XmlException {
            return (CTTextScale)getTypeLoader().parse(xmlAsString, CTTextScale.type, null);
        }
        
        public static CTTextScale parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextScale)getTypeLoader().parse(xmlAsString, CTTextScale.type, options);
        }
        
        public static CTTextScale parse(final File file) throws XmlException, IOException {
            return (CTTextScale)getTypeLoader().parse(file, CTTextScale.type, null);
        }
        
        public static CTTextScale parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextScale)getTypeLoader().parse(file, CTTextScale.type, options);
        }
        
        public static CTTextScale parse(final URL u) throws XmlException, IOException {
            return (CTTextScale)getTypeLoader().parse(u, CTTextScale.type, null);
        }
        
        public static CTTextScale parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextScale)getTypeLoader().parse(u, CTTextScale.type, options);
        }
        
        public static CTTextScale parse(final InputStream is) throws XmlException, IOException {
            return (CTTextScale)getTypeLoader().parse(is, CTTextScale.type, null);
        }
        
        public static CTTextScale parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextScale)getTypeLoader().parse(is, CTTextScale.type, options);
        }
        
        public static CTTextScale parse(final Reader r) throws XmlException, IOException {
            return (CTTextScale)getTypeLoader().parse(r, CTTextScale.type, null);
        }
        
        public static CTTextScale parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextScale)getTypeLoader().parse(r, CTTextScale.type, options);
        }
        
        public static CTTextScale parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextScale)getTypeLoader().parse(sr, CTTextScale.type, null);
        }
        
        public static CTTextScale parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextScale)getTypeLoader().parse(sr, CTTextScale.type, options);
        }
        
        public static CTTextScale parse(final Node node) throws XmlException {
            return (CTTextScale)getTypeLoader().parse(node, CTTextScale.type, null);
        }
        
        public static CTTextScale parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextScale)getTypeLoader().parse(node, CTTextScale.type, options);
        }
        
        private Factory() {
        }
    }
}
