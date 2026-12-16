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

public interface CTRuby extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctruby9dcetype");
    
    CTRubyPr getRubyPr();
    
    void setRubyPr(final CTRubyPr p0);
    
    CTRubyPr addNewRubyPr();
    
    CTRubyContent getRt();
    
    void setRt(final CTRubyContent p0);
    
    CTRubyContent addNewRt();
    
    CTRubyContent getRubyBase();
    
    void setRubyBase(final CTRubyContent p0);
    
    CTRubyContent addNewRubyBase();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRuby newInstance() {
            return (CTRuby)getTypeLoader().newInstance(CTRuby.type, null);
        }
        
        public static CTRuby newInstance(final XmlOptions options) {
            return (CTRuby)getTypeLoader().newInstance(CTRuby.type, options);
        }
        
        public static CTRuby parse(final String xmlAsString) throws XmlException {
            return (CTRuby)getTypeLoader().parse(xmlAsString, CTRuby.type, null);
        }
        
        public static CTRuby parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRuby)getTypeLoader().parse(xmlAsString, CTRuby.type, options);
        }
        
        public static CTRuby parse(final File file) throws XmlException, IOException {
            return (CTRuby)getTypeLoader().parse(file, CTRuby.type, null);
        }
        
        public static CTRuby parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRuby)getTypeLoader().parse(file, CTRuby.type, options);
        }
        
        public static CTRuby parse(final URL u) throws XmlException, IOException {
            return (CTRuby)getTypeLoader().parse(u, CTRuby.type, null);
        }
        
        public static CTRuby parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRuby)getTypeLoader().parse(u, CTRuby.type, options);
        }
        
        public static CTRuby parse(final InputStream is) throws XmlException, IOException {
            return (CTRuby)getTypeLoader().parse(is, CTRuby.type, null);
        }
        
        public static CTRuby parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRuby)getTypeLoader().parse(is, CTRuby.type, options);
        }
        
        public static CTRuby parse(final Reader r) throws XmlException, IOException {
            return (CTRuby)getTypeLoader().parse(r, CTRuby.type, null);
        }
        
        public static CTRuby parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRuby)getTypeLoader().parse(r, CTRuby.type, options);
        }
        
        public static CTRuby parse(final XMLStreamReader sr) throws XmlException {
            return (CTRuby)getTypeLoader().parse(sr, CTRuby.type, null);
        }
        
        public static CTRuby parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRuby)getTypeLoader().parse(sr, CTRuby.type, options);
        }
        
        public static CTRuby parse(final Node node) throws XmlException {
            return (CTRuby)getTypeLoader().parse(node, CTRuby.type, null);
        }
        
        public static CTRuby parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRuby)getTypeLoader().parse(node, CTRuby.type, options);
        }
        
        private Factory() {
        }
    }
}
