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

public interface HdrDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("hdra530doctype");
    
    CTHdrFtr getHdr();
    
    void setHdr(final CTHdrFtr p0);
    
    CTHdrFtr addNewHdr();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static HdrDocument newInstance() {
            return (HdrDocument)getTypeLoader().newInstance(HdrDocument.type, null);
        }
        
        public static HdrDocument newInstance(final XmlOptions options) {
            return (HdrDocument)getTypeLoader().newInstance(HdrDocument.type, options);
        }
        
        public static HdrDocument parse(final String xmlAsString) throws XmlException {
            return (HdrDocument)getTypeLoader().parse(xmlAsString, HdrDocument.type, null);
        }
        
        public static HdrDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (HdrDocument)getTypeLoader().parse(xmlAsString, HdrDocument.type, options);
        }
        
        public static HdrDocument parse(final File file) throws XmlException, IOException {
            return (HdrDocument)getTypeLoader().parse(file, HdrDocument.type, null);
        }
        
        public static HdrDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (HdrDocument)getTypeLoader().parse(file, HdrDocument.type, options);
        }
        
        public static HdrDocument parse(final URL u) throws XmlException, IOException {
            return (HdrDocument)getTypeLoader().parse(u, HdrDocument.type, null);
        }
        
        public static HdrDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (HdrDocument)getTypeLoader().parse(u, HdrDocument.type, options);
        }
        
        public static HdrDocument parse(final InputStream is) throws XmlException, IOException {
            return (HdrDocument)getTypeLoader().parse(is, HdrDocument.type, null);
        }
        
        public static HdrDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (HdrDocument)getTypeLoader().parse(is, HdrDocument.type, options);
        }
        
        public static HdrDocument parse(final Reader r) throws XmlException, IOException {
            return (HdrDocument)getTypeLoader().parse(r, HdrDocument.type, null);
        }
        
        public static HdrDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (HdrDocument)getTypeLoader().parse(r, HdrDocument.type, options);
        }
        
        public static HdrDocument parse(final XMLStreamReader sr) throws XmlException {
            return (HdrDocument)getTypeLoader().parse(sr, HdrDocument.type, null);
        }
        
        public static HdrDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (HdrDocument)getTypeLoader().parse(sr, HdrDocument.type, options);
        }
        
        public static HdrDocument parse(final Node node) throws XmlException {
            return (HdrDocument)getTypeLoader().parse(node, HdrDocument.type, null);
        }
        
        public static HdrDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (HdrDocument)getTypeLoader().parse(node, HdrDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
