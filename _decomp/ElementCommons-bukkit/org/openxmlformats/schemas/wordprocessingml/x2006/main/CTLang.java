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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STLang;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTLang extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlangda3atype");
    
    String getVal();
    
    STLang xgetVal();
    
    void setVal(final String p0);
    
    void xsetVal(final STLang p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLang newInstance() {
            return (CTLang)getTypeLoader().newInstance(CTLang.type, null);
        }
        
        public static CTLang newInstance(final XmlOptions options) {
            return (CTLang)getTypeLoader().newInstance(CTLang.type, options);
        }
        
        public static CTLang parse(final String xmlAsString) throws XmlException {
            return (CTLang)getTypeLoader().parse(xmlAsString, CTLang.type, null);
        }
        
        public static CTLang parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLang)getTypeLoader().parse(xmlAsString, CTLang.type, options);
        }
        
        public static CTLang parse(final File file) throws XmlException, IOException {
            return (CTLang)getTypeLoader().parse(file, CTLang.type, null);
        }
        
        public static CTLang parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLang)getTypeLoader().parse(file, CTLang.type, options);
        }
        
        public static CTLang parse(final URL u) throws XmlException, IOException {
            return (CTLang)getTypeLoader().parse(u, CTLang.type, null);
        }
        
        public static CTLang parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLang)getTypeLoader().parse(u, CTLang.type, options);
        }
        
        public static CTLang parse(final InputStream is) throws XmlException, IOException {
            return (CTLang)getTypeLoader().parse(is, CTLang.type, null);
        }
        
        public static CTLang parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLang)getTypeLoader().parse(is, CTLang.type, options);
        }
        
        public static CTLang parse(final Reader r) throws XmlException, IOException {
            return (CTLang)getTypeLoader().parse(r, CTLang.type, null);
        }
        
        public static CTLang parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLang)getTypeLoader().parse(r, CTLang.type, options);
        }
        
        public static CTLang parse(final XMLStreamReader sr) throws XmlException {
            return (CTLang)getTypeLoader().parse(sr, CTLang.type, null);
        }
        
        public static CTLang parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLang)getTypeLoader().parse(sr, CTLang.type, options);
        }
        
        public static CTLang parse(final Node node) throws XmlException {
            return (CTLang)getTypeLoader().parse(node, CTLang.type, null);
        }
        
        public static CTLang parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLang)getTypeLoader().parse(node, CTLang.type, options);
        }
        
        private Factory() {
        }
    }
}
