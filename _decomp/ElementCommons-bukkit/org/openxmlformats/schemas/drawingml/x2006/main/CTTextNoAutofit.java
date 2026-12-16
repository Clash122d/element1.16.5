// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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

public interface CTTextNoAutofit extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextnoautofit1045type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextNoAutofit newInstance() {
            return (CTTextNoAutofit)getTypeLoader().newInstance(CTTextNoAutofit.type, null);
        }
        
        public static CTTextNoAutofit newInstance(final XmlOptions options) {
            return (CTTextNoAutofit)getTypeLoader().newInstance(CTTextNoAutofit.type, options);
        }
        
        public static CTTextNoAutofit parse(final String xmlAsString) throws XmlException {
            return (CTTextNoAutofit)getTypeLoader().parse(xmlAsString, CTTextNoAutofit.type, null);
        }
        
        public static CTTextNoAutofit parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextNoAutofit)getTypeLoader().parse(xmlAsString, CTTextNoAutofit.type, options);
        }
        
        public static CTTextNoAutofit parse(final File file) throws XmlException, IOException {
            return (CTTextNoAutofit)getTypeLoader().parse(file, CTTextNoAutofit.type, null);
        }
        
        public static CTTextNoAutofit parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextNoAutofit)getTypeLoader().parse(file, CTTextNoAutofit.type, options);
        }
        
        public static CTTextNoAutofit parse(final URL u) throws XmlException, IOException {
            return (CTTextNoAutofit)getTypeLoader().parse(u, CTTextNoAutofit.type, null);
        }
        
        public static CTTextNoAutofit parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextNoAutofit)getTypeLoader().parse(u, CTTextNoAutofit.type, options);
        }
        
        public static CTTextNoAutofit parse(final InputStream is) throws XmlException, IOException {
            return (CTTextNoAutofit)getTypeLoader().parse(is, CTTextNoAutofit.type, null);
        }
        
        public static CTTextNoAutofit parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextNoAutofit)getTypeLoader().parse(is, CTTextNoAutofit.type, options);
        }
        
        public static CTTextNoAutofit parse(final Reader r) throws XmlException, IOException {
            return (CTTextNoAutofit)getTypeLoader().parse(r, CTTextNoAutofit.type, null);
        }
        
        public static CTTextNoAutofit parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextNoAutofit)getTypeLoader().parse(r, CTTextNoAutofit.type, options);
        }
        
        public static CTTextNoAutofit parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextNoAutofit)getTypeLoader().parse(sr, CTTextNoAutofit.type, null);
        }
        
        public static CTTextNoAutofit parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextNoAutofit)getTypeLoader().parse(sr, CTTextNoAutofit.type, options);
        }
        
        public static CTTextNoAutofit parse(final Node node) throws XmlException {
            return (CTTextNoAutofit)getTypeLoader().parse(node, CTTextNoAutofit.type, null);
        }
        
        public static CTTextNoAutofit parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextNoAutofit)getTypeLoader().parse(node, CTTextNoAutofit.type, options);
        }
        
        private Factory() {
        }
    }
}
