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

public interface CTMarkupRange extends CTMarkup
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctmarkuprangeba3dtype");
    
    STDisplacedByCustomXml.Enum getDisplacedByCustomXml();
    
    STDisplacedByCustomXml xgetDisplacedByCustomXml();
    
    boolean isSetDisplacedByCustomXml();
    
    void setDisplacedByCustomXml(final STDisplacedByCustomXml.Enum p0);
    
    void xsetDisplacedByCustomXml(final STDisplacedByCustomXml p0);
    
    void unsetDisplacedByCustomXml();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTMarkupRange newInstance() {
            return (CTMarkupRange)getTypeLoader().newInstance(CTMarkupRange.type, null);
        }
        
        public static CTMarkupRange newInstance(final XmlOptions options) {
            return (CTMarkupRange)getTypeLoader().newInstance(CTMarkupRange.type, options);
        }
        
        public static CTMarkupRange parse(final String xmlAsString) throws XmlException {
            return (CTMarkupRange)getTypeLoader().parse(xmlAsString, CTMarkupRange.type, null);
        }
        
        public static CTMarkupRange parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTMarkupRange)getTypeLoader().parse(xmlAsString, CTMarkupRange.type, options);
        }
        
        public static CTMarkupRange parse(final File file) throws XmlException, IOException {
            return (CTMarkupRange)getTypeLoader().parse(file, CTMarkupRange.type, null);
        }
        
        public static CTMarkupRange parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkupRange)getTypeLoader().parse(file, CTMarkupRange.type, options);
        }
        
        public static CTMarkupRange parse(final URL u) throws XmlException, IOException {
            return (CTMarkupRange)getTypeLoader().parse(u, CTMarkupRange.type, null);
        }
        
        public static CTMarkupRange parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkupRange)getTypeLoader().parse(u, CTMarkupRange.type, options);
        }
        
        public static CTMarkupRange parse(final InputStream is) throws XmlException, IOException {
            return (CTMarkupRange)getTypeLoader().parse(is, CTMarkupRange.type, null);
        }
        
        public static CTMarkupRange parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkupRange)getTypeLoader().parse(is, CTMarkupRange.type, options);
        }
        
        public static CTMarkupRange parse(final Reader r) throws XmlException, IOException {
            return (CTMarkupRange)getTypeLoader().parse(r, CTMarkupRange.type, null);
        }
        
        public static CTMarkupRange parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkupRange)getTypeLoader().parse(r, CTMarkupRange.type, options);
        }
        
        public static CTMarkupRange parse(final XMLStreamReader sr) throws XmlException {
            return (CTMarkupRange)getTypeLoader().parse(sr, CTMarkupRange.type, null);
        }
        
        public static CTMarkupRange parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTMarkupRange)getTypeLoader().parse(sr, CTMarkupRange.type, options);
        }
        
        public static CTMarkupRange parse(final Node node) throws XmlException {
            return (CTMarkupRange)getTypeLoader().parse(node, CTMarkupRange.type, null);
        }
        
        public static CTMarkupRange parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTMarkupRange)getTypeLoader().parse(node, CTMarkupRange.type, options);
        }
        
        private Factory() {
        }
    }
}
