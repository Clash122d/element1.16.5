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

public interface STDxfId extends XmlUnsignedInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stdxfid9fdctype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STDxfId newValue(final Object obj) {
            return (STDxfId)STDxfId.type.newValue(obj);
        }
        
        public static STDxfId newInstance() {
            return (STDxfId)getTypeLoader().newInstance(STDxfId.type, null);
        }
        
        public static STDxfId newInstance(final XmlOptions options) {
            return (STDxfId)getTypeLoader().newInstance(STDxfId.type, options);
        }
        
        public static STDxfId parse(final String xmlAsString) throws XmlException {
            return (STDxfId)getTypeLoader().parse(xmlAsString, STDxfId.type, null);
        }
        
        public static STDxfId parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STDxfId)getTypeLoader().parse(xmlAsString, STDxfId.type, options);
        }
        
        public static STDxfId parse(final File file) throws XmlException, IOException {
            return (STDxfId)getTypeLoader().parse(file, STDxfId.type, null);
        }
        
        public static STDxfId parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STDxfId)getTypeLoader().parse(file, STDxfId.type, options);
        }
        
        public static STDxfId parse(final URL u) throws XmlException, IOException {
            return (STDxfId)getTypeLoader().parse(u, STDxfId.type, null);
        }
        
        public static STDxfId parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STDxfId)getTypeLoader().parse(u, STDxfId.type, options);
        }
        
        public static STDxfId parse(final InputStream is) throws XmlException, IOException {
            return (STDxfId)getTypeLoader().parse(is, STDxfId.type, null);
        }
        
        public static STDxfId parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STDxfId)getTypeLoader().parse(is, STDxfId.type, options);
        }
        
        public static STDxfId parse(final Reader r) throws XmlException, IOException {
            return (STDxfId)getTypeLoader().parse(r, STDxfId.type, null);
        }
        
        public static STDxfId parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STDxfId)getTypeLoader().parse(r, STDxfId.type, options);
        }
        
        public static STDxfId parse(final XMLStreamReader sr) throws XmlException {
            return (STDxfId)getTypeLoader().parse(sr, STDxfId.type, null);
        }
        
        public static STDxfId parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STDxfId)getTypeLoader().parse(sr, STDxfId.type, options);
        }
        
        public static STDxfId parse(final Node node) throws XmlException {
            return (STDxfId)getTypeLoader().parse(node, STDxfId.type, null);
        }
        
        public static STDxfId parse(final Node node, final XmlOptions options) throws XmlException {
            return (STDxfId)getTypeLoader().parse(node, STDxfId.type, options);
        }
        
        private Factory() {
        }
    }
}
