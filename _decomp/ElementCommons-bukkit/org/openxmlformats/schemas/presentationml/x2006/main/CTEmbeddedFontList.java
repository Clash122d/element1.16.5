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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTEmbeddedFontList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctembeddedfontlist240etype");
    
    List<CTEmbeddedFontListEntry> getEmbeddedFontList();
    
    CTEmbeddedFontListEntry[] getEmbeddedFontArray();
    
    CTEmbeddedFontListEntry getEmbeddedFontArray(final int p0);
    
    int sizeOfEmbeddedFontArray();
    
    void setEmbeddedFontArray(final CTEmbeddedFontListEntry[] p0);
    
    void setEmbeddedFontArray(final int p0, final CTEmbeddedFontListEntry p1);
    
    CTEmbeddedFontListEntry insertNewEmbeddedFont(final int p0);
    
    CTEmbeddedFontListEntry addNewEmbeddedFont();
    
    void removeEmbeddedFont(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTEmbeddedFontList newInstance() {
            return (CTEmbeddedFontList)getTypeLoader().newInstance(CTEmbeddedFontList.type, null);
        }
        
        public static CTEmbeddedFontList newInstance(final XmlOptions options) {
            return (CTEmbeddedFontList)getTypeLoader().newInstance(CTEmbeddedFontList.type, options);
        }
        
        public static CTEmbeddedFontList parse(final String xmlAsString) throws XmlException {
            return (CTEmbeddedFontList)getTypeLoader().parse(xmlAsString, CTEmbeddedFontList.type, null);
        }
        
        public static CTEmbeddedFontList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTEmbeddedFontList)getTypeLoader().parse(xmlAsString, CTEmbeddedFontList.type, options);
        }
        
        public static CTEmbeddedFontList parse(final File file) throws XmlException, IOException {
            return (CTEmbeddedFontList)getTypeLoader().parse(file, CTEmbeddedFontList.type, null);
        }
        
        public static CTEmbeddedFontList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTEmbeddedFontList)getTypeLoader().parse(file, CTEmbeddedFontList.type, options);
        }
        
        public static CTEmbeddedFontList parse(final URL u) throws XmlException, IOException {
            return (CTEmbeddedFontList)getTypeLoader().parse(u, CTEmbeddedFontList.type, null);
        }
        
        public static CTEmbeddedFontList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTEmbeddedFontList)getTypeLoader().parse(u, CTEmbeddedFontList.type, options);
        }
        
        public static CTEmbeddedFontList parse(final InputStream is) throws XmlException, IOException {
            return (CTEmbeddedFontList)getTypeLoader().parse(is, CTEmbeddedFontList.type, null);
        }
        
        public static CTEmbeddedFontList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTEmbeddedFontList)getTypeLoader().parse(is, CTEmbeddedFontList.type, options);
        }
        
        public static CTEmbeddedFontList parse(final Reader r) throws XmlException, IOException {
            return (CTEmbeddedFontList)getTypeLoader().parse(r, CTEmbeddedFontList.type, null);
        }
        
        public static CTEmbeddedFontList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTEmbeddedFontList)getTypeLoader().parse(r, CTEmbeddedFontList.type, options);
        }
        
        public static CTEmbeddedFontList parse(final XMLStreamReader sr) throws XmlException {
            return (CTEmbeddedFontList)getTypeLoader().parse(sr, CTEmbeddedFontList.type, null);
        }
        
        public static CTEmbeddedFontList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTEmbeddedFontList)getTypeLoader().parse(sr, CTEmbeddedFontList.type, options);
        }
        
        public static CTEmbeddedFontList parse(final Node node) throws XmlException {
            return (CTEmbeddedFontList)getTypeLoader().parse(node, CTEmbeddedFontList.type, null);
        }
        
        public static CTEmbeddedFontList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTEmbeddedFontList)getTypeLoader().parse(node, CTEmbeddedFontList.type, options);
        }
        
        private Factory() {
        }
    }
}
