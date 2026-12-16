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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlUnsignedInt;

public interface STFontId extends XmlUnsignedInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stfontid9d63type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STFontId newValue(final Object obj) {
            return (STFontId)STFontId.type.newValue(obj);
        }
        
        public static STFontId newInstance() {
            return (STFontId)getTypeLoader().newInstance(STFontId.type, null);
        }
        
        public static STFontId newInstance(final XmlOptions options) {
            return (STFontId)getTypeLoader().newInstance(STFontId.type, options);
        }
        
        public static STFontId parse(final String xmlAsString) throws XmlException {
            return (STFontId)getTypeLoader().parse(xmlAsString, STFontId.type, null);
        }
        
        public static STFontId parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STFontId)getTypeLoader().parse(xmlAsString, STFontId.type, options);
        }
        
        public static STFontId parse(final File file) throws XmlException, IOException {
            return (STFontId)getTypeLoader().parse(file, STFontId.type, null);
        }
        
        public static STFontId parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STFontId)getTypeLoader().parse(file, STFontId.type, options);
        }
        
        public static STFontId parse(final URL u) throws XmlException, IOException {
            return (STFontId)getTypeLoader().parse(u, STFontId.type, null);
        }
        
        public static STFontId parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STFontId)getTypeLoader().parse(u, STFontId.type, options);
        }
        
        public static STFontId parse(final InputStream is) throws XmlException, IOException {
            return (STFontId)getTypeLoader().parse(is, STFontId.type, null);
        }
        
        public static STFontId parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STFontId)getTypeLoader().parse(is, STFontId.type, options);
        }
        
        public static STFontId parse(final Reader r) throws XmlException, IOException {
            return (STFontId)getTypeLoader().parse(r, STFontId.type, null);
        }
        
        public static STFontId parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STFontId)getTypeLoader().parse(r, STFontId.type, options);
        }
        
        public static STFontId parse(final XMLStreamReader sr) throws XmlException {
            return (STFontId)getTypeLoader().parse(sr, STFontId.type, null);
        }
        
        public static STFontId parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STFontId)getTypeLoader().parse(sr, STFontId.type, options);
        }
        
        public static STFontId parse(final Node node) throws XmlException {
            return (STFontId)getTypeLoader().parse(node, STFontId.type, null);
        }
        
        public static STFontId parse(final Node node, final XmlOptions options) throws XmlException {
            return (STFontId)getTypeLoader().parse(node, STFontId.type, options);
        }
        
        private Factory() {
        }
    }
}
