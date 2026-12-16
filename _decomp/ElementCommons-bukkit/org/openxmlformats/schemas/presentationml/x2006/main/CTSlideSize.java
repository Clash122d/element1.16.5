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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSlideSize extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctslidesizeb0fdtype");
    
    int getCx();
    
    STSlideSizeCoordinate xgetCx();
    
    void setCx(final int p0);
    
    void xsetCx(final STSlideSizeCoordinate p0);
    
    int getCy();
    
    STSlideSizeCoordinate xgetCy();
    
    void setCy(final int p0);
    
    void xsetCy(final STSlideSizeCoordinate p0);
    
    STSlideSizeType.Enum getType();
    
    STSlideSizeType xgetType();
    
    boolean isSetType();
    
    void setType(final STSlideSizeType.Enum p0);
    
    void xsetType(final STSlideSizeType p0);
    
    void unsetType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSlideSize newInstance() {
            return (CTSlideSize)getTypeLoader().newInstance(CTSlideSize.type, null);
        }
        
        public static CTSlideSize newInstance(final XmlOptions options) {
            return (CTSlideSize)getTypeLoader().newInstance(CTSlideSize.type, options);
        }
        
        public static CTSlideSize parse(final String xmlAsString) throws XmlException {
            return (CTSlideSize)getTypeLoader().parse(xmlAsString, CTSlideSize.type, null);
        }
        
        public static CTSlideSize parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSlideSize)getTypeLoader().parse(xmlAsString, CTSlideSize.type, options);
        }
        
        public static CTSlideSize parse(final File file) throws XmlException, IOException {
            return (CTSlideSize)getTypeLoader().parse(file, CTSlideSize.type, null);
        }
        
        public static CTSlideSize parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideSize)getTypeLoader().parse(file, CTSlideSize.type, options);
        }
        
        public static CTSlideSize parse(final URL u) throws XmlException, IOException {
            return (CTSlideSize)getTypeLoader().parse(u, CTSlideSize.type, null);
        }
        
        public static CTSlideSize parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideSize)getTypeLoader().parse(u, CTSlideSize.type, options);
        }
        
        public static CTSlideSize parse(final InputStream is) throws XmlException, IOException {
            return (CTSlideSize)getTypeLoader().parse(is, CTSlideSize.type, null);
        }
        
        public static CTSlideSize parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideSize)getTypeLoader().parse(is, CTSlideSize.type, options);
        }
        
        public static CTSlideSize parse(final Reader r) throws XmlException, IOException {
            return (CTSlideSize)getTypeLoader().parse(r, CTSlideSize.type, null);
        }
        
        public static CTSlideSize parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideSize)getTypeLoader().parse(r, CTSlideSize.type, options);
        }
        
        public static CTSlideSize parse(final XMLStreamReader sr) throws XmlException {
            return (CTSlideSize)getTypeLoader().parse(sr, CTSlideSize.type, null);
        }
        
        public static CTSlideSize parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSlideSize)getTypeLoader().parse(sr, CTSlideSize.type, options);
        }
        
        public static CTSlideSize parse(final Node node) throws XmlException {
            return (CTSlideSize)getTypeLoader().parse(node, CTSlideSize.type, null);
        }
        
        public static CTSlideSize parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSlideSize)getTypeLoader().parse(node, CTSlideSize.type, options);
        }
        
        private Factory() {
        }
    }
}
