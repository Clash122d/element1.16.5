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

public interface STSlideMasterId extends XmlUnsignedInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stslidemasteridfe71type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STSlideMasterId newValue(final Object obj) {
            return (STSlideMasterId)STSlideMasterId.type.newValue(obj);
        }
        
        public static STSlideMasterId newInstance() {
            return (STSlideMasterId)getTypeLoader().newInstance(STSlideMasterId.type, null);
        }
        
        public static STSlideMasterId newInstance(final XmlOptions options) {
            return (STSlideMasterId)getTypeLoader().newInstance(STSlideMasterId.type, options);
        }
        
        public static STSlideMasterId parse(final String xmlAsString) throws XmlException {
            return (STSlideMasterId)getTypeLoader().parse(xmlAsString, STSlideMasterId.type, null);
        }
        
        public static STSlideMasterId parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STSlideMasterId)getTypeLoader().parse(xmlAsString, STSlideMasterId.type, options);
        }
        
        public static STSlideMasterId parse(final File file) throws XmlException, IOException {
            return (STSlideMasterId)getTypeLoader().parse(file, STSlideMasterId.type, null);
        }
        
        public static STSlideMasterId parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STSlideMasterId)getTypeLoader().parse(file, STSlideMasterId.type, options);
        }
        
        public static STSlideMasterId parse(final URL u) throws XmlException, IOException {
            return (STSlideMasterId)getTypeLoader().parse(u, STSlideMasterId.type, null);
        }
        
        public static STSlideMasterId parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STSlideMasterId)getTypeLoader().parse(u, STSlideMasterId.type, options);
        }
        
        public static STSlideMasterId parse(final InputStream is) throws XmlException, IOException {
            return (STSlideMasterId)getTypeLoader().parse(is, STSlideMasterId.type, null);
        }
        
        public static STSlideMasterId parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STSlideMasterId)getTypeLoader().parse(is, STSlideMasterId.type, options);
        }
        
        public static STSlideMasterId parse(final Reader r) throws XmlException, IOException {
            return (STSlideMasterId)getTypeLoader().parse(r, STSlideMasterId.type, null);
        }
        
        public static STSlideMasterId parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STSlideMasterId)getTypeLoader().parse(r, STSlideMasterId.type, options);
        }
        
        public static STSlideMasterId parse(final XMLStreamReader sr) throws XmlException {
            return (STSlideMasterId)getTypeLoader().parse(sr, STSlideMasterId.type, null);
        }
        
        public static STSlideMasterId parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STSlideMasterId)getTypeLoader().parse(sr, STSlideMasterId.type, options);
        }
        
        public static STSlideMasterId parse(final Node node) throws XmlException {
            return (STSlideMasterId)getTypeLoader().parse(node, STSlideMasterId.type, null);
        }
        
        public static STSlideMasterId parse(final Node node, final XmlOptions options) throws XmlException {
            return (STSlideMasterId)getTypeLoader().parse(node, STSlideMasterId.type, options);
        }
        
        private Factory() {
        }
    }
}
