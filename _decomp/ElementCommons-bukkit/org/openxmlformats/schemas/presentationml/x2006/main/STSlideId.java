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
import org.apache.xmlbeans.XmlUnsignedInt;

public interface STSlideId extends XmlUnsignedInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stslideida0b3type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STSlideId newValue(final Object obj) {
            return (STSlideId)STSlideId.type.newValue(obj);
        }
        
        public static STSlideId newInstance() {
            return (STSlideId)getTypeLoader().newInstance(STSlideId.type, null);
        }
        
        public static STSlideId newInstance(final XmlOptions options) {
            return (STSlideId)getTypeLoader().newInstance(STSlideId.type, options);
        }
        
        public static STSlideId parse(final String xmlAsString) throws XmlException {
            return (STSlideId)getTypeLoader().parse(xmlAsString, STSlideId.type, null);
        }
        
        public static STSlideId parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STSlideId)getTypeLoader().parse(xmlAsString, STSlideId.type, options);
        }
        
        public static STSlideId parse(final File file) throws XmlException, IOException {
            return (STSlideId)getTypeLoader().parse(file, STSlideId.type, null);
        }
        
        public static STSlideId parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STSlideId)getTypeLoader().parse(file, STSlideId.type, options);
        }
        
        public static STSlideId parse(final URL u) throws XmlException, IOException {
            return (STSlideId)getTypeLoader().parse(u, STSlideId.type, null);
        }
        
        public static STSlideId parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STSlideId)getTypeLoader().parse(u, STSlideId.type, options);
        }
        
        public static STSlideId parse(final InputStream is) throws XmlException, IOException {
            return (STSlideId)getTypeLoader().parse(is, STSlideId.type, null);
        }
        
        public static STSlideId parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STSlideId)getTypeLoader().parse(is, STSlideId.type, options);
        }
        
        public static STSlideId parse(final Reader r) throws XmlException, IOException {
            return (STSlideId)getTypeLoader().parse(r, STSlideId.type, null);
        }
        
        public static STSlideId parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STSlideId)getTypeLoader().parse(r, STSlideId.type, options);
        }
        
        public static STSlideId parse(final XMLStreamReader sr) throws XmlException {
            return (STSlideId)getTypeLoader().parse(sr, STSlideId.type, null);
        }
        
        public static STSlideId parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STSlideId)getTypeLoader().parse(sr, STSlideId.type, options);
        }
        
        public static STSlideId parse(final Node node) throws XmlException {
            return (STSlideId)getTypeLoader().parse(node, STSlideId.type, null);
        }
        
        public static STSlideId parse(final Node node, final XmlOptions options) throws XmlException {
            return (STSlideId)getTypeLoader().parse(node, STSlideId.type, options);
        }
        
        private Factory() {
        }
    }
}
