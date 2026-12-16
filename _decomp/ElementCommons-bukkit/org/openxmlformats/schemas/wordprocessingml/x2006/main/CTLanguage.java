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

public interface CTLanguage extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlanguage7b90type");
    
    String getVal();
    
    STLang xgetVal();
    
    boolean isSetVal();
    
    void setVal(final String p0);
    
    void xsetVal(final STLang p0);
    
    void unsetVal();
    
    String getEastAsia();
    
    STLang xgetEastAsia();
    
    boolean isSetEastAsia();
    
    void setEastAsia(final String p0);
    
    void xsetEastAsia(final STLang p0);
    
    void unsetEastAsia();
    
    String getBidi();
    
    STLang xgetBidi();
    
    boolean isSetBidi();
    
    void setBidi(final String p0);
    
    void xsetBidi(final STLang p0);
    
    void unsetBidi();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLanguage newInstance() {
            return (CTLanguage)getTypeLoader().newInstance(CTLanguage.type, null);
        }
        
        public static CTLanguage newInstance(final XmlOptions options) {
            return (CTLanguage)getTypeLoader().newInstance(CTLanguage.type, options);
        }
        
        public static CTLanguage parse(final String xmlAsString) throws XmlException {
            return (CTLanguage)getTypeLoader().parse(xmlAsString, CTLanguage.type, null);
        }
        
        public static CTLanguage parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLanguage)getTypeLoader().parse(xmlAsString, CTLanguage.type, options);
        }
        
        public static CTLanguage parse(final File file) throws XmlException, IOException {
            return (CTLanguage)getTypeLoader().parse(file, CTLanguage.type, null);
        }
        
        public static CTLanguage parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLanguage)getTypeLoader().parse(file, CTLanguage.type, options);
        }
        
        public static CTLanguage parse(final URL u) throws XmlException, IOException {
            return (CTLanguage)getTypeLoader().parse(u, CTLanguage.type, null);
        }
        
        public static CTLanguage parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLanguage)getTypeLoader().parse(u, CTLanguage.type, options);
        }
        
        public static CTLanguage parse(final InputStream is) throws XmlException, IOException {
            return (CTLanguage)getTypeLoader().parse(is, CTLanguage.type, null);
        }
        
        public static CTLanguage parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLanguage)getTypeLoader().parse(is, CTLanguage.type, options);
        }
        
        public static CTLanguage parse(final Reader r) throws XmlException, IOException {
            return (CTLanguage)getTypeLoader().parse(r, CTLanguage.type, null);
        }
        
        public static CTLanguage parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLanguage)getTypeLoader().parse(r, CTLanguage.type, options);
        }
        
        public static CTLanguage parse(final XMLStreamReader sr) throws XmlException {
            return (CTLanguage)getTypeLoader().parse(sr, CTLanguage.type, null);
        }
        
        public static CTLanguage parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLanguage)getTypeLoader().parse(sr, CTLanguage.type, options);
        }
        
        public static CTLanguage parse(final Node node) throws XmlException {
            return (CTLanguage)getTypeLoader().parse(node, CTLanguage.type, null);
        }
        
        public static CTLanguage parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLanguage)getTypeLoader().parse(node, CTLanguage.type, options);
        }
        
        private Factory() {
        }
    }
}
