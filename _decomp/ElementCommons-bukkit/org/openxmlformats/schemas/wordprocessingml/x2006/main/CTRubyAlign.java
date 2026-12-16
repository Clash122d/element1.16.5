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

public interface CTRubyAlign extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctrubyalign41e7type");
    
    STRubyAlign.Enum getVal();
    
    STRubyAlign xgetVal();
    
    void setVal(final STRubyAlign.Enum p0);
    
    void xsetVal(final STRubyAlign p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRubyAlign newInstance() {
            return (CTRubyAlign)getTypeLoader().newInstance(CTRubyAlign.type, null);
        }
        
        public static CTRubyAlign newInstance(final XmlOptions options) {
            return (CTRubyAlign)getTypeLoader().newInstance(CTRubyAlign.type, options);
        }
        
        public static CTRubyAlign parse(final String xmlAsString) throws XmlException {
            return (CTRubyAlign)getTypeLoader().parse(xmlAsString, CTRubyAlign.type, null);
        }
        
        public static CTRubyAlign parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRubyAlign)getTypeLoader().parse(xmlAsString, CTRubyAlign.type, options);
        }
        
        public static CTRubyAlign parse(final File file) throws XmlException, IOException {
            return (CTRubyAlign)getTypeLoader().parse(file, CTRubyAlign.type, null);
        }
        
        public static CTRubyAlign parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRubyAlign)getTypeLoader().parse(file, CTRubyAlign.type, options);
        }
        
        public static CTRubyAlign parse(final URL u) throws XmlException, IOException {
            return (CTRubyAlign)getTypeLoader().parse(u, CTRubyAlign.type, null);
        }
        
        public static CTRubyAlign parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRubyAlign)getTypeLoader().parse(u, CTRubyAlign.type, options);
        }
        
        public static CTRubyAlign parse(final InputStream is) throws XmlException, IOException {
            return (CTRubyAlign)getTypeLoader().parse(is, CTRubyAlign.type, null);
        }
        
        public static CTRubyAlign parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRubyAlign)getTypeLoader().parse(is, CTRubyAlign.type, options);
        }
        
        public static CTRubyAlign parse(final Reader r) throws XmlException, IOException {
            return (CTRubyAlign)getTypeLoader().parse(r, CTRubyAlign.type, null);
        }
        
        public static CTRubyAlign parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRubyAlign)getTypeLoader().parse(r, CTRubyAlign.type, options);
        }
        
        public static CTRubyAlign parse(final XMLStreamReader sr) throws XmlException {
            return (CTRubyAlign)getTypeLoader().parse(sr, CTRubyAlign.type, null);
        }
        
        public static CTRubyAlign parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRubyAlign)getTypeLoader().parse(sr, CTRubyAlign.type, options);
        }
        
        public static CTRubyAlign parse(final Node node) throws XmlException {
            return (CTRubyAlign)getTypeLoader().parse(node, CTRubyAlign.type, null);
        }
        
        public static CTRubyAlign parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRubyAlign)getTypeLoader().parse(node, CTRubyAlign.type, options);
        }
        
        private Factory() {
        }
    }
}
