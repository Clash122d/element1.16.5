// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface CTPhoneticPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctphoneticpr898btype");
    
    long getFontId();
    
    STFontId xgetFontId();
    
    void setFontId(final long p0);
    
    void xsetFontId(final STFontId p0);
    
    STPhoneticType.Enum getType();
    
    STPhoneticType xgetType();
    
    boolean isSetType();
    
    void setType(final STPhoneticType.Enum p0);
    
    void xsetType(final STPhoneticType p0);
    
    void unsetType();
    
    STPhoneticAlignment.Enum getAlignment();
    
    STPhoneticAlignment xgetAlignment();
    
    boolean isSetAlignment();
    
    void setAlignment(final STPhoneticAlignment.Enum p0);
    
    void xsetAlignment(final STPhoneticAlignment p0);
    
    void unsetAlignment();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPhoneticPr newInstance() {
            return (CTPhoneticPr)getTypeLoader().newInstance(CTPhoneticPr.type, null);
        }
        
        public static CTPhoneticPr newInstance(final XmlOptions options) {
            return (CTPhoneticPr)getTypeLoader().newInstance(CTPhoneticPr.type, options);
        }
        
        public static CTPhoneticPr parse(final String xmlAsString) throws XmlException {
            return (CTPhoneticPr)getTypeLoader().parse(xmlAsString, CTPhoneticPr.type, null);
        }
        
        public static CTPhoneticPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPhoneticPr)getTypeLoader().parse(xmlAsString, CTPhoneticPr.type, options);
        }
        
        public static CTPhoneticPr parse(final File file) throws XmlException, IOException {
            return (CTPhoneticPr)getTypeLoader().parse(file, CTPhoneticPr.type, null);
        }
        
        public static CTPhoneticPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPhoneticPr)getTypeLoader().parse(file, CTPhoneticPr.type, options);
        }
        
        public static CTPhoneticPr parse(final URL u) throws XmlException, IOException {
            return (CTPhoneticPr)getTypeLoader().parse(u, CTPhoneticPr.type, null);
        }
        
        public static CTPhoneticPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPhoneticPr)getTypeLoader().parse(u, CTPhoneticPr.type, options);
        }
        
        public static CTPhoneticPr parse(final InputStream is) throws XmlException, IOException {
            return (CTPhoneticPr)getTypeLoader().parse(is, CTPhoneticPr.type, null);
        }
        
        public static CTPhoneticPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPhoneticPr)getTypeLoader().parse(is, CTPhoneticPr.type, options);
        }
        
        public static CTPhoneticPr parse(final Reader r) throws XmlException, IOException {
            return (CTPhoneticPr)getTypeLoader().parse(r, CTPhoneticPr.type, null);
        }
        
        public static CTPhoneticPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPhoneticPr)getTypeLoader().parse(r, CTPhoneticPr.type, options);
        }
        
        public static CTPhoneticPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTPhoneticPr)getTypeLoader().parse(sr, CTPhoneticPr.type, null);
        }
        
        public static CTPhoneticPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPhoneticPr)getTypeLoader().parse(sr, CTPhoneticPr.type, options);
        }
        
        public static CTPhoneticPr parse(final Node node) throws XmlException {
            return (CTPhoneticPr)getTypeLoader().parse(node, CTPhoneticPr.type, null);
        }
        
        public static CTPhoneticPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPhoneticPr)getTypeLoader().parse(node, CTPhoneticPr.type, options);
        }
        
        private Factory() {
        }
    }
}
