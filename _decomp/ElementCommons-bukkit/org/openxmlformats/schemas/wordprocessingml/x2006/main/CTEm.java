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

public interface CTEm extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctemdc80type");
    
    STEm.Enum getVal();
    
    STEm xgetVal();
    
    void setVal(final STEm.Enum p0);
    
    void xsetVal(final STEm p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTEm newInstance() {
            return (CTEm)getTypeLoader().newInstance(CTEm.type, null);
        }
        
        public static CTEm newInstance(final XmlOptions options) {
            return (CTEm)getTypeLoader().newInstance(CTEm.type, options);
        }
        
        public static CTEm parse(final String xmlAsString) throws XmlException {
            return (CTEm)getTypeLoader().parse(xmlAsString, CTEm.type, null);
        }
        
        public static CTEm parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTEm)getTypeLoader().parse(xmlAsString, CTEm.type, options);
        }
        
        public static CTEm parse(final File file) throws XmlException, IOException {
            return (CTEm)getTypeLoader().parse(file, CTEm.type, null);
        }
        
        public static CTEm parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTEm)getTypeLoader().parse(file, CTEm.type, options);
        }
        
        public static CTEm parse(final URL u) throws XmlException, IOException {
            return (CTEm)getTypeLoader().parse(u, CTEm.type, null);
        }
        
        public static CTEm parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTEm)getTypeLoader().parse(u, CTEm.type, options);
        }
        
        public static CTEm parse(final InputStream is) throws XmlException, IOException {
            return (CTEm)getTypeLoader().parse(is, CTEm.type, null);
        }
        
        public static CTEm parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTEm)getTypeLoader().parse(is, CTEm.type, options);
        }
        
        public static CTEm parse(final Reader r) throws XmlException, IOException {
            return (CTEm)getTypeLoader().parse(r, CTEm.type, null);
        }
        
        public static CTEm parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTEm)getTypeLoader().parse(r, CTEm.type, options);
        }
        
        public static CTEm parse(final XMLStreamReader sr) throws XmlException {
            return (CTEm)getTypeLoader().parse(sr, CTEm.type, null);
        }
        
        public static CTEm parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTEm)getTypeLoader().parse(sr, CTEm.type, options);
        }
        
        public static CTEm parse(final Node node) throws XmlException {
            return (CTEm)getTypeLoader().parse(node, CTEm.type, null);
        }
        
        public static CTEm parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTEm)getTypeLoader().parse(node, CTEm.type, options);
        }
        
        private Factory() {
        }
    }
}
