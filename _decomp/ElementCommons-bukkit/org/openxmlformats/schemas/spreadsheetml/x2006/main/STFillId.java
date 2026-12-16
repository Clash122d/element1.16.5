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

public interface STFillId extends XmlUnsignedInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stfillida097type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STFillId newValue(final Object obj) {
            return (STFillId)STFillId.type.newValue(obj);
        }
        
        public static STFillId newInstance() {
            return (STFillId)getTypeLoader().newInstance(STFillId.type, null);
        }
        
        public static STFillId newInstance(final XmlOptions options) {
            return (STFillId)getTypeLoader().newInstance(STFillId.type, options);
        }
        
        public static STFillId parse(final String xmlAsString) throws XmlException {
            return (STFillId)getTypeLoader().parse(xmlAsString, STFillId.type, null);
        }
        
        public static STFillId parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STFillId)getTypeLoader().parse(xmlAsString, STFillId.type, options);
        }
        
        public static STFillId parse(final File file) throws XmlException, IOException {
            return (STFillId)getTypeLoader().parse(file, STFillId.type, null);
        }
        
        public static STFillId parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STFillId)getTypeLoader().parse(file, STFillId.type, options);
        }
        
        public static STFillId parse(final URL u) throws XmlException, IOException {
            return (STFillId)getTypeLoader().parse(u, STFillId.type, null);
        }
        
        public static STFillId parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STFillId)getTypeLoader().parse(u, STFillId.type, options);
        }
        
        public static STFillId parse(final InputStream is) throws XmlException, IOException {
            return (STFillId)getTypeLoader().parse(is, STFillId.type, null);
        }
        
        public static STFillId parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STFillId)getTypeLoader().parse(is, STFillId.type, options);
        }
        
        public static STFillId parse(final Reader r) throws XmlException, IOException {
            return (STFillId)getTypeLoader().parse(r, STFillId.type, null);
        }
        
        public static STFillId parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STFillId)getTypeLoader().parse(r, STFillId.type, options);
        }
        
        public static STFillId parse(final XMLStreamReader sr) throws XmlException {
            return (STFillId)getTypeLoader().parse(sr, STFillId.type, null);
        }
        
        public static STFillId parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STFillId)getTypeLoader().parse(sr, STFillId.type, options);
        }
        
        public static STFillId parse(final Node node) throws XmlException {
            return (STFillId)getTypeLoader().parse(node, STFillId.type, null);
        }
        
        public static STFillId parse(final Node node, final XmlOptions options) throws XmlException {
            return (STFillId)getTypeLoader().parse(node, STFillId.type, options);
        }
        
        private Factory() {
        }
    }
}
