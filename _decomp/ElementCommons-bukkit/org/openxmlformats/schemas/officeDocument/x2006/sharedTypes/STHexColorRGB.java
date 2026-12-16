// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.sharedTypes;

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
import org.apache.xmlbeans.XmlHexBinary;

public interface STHexColorRGB extends XmlHexBinary
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sthexcolorrgb8115type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STHexColorRGB newValue(final Object obj) {
            return (STHexColorRGB)STHexColorRGB.type.newValue(obj);
        }
        
        public static STHexColorRGB newInstance() {
            return (STHexColorRGB)getTypeLoader().newInstance(STHexColorRGB.type, null);
        }
        
        public static STHexColorRGB newInstance(final XmlOptions options) {
            return (STHexColorRGB)getTypeLoader().newInstance(STHexColorRGB.type, options);
        }
        
        public static STHexColorRGB parse(final String xmlAsString) throws XmlException {
            return (STHexColorRGB)getTypeLoader().parse(xmlAsString, STHexColorRGB.type, null);
        }
        
        public static STHexColorRGB parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STHexColorRGB)getTypeLoader().parse(xmlAsString, STHexColorRGB.type, options);
        }
        
        public static STHexColorRGB parse(final File file) throws XmlException, IOException {
            return (STHexColorRGB)getTypeLoader().parse(file, STHexColorRGB.type, null);
        }
        
        public static STHexColorRGB parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STHexColorRGB)getTypeLoader().parse(file, STHexColorRGB.type, options);
        }
        
        public static STHexColorRGB parse(final URL u) throws XmlException, IOException {
            return (STHexColorRGB)getTypeLoader().parse(u, STHexColorRGB.type, null);
        }
        
        public static STHexColorRGB parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STHexColorRGB)getTypeLoader().parse(u, STHexColorRGB.type, options);
        }
        
        public static STHexColorRGB parse(final InputStream is) throws XmlException, IOException {
            return (STHexColorRGB)getTypeLoader().parse(is, STHexColorRGB.type, null);
        }
        
        public static STHexColorRGB parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STHexColorRGB)getTypeLoader().parse(is, STHexColorRGB.type, options);
        }
        
        public static STHexColorRGB parse(final Reader r) throws XmlException, IOException {
            return (STHexColorRGB)getTypeLoader().parse(r, STHexColorRGB.type, null);
        }
        
        public static STHexColorRGB parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STHexColorRGB)getTypeLoader().parse(r, STHexColorRGB.type, options);
        }
        
        public static STHexColorRGB parse(final XMLStreamReader sr) throws XmlException {
            return (STHexColorRGB)getTypeLoader().parse(sr, STHexColorRGB.type, null);
        }
        
        public static STHexColorRGB parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STHexColorRGB)getTypeLoader().parse(sr, STHexColorRGB.type, options);
        }
        
        public static STHexColorRGB parse(final Node node) throws XmlException {
            return (STHexColorRGB)getTypeLoader().parse(node, STHexColorRGB.type, null);
        }
        
        public static STHexColorRGB parse(final Node node, final XmlOptions options) throws XmlException {
            return (STHexColorRGB)getTypeLoader().parse(node, STHexColorRGB.type, options);
        }
        
        private Factory() {
        }
    }
}
