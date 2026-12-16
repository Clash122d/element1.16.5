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

public interface CTEmptyElement extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctemptyelement05catype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTEmptyElement newInstance() {
            return (CTEmptyElement)getTypeLoader().newInstance(CTEmptyElement.type, null);
        }
        
        public static CTEmptyElement newInstance(final XmlOptions options) {
            return (CTEmptyElement)getTypeLoader().newInstance(CTEmptyElement.type, options);
        }
        
        public static CTEmptyElement parse(final String xmlAsString) throws XmlException {
            return (CTEmptyElement)getTypeLoader().parse(xmlAsString, CTEmptyElement.type, null);
        }
        
        public static CTEmptyElement parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTEmptyElement)getTypeLoader().parse(xmlAsString, CTEmptyElement.type, options);
        }
        
        public static CTEmptyElement parse(final File file) throws XmlException, IOException {
            return (CTEmptyElement)getTypeLoader().parse(file, CTEmptyElement.type, null);
        }
        
        public static CTEmptyElement parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTEmptyElement)getTypeLoader().parse(file, CTEmptyElement.type, options);
        }
        
        public static CTEmptyElement parse(final URL u) throws XmlException, IOException {
            return (CTEmptyElement)getTypeLoader().parse(u, CTEmptyElement.type, null);
        }
        
        public static CTEmptyElement parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTEmptyElement)getTypeLoader().parse(u, CTEmptyElement.type, options);
        }
        
        public static CTEmptyElement parse(final InputStream is) throws XmlException, IOException {
            return (CTEmptyElement)getTypeLoader().parse(is, CTEmptyElement.type, null);
        }
        
        public static CTEmptyElement parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTEmptyElement)getTypeLoader().parse(is, CTEmptyElement.type, options);
        }
        
        public static CTEmptyElement parse(final Reader r) throws XmlException, IOException {
            return (CTEmptyElement)getTypeLoader().parse(r, CTEmptyElement.type, null);
        }
        
        public static CTEmptyElement parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTEmptyElement)getTypeLoader().parse(r, CTEmptyElement.type, options);
        }
        
        public static CTEmptyElement parse(final XMLStreamReader sr) throws XmlException {
            return (CTEmptyElement)getTypeLoader().parse(sr, CTEmptyElement.type, null);
        }
        
        public static CTEmptyElement parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTEmptyElement)getTypeLoader().parse(sr, CTEmptyElement.type, options);
        }
        
        public static CTEmptyElement parse(final Node node) throws XmlException {
            return (CTEmptyElement)getTypeLoader().parse(node, CTEmptyElement.type, null);
        }
        
        public static CTEmptyElement parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTEmptyElement)getTypeLoader().parse(node, CTEmptyElement.type, options);
        }
        
        private Factory() {
        }
    }
}
