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

public interface CTHighlight extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cthighlight071etype");
    
    STHighlightColor.Enum getVal();
    
    STHighlightColor xgetVal();
    
    void setVal(final STHighlightColor.Enum p0);
    
    void xsetVal(final STHighlightColor p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTHighlight newInstance() {
            return (CTHighlight)getTypeLoader().newInstance(CTHighlight.type, null);
        }
        
        public static CTHighlight newInstance(final XmlOptions options) {
            return (CTHighlight)getTypeLoader().newInstance(CTHighlight.type, options);
        }
        
        public static CTHighlight parse(final String xmlAsString) throws XmlException {
            return (CTHighlight)getTypeLoader().parse(xmlAsString, CTHighlight.type, null);
        }
        
        public static CTHighlight parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTHighlight)getTypeLoader().parse(xmlAsString, CTHighlight.type, options);
        }
        
        public static CTHighlight parse(final File file) throws XmlException, IOException {
            return (CTHighlight)getTypeLoader().parse(file, CTHighlight.type, null);
        }
        
        public static CTHighlight parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTHighlight)getTypeLoader().parse(file, CTHighlight.type, options);
        }
        
        public static CTHighlight parse(final URL u) throws XmlException, IOException {
            return (CTHighlight)getTypeLoader().parse(u, CTHighlight.type, null);
        }
        
        public static CTHighlight parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTHighlight)getTypeLoader().parse(u, CTHighlight.type, options);
        }
        
        public static CTHighlight parse(final InputStream is) throws XmlException, IOException {
            return (CTHighlight)getTypeLoader().parse(is, CTHighlight.type, null);
        }
        
        public static CTHighlight parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTHighlight)getTypeLoader().parse(is, CTHighlight.type, options);
        }
        
        public static CTHighlight parse(final Reader r) throws XmlException, IOException {
            return (CTHighlight)getTypeLoader().parse(r, CTHighlight.type, null);
        }
        
        public static CTHighlight parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTHighlight)getTypeLoader().parse(r, CTHighlight.type, options);
        }
        
        public static CTHighlight parse(final XMLStreamReader sr) throws XmlException {
            return (CTHighlight)getTypeLoader().parse(sr, CTHighlight.type, null);
        }
        
        public static CTHighlight parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTHighlight)getTypeLoader().parse(sr, CTHighlight.type, options);
        }
        
        public static CTHighlight parse(final Node node) throws XmlException {
            return (CTHighlight)getTypeLoader().parse(node, CTHighlight.type, null);
        }
        
        public static CTHighlight parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTHighlight)getTypeLoader().parse(node, CTHighlight.type, options);
        }
        
        private Factory() {
        }
    }
}
