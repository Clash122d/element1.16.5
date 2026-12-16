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

public interface STBorderId extends XmlUnsignedInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stborderid1a80type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STBorderId newValue(final Object obj) {
            return (STBorderId)STBorderId.type.newValue(obj);
        }
        
        public static STBorderId newInstance() {
            return (STBorderId)getTypeLoader().newInstance(STBorderId.type, null);
        }
        
        public static STBorderId newInstance(final XmlOptions options) {
            return (STBorderId)getTypeLoader().newInstance(STBorderId.type, options);
        }
        
        public static STBorderId parse(final String xmlAsString) throws XmlException {
            return (STBorderId)getTypeLoader().parse(xmlAsString, STBorderId.type, null);
        }
        
        public static STBorderId parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STBorderId)getTypeLoader().parse(xmlAsString, STBorderId.type, options);
        }
        
        public static STBorderId parse(final File file) throws XmlException, IOException {
            return (STBorderId)getTypeLoader().parse(file, STBorderId.type, null);
        }
        
        public static STBorderId parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STBorderId)getTypeLoader().parse(file, STBorderId.type, options);
        }
        
        public static STBorderId parse(final URL u) throws XmlException, IOException {
            return (STBorderId)getTypeLoader().parse(u, STBorderId.type, null);
        }
        
        public static STBorderId parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STBorderId)getTypeLoader().parse(u, STBorderId.type, options);
        }
        
        public static STBorderId parse(final InputStream is) throws XmlException, IOException {
            return (STBorderId)getTypeLoader().parse(is, STBorderId.type, null);
        }
        
        public static STBorderId parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STBorderId)getTypeLoader().parse(is, STBorderId.type, options);
        }
        
        public static STBorderId parse(final Reader r) throws XmlException, IOException {
            return (STBorderId)getTypeLoader().parse(r, STBorderId.type, null);
        }
        
        public static STBorderId parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STBorderId)getTypeLoader().parse(r, STBorderId.type, options);
        }
        
        public static STBorderId parse(final XMLStreamReader sr) throws XmlException {
            return (STBorderId)getTypeLoader().parse(sr, STBorderId.type, null);
        }
        
        public static STBorderId parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STBorderId)getTypeLoader().parse(sr, STBorderId.type, options);
        }
        
        public static STBorderId parse(final Node node) throws XmlException {
            return (STBorderId)getTypeLoader().parse(node, STBorderId.type, null);
        }
        
        public static STBorderId parse(final Node node, final XmlOptions options) throws XmlException {
            return (STBorderId)getTypeLoader().parse(node, STBorderId.type, options);
        }
        
        private Factory() {
        }
    }
}
