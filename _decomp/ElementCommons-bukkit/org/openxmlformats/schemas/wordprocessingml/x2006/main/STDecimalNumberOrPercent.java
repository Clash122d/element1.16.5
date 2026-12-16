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
import org.apache.xmlbeans.XmlAnySimpleType;

public interface STDecimalNumberOrPercent extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stdecimalnumberorpercenteb90type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STDecimalNumberOrPercent newValue(final Object obj) {
            return (STDecimalNumberOrPercent)STDecimalNumberOrPercent.type.newValue(obj);
        }
        
        public static STDecimalNumberOrPercent newInstance() {
            return (STDecimalNumberOrPercent)getTypeLoader().newInstance(STDecimalNumberOrPercent.type, null);
        }
        
        public static STDecimalNumberOrPercent newInstance(final XmlOptions options) {
            return (STDecimalNumberOrPercent)getTypeLoader().newInstance(STDecimalNumberOrPercent.type, options);
        }
        
        public static STDecimalNumberOrPercent parse(final String xmlAsString) throws XmlException {
            return (STDecimalNumberOrPercent)getTypeLoader().parse(xmlAsString, STDecimalNumberOrPercent.type, null);
        }
        
        public static STDecimalNumberOrPercent parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STDecimalNumberOrPercent)getTypeLoader().parse(xmlAsString, STDecimalNumberOrPercent.type, options);
        }
        
        public static STDecimalNumberOrPercent parse(final File file) throws XmlException, IOException {
            return (STDecimalNumberOrPercent)getTypeLoader().parse(file, STDecimalNumberOrPercent.type, null);
        }
        
        public static STDecimalNumberOrPercent parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STDecimalNumberOrPercent)getTypeLoader().parse(file, STDecimalNumberOrPercent.type, options);
        }
        
        public static STDecimalNumberOrPercent parse(final URL u) throws XmlException, IOException {
            return (STDecimalNumberOrPercent)getTypeLoader().parse(u, STDecimalNumberOrPercent.type, null);
        }
        
        public static STDecimalNumberOrPercent parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STDecimalNumberOrPercent)getTypeLoader().parse(u, STDecimalNumberOrPercent.type, options);
        }
        
        public static STDecimalNumberOrPercent parse(final InputStream is) throws XmlException, IOException {
            return (STDecimalNumberOrPercent)getTypeLoader().parse(is, STDecimalNumberOrPercent.type, null);
        }
        
        public static STDecimalNumberOrPercent parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STDecimalNumberOrPercent)getTypeLoader().parse(is, STDecimalNumberOrPercent.type, options);
        }
        
        public static STDecimalNumberOrPercent parse(final Reader r) throws XmlException, IOException {
            return (STDecimalNumberOrPercent)getTypeLoader().parse(r, STDecimalNumberOrPercent.type, null);
        }
        
        public static STDecimalNumberOrPercent parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STDecimalNumberOrPercent)getTypeLoader().parse(r, STDecimalNumberOrPercent.type, options);
        }
        
        public static STDecimalNumberOrPercent parse(final XMLStreamReader sr) throws XmlException {
            return (STDecimalNumberOrPercent)getTypeLoader().parse(sr, STDecimalNumberOrPercent.type, null);
        }
        
        public static STDecimalNumberOrPercent parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STDecimalNumberOrPercent)getTypeLoader().parse(sr, STDecimalNumberOrPercent.type, options);
        }
        
        public static STDecimalNumberOrPercent parse(final Node node) throws XmlException {
            return (STDecimalNumberOrPercent)getTypeLoader().parse(node, STDecimalNumberOrPercent.type, null);
        }
        
        public static STDecimalNumberOrPercent parse(final Node node, final XmlOptions options) throws XmlException {
            return (STDecimalNumberOrPercent)getTypeLoader().parse(node, STDecimalNumberOrPercent.type, options);
        }
        
        private Factory() {
        }
    }
}
