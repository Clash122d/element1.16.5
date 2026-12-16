// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextFont;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTEmbeddedFontListEntry extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctembeddedfontlistentry48b4type");
    
    CTTextFont getFont();
    
    void setFont(final CTTextFont p0);
    
    CTTextFont addNewFont();
    
    CTEmbeddedFontDataId getRegular();
    
    boolean isSetRegular();
    
    void setRegular(final CTEmbeddedFontDataId p0);
    
    CTEmbeddedFontDataId addNewRegular();
    
    void unsetRegular();
    
    CTEmbeddedFontDataId getBold();
    
    boolean isSetBold();
    
    void setBold(final CTEmbeddedFontDataId p0);
    
    CTEmbeddedFontDataId addNewBold();
    
    void unsetBold();
    
    CTEmbeddedFontDataId getItalic();
    
    boolean isSetItalic();
    
    void setItalic(final CTEmbeddedFontDataId p0);
    
    CTEmbeddedFontDataId addNewItalic();
    
    void unsetItalic();
    
    CTEmbeddedFontDataId getBoldItalic();
    
    boolean isSetBoldItalic();
    
    void setBoldItalic(final CTEmbeddedFontDataId p0);
    
    CTEmbeddedFontDataId addNewBoldItalic();
    
    void unsetBoldItalic();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTEmbeddedFontListEntry newInstance() {
            return (CTEmbeddedFontListEntry)getTypeLoader().newInstance(CTEmbeddedFontListEntry.type, null);
        }
        
        public static CTEmbeddedFontListEntry newInstance(final XmlOptions options) {
            return (CTEmbeddedFontListEntry)getTypeLoader().newInstance(CTEmbeddedFontListEntry.type, options);
        }
        
        public static CTEmbeddedFontListEntry parse(final String xmlAsString) throws XmlException {
            return (CTEmbeddedFontListEntry)getTypeLoader().parse(xmlAsString, CTEmbeddedFontListEntry.type, null);
        }
        
        public static CTEmbeddedFontListEntry parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTEmbeddedFontListEntry)getTypeLoader().parse(xmlAsString, CTEmbeddedFontListEntry.type, options);
        }
        
        public static CTEmbeddedFontListEntry parse(final File file) throws XmlException, IOException {
            return (CTEmbeddedFontListEntry)getTypeLoader().parse(file, CTEmbeddedFontListEntry.type, null);
        }
        
        public static CTEmbeddedFontListEntry parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTEmbeddedFontListEntry)getTypeLoader().parse(file, CTEmbeddedFontListEntry.type, options);
        }
        
        public static CTEmbeddedFontListEntry parse(final URL u) throws XmlException, IOException {
            return (CTEmbeddedFontListEntry)getTypeLoader().parse(u, CTEmbeddedFontListEntry.type, null);
        }
        
        public static CTEmbeddedFontListEntry parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTEmbeddedFontListEntry)getTypeLoader().parse(u, CTEmbeddedFontListEntry.type, options);
        }
        
        public static CTEmbeddedFontListEntry parse(final InputStream is) throws XmlException, IOException {
            return (CTEmbeddedFontListEntry)getTypeLoader().parse(is, CTEmbeddedFontListEntry.type, null);
        }
        
        public static CTEmbeddedFontListEntry parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTEmbeddedFontListEntry)getTypeLoader().parse(is, CTEmbeddedFontListEntry.type, options);
        }
        
        public static CTEmbeddedFontListEntry parse(final Reader r) throws XmlException, IOException {
            return (CTEmbeddedFontListEntry)getTypeLoader().parse(r, CTEmbeddedFontListEntry.type, null);
        }
        
        public static CTEmbeddedFontListEntry parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTEmbeddedFontListEntry)getTypeLoader().parse(r, CTEmbeddedFontListEntry.type, options);
        }
        
        public static CTEmbeddedFontListEntry parse(final XMLStreamReader sr) throws XmlException {
            return (CTEmbeddedFontListEntry)getTypeLoader().parse(sr, CTEmbeddedFontListEntry.type, null);
        }
        
        public static CTEmbeddedFontListEntry parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTEmbeddedFontListEntry)getTypeLoader().parse(sr, CTEmbeddedFontListEntry.type, options);
        }
        
        public static CTEmbeddedFontListEntry parse(final Node node) throws XmlException {
            return (CTEmbeddedFontListEntry)getTypeLoader().parse(node, CTEmbeddedFontListEntry.type, null);
        }
        
        public static CTEmbeddedFontListEntry parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTEmbeddedFontListEntry)getTypeLoader().parse(node, CTEmbeddedFontListEntry.type, options);
        }
        
        private Factory() {
        }
    }
}
