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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPerm extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctperm7878type");
    
    String getId();
    
    STString xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STString p0);
    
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
        
        public static CTPerm newInstance() {
            return (CTPerm)getTypeLoader().newInstance(CTPerm.type, null);
        }
        
        public static CTPerm newInstance(final XmlOptions options) {
            return (CTPerm)getTypeLoader().newInstance(CTPerm.type, options);
        }
        
        public static CTPerm parse(final String xmlAsString) throws XmlException {
            return (CTPerm)getTypeLoader().parse(xmlAsString, CTPerm.type, null);
        }
        
        public static CTPerm parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPerm)getTypeLoader().parse(xmlAsString, CTPerm.type, options);
        }
        
        public static CTPerm parse(final File file) throws XmlException, IOException {
            return (CTPerm)getTypeLoader().parse(file, CTPerm.type, null);
        }
        
        public static CTPerm parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPerm)getTypeLoader().parse(file, CTPerm.type, options);
        }
        
        public static CTPerm parse(final URL u) throws XmlException, IOException {
            return (CTPerm)getTypeLoader().parse(u, CTPerm.type, null);
        }
        
        public static CTPerm parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPerm)getTypeLoader().parse(u, CTPerm.type, options);
        }
        
        public static CTPerm parse(final InputStream is) throws XmlException, IOException {
            return (CTPerm)getTypeLoader().parse(is, CTPerm.type, null);
        }
        
        public static CTPerm parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPerm)getTypeLoader().parse(is, CTPerm.type, options);
        }
        
        public static CTPerm parse(final Reader r) throws XmlException, IOException {
            return (CTPerm)getTypeLoader().parse(r, CTPerm.type, null);
        }
        
        public static CTPerm parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPerm)getTypeLoader().parse(r, CTPerm.type, options);
        }
        
        public static CTPerm parse(final XMLStreamReader sr) throws XmlException {
            return (CTPerm)getTypeLoader().parse(sr, CTPerm.type, null);
        }
        
        public static CTPerm parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPerm)getTypeLoader().parse(sr, CTPerm.type, options);
        }
        
        public static CTPerm parse(final Node node) throws XmlException {
            return (CTPerm)getTypeLoader().parse(node, CTPerm.type, null);
        }
        
        public static CTPerm parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPerm)getTypeLoader().parse(node, CTPerm.type, options);
        }
        
        private Factory() {
        }
    }
}
