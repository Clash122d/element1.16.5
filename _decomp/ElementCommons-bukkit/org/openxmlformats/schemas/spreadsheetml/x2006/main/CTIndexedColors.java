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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTIndexedColors extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctindexedcolorsa0a0type");
    
    List<CTRgbColor> getRgbColorList();
    
    CTRgbColor[] getRgbColorArray();
    
    CTRgbColor getRgbColorArray(final int p0);
    
    int sizeOfRgbColorArray();
    
    void setRgbColorArray(final CTRgbColor[] p0);
    
    void setRgbColorArray(final int p0, final CTRgbColor p1);
    
    CTRgbColor insertNewRgbColor(final int p0);
    
    CTRgbColor addNewRgbColor();
    
    void removeRgbColor(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTIndexedColors newInstance() {
            return (CTIndexedColors)getTypeLoader().newInstance(CTIndexedColors.type, null);
        }
        
        public static CTIndexedColors newInstance(final XmlOptions options) {
            return (CTIndexedColors)getTypeLoader().newInstance(CTIndexedColors.type, options);
        }
        
        public static CTIndexedColors parse(final String xmlAsString) throws XmlException {
            return (CTIndexedColors)getTypeLoader().parse(xmlAsString, CTIndexedColors.type, null);
        }
        
        public static CTIndexedColors parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTIndexedColors)getTypeLoader().parse(xmlAsString, CTIndexedColors.type, options);
        }
        
        public static CTIndexedColors parse(final File file) throws XmlException, IOException {
            return (CTIndexedColors)getTypeLoader().parse(file, CTIndexedColors.type, null);
        }
        
        public static CTIndexedColors parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTIndexedColors)getTypeLoader().parse(file, CTIndexedColors.type, options);
        }
        
        public static CTIndexedColors parse(final URL u) throws XmlException, IOException {
            return (CTIndexedColors)getTypeLoader().parse(u, CTIndexedColors.type, null);
        }
        
        public static CTIndexedColors parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTIndexedColors)getTypeLoader().parse(u, CTIndexedColors.type, options);
        }
        
        public static CTIndexedColors parse(final InputStream is) throws XmlException, IOException {
            return (CTIndexedColors)getTypeLoader().parse(is, CTIndexedColors.type, null);
        }
        
        public static CTIndexedColors parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTIndexedColors)getTypeLoader().parse(is, CTIndexedColors.type, options);
        }
        
        public static CTIndexedColors parse(final Reader r) throws XmlException, IOException {
            return (CTIndexedColors)getTypeLoader().parse(r, CTIndexedColors.type, null);
        }
        
        public static CTIndexedColors parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTIndexedColors)getTypeLoader().parse(r, CTIndexedColors.type, options);
        }
        
        public static CTIndexedColors parse(final XMLStreamReader sr) throws XmlException {
            return (CTIndexedColors)getTypeLoader().parse(sr, CTIndexedColors.type, null);
        }
        
        public static CTIndexedColors parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTIndexedColors)getTypeLoader().parse(sr, CTIndexedColors.type, options);
        }
        
        public static CTIndexedColors parse(final Node node) throws XmlException {
            return (CTIndexedColors)getTypeLoader().parse(node, CTIndexedColors.type, null);
        }
        
        public static CTIndexedColors parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTIndexedColors)getTypeLoader().parse(node, CTIndexedColors.type, options);
        }
        
        private Factory() {
        }
    }
}
