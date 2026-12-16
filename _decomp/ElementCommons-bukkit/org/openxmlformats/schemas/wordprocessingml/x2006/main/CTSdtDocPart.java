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

public interface CTSdtDocPart extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsdtdocpartcea0type");
    
    CTString getDocPartGallery();
    
    boolean isSetDocPartGallery();
    
    void setDocPartGallery(final CTString p0);
    
    CTString addNewDocPartGallery();
    
    void unsetDocPartGallery();
    
    CTString getDocPartCategory();
    
    boolean isSetDocPartCategory();
    
    void setDocPartCategory(final CTString p0);
    
    CTString addNewDocPartCategory();
    
    void unsetDocPartCategory();
    
    CTOnOff getDocPartUnique();
    
    boolean isSetDocPartUnique();
    
    void setDocPartUnique(final CTOnOff p0);
    
    CTOnOff addNewDocPartUnique();
    
    void unsetDocPartUnique();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSdtDocPart newInstance() {
            return (CTSdtDocPart)getTypeLoader().newInstance(CTSdtDocPart.type, null);
        }
        
        public static CTSdtDocPart newInstance(final XmlOptions options) {
            return (CTSdtDocPart)getTypeLoader().newInstance(CTSdtDocPart.type, options);
        }
        
        public static CTSdtDocPart parse(final String xmlAsString) throws XmlException {
            return (CTSdtDocPart)getTypeLoader().parse(xmlAsString, CTSdtDocPart.type, null);
        }
        
        public static CTSdtDocPart parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSdtDocPart)getTypeLoader().parse(xmlAsString, CTSdtDocPart.type, options);
        }
        
        public static CTSdtDocPart parse(final File file) throws XmlException, IOException {
            return (CTSdtDocPart)getTypeLoader().parse(file, CTSdtDocPart.type, null);
        }
        
        public static CTSdtDocPart parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtDocPart)getTypeLoader().parse(file, CTSdtDocPart.type, options);
        }
        
        public static CTSdtDocPart parse(final URL u) throws XmlException, IOException {
            return (CTSdtDocPart)getTypeLoader().parse(u, CTSdtDocPart.type, null);
        }
        
        public static CTSdtDocPart parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtDocPart)getTypeLoader().parse(u, CTSdtDocPart.type, options);
        }
        
        public static CTSdtDocPart parse(final InputStream is) throws XmlException, IOException {
            return (CTSdtDocPart)getTypeLoader().parse(is, CTSdtDocPart.type, null);
        }
        
        public static CTSdtDocPart parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtDocPart)getTypeLoader().parse(is, CTSdtDocPart.type, options);
        }
        
        public static CTSdtDocPart parse(final Reader r) throws XmlException, IOException {
            return (CTSdtDocPart)getTypeLoader().parse(r, CTSdtDocPart.type, null);
        }
        
        public static CTSdtDocPart parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtDocPart)getTypeLoader().parse(r, CTSdtDocPart.type, options);
        }
        
        public static CTSdtDocPart parse(final XMLStreamReader sr) throws XmlException {
            return (CTSdtDocPart)getTypeLoader().parse(sr, CTSdtDocPart.type, null);
        }
        
        public static CTSdtDocPart parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSdtDocPart)getTypeLoader().parse(sr, CTSdtDocPart.type, options);
        }
        
        public static CTSdtDocPart parse(final Node node) throws XmlException {
            return (CTSdtDocPart)getTypeLoader().parse(node, CTSdtDocPart.type, null);
        }
        
        public static CTSdtDocPart parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSdtDocPart)getTypeLoader().parse(node, CTSdtDocPart.type, options);
        }
        
        private Factory() {
        }
    }
}
