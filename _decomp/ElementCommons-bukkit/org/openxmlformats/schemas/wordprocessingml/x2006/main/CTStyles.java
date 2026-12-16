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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTStyles extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctstyles8506type");
    
    CTDocDefaults getDocDefaults();
    
    boolean isSetDocDefaults();
    
    void setDocDefaults(final CTDocDefaults p0);
    
    CTDocDefaults addNewDocDefaults();
    
    void unsetDocDefaults();
    
    CTLatentStyles getLatentStyles();
    
    boolean isSetLatentStyles();
    
    void setLatentStyles(final CTLatentStyles p0);
    
    CTLatentStyles addNewLatentStyles();
    
    void unsetLatentStyles();
    
    List<CTStyle> getStyleList();
    
    CTStyle[] getStyleArray();
    
    CTStyle getStyleArray(final int p0);
    
    int sizeOfStyleArray();
    
    void setStyleArray(final CTStyle[] p0);
    
    void setStyleArray(final int p0, final CTStyle p1);
    
    CTStyle insertNewStyle(final int p0);
    
    CTStyle addNewStyle();
    
    void removeStyle(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTStyles newInstance() {
            return (CTStyles)getTypeLoader().newInstance(CTStyles.type, null);
        }
        
        public static CTStyles newInstance(final XmlOptions options) {
            return (CTStyles)getTypeLoader().newInstance(CTStyles.type, options);
        }
        
        public static CTStyles parse(final String xmlAsString) throws XmlException {
            return (CTStyles)getTypeLoader().parse(xmlAsString, CTStyles.type, null);
        }
        
        public static CTStyles parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTStyles)getTypeLoader().parse(xmlAsString, CTStyles.type, options);
        }
        
        public static CTStyles parse(final File file) throws XmlException, IOException {
            return (CTStyles)getTypeLoader().parse(file, CTStyles.type, null);
        }
        
        public static CTStyles parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTStyles)getTypeLoader().parse(file, CTStyles.type, options);
        }
        
        public static CTStyles parse(final URL u) throws XmlException, IOException {
            return (CTStyles)getTypeLoader().parse(u, CTStyles.type, null);
        }
        
        public static CTStyles parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTStyles)getTypeLoader().parse(u, CTStyles.type, options);
        }
        
        public static CTStyles parse(final InputStream is) throws XmlException, IOException {
            return (CTStyles)getTypeLoader().parse(is, CTStyles.type, null);
        }
        
        public static CTStyles parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTStyles)getTypeLoader().parse(is, CTStyles.type, options);
        }
        
        public static CTStyles parse(final Reader r) throws XmlException, IOException {
            return (CTStyles)getTypeLoader().parse(r, CTStyles.type, null);
        }
        
        public static CTStyles parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTStyles)getTypeLoader().parse(r, CTStyles.type, options);
        }
        
        public static CTStyles parse(final XMLStreamReader sr) throws XmlException {
            return (CTStyles)getTypeLoader().parse(sr, CTStyles.type, null);
        }
        
        public static CTStyles parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTStyles)getTypeLoader().parse(sr, CTStyles.type, options);
        }
        
        public static CTStyles parse(final Node node) throws XmlException {
            return (CTStyles)getTypeLoader().parse(node, CTStyles.type, null);
        }
        
        public static CTStyles parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTStyles)getTypeLoader().parse(node, CTStyles.type, options);
        }
        
        private Factory() {
        }
    }
}
