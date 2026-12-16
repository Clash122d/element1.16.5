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

public interface STHexColor extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sthexcolor55d0type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STHexColor newValue(final Object obj) {
            return (STHexColor)STHexColor.type.newValue(obj);
        }
        
        public static STHexColor newInstance() {
            return (STHexColor)getTypeLoader().newInstance(STHexColor.type, null);
        }
        
        public static STHexColor newInstance(final XmlOptions options) {
            return (STHexColor)getTypeLoader().newInstance(STHexColor.type, options);
        }
        
        public static STHexColor parse(final String xmlAsString) throws XmlException {
            return (STHexColor)getTypeLoader().parse(xmlAsString, STHexColor.type, null);
        }
        
        public static STHexColor parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STHexColor)getTypeLoader().parse(xmlAsString, STHexColor.type, options);
        }
        
        public static STHexColor parse(final File file) throws XmlException, IOException {
            return (STHexColor)getTypeLoader().parse(file, STHexColor.type, null);
        }
        
        public static STHexColor parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STHexColor)getTypeLoader().parse(file, STHexColor.type, options);
        }
        
        public static STHexColor parse(final URL u) throws XmlException, IOException {
            return (STHexColor)getTypeLoader().parse(u, STHexColor.type, null);
        }
        
        public static STHexColor parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STHexColor)getTypeLoader().parse(u, STHexColor.type, options);
        }
        
        public static STHexColor parse(final InputStream is) throws XmlException, IOException {
            return (STHexColor)getTypeLoader().parse(is, STHexColor.type, null);
        }
        
        public static STHexColor parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STHexColor)getTypeLoader().parse(is, STHexColor.type, options);
        }
        
        public static STHexColor parse(final Reader r) throws XmlException, IOException {
            return (STHexColor)getTypeLoader().parse(r, STHexColor.type, null);
        }
        
        public static STHexColor parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STHexColor)getTypeLoader().parse(r, STHexColor.type, options);
        }
        
        public static STHexColor parse(final XMLStreamReader sr) throws XmlException {
            return (STHexColor)getTypeLoader().parse(sr, STHexColor.type, null);
        }
        
        public static STHexColor parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STHexColor)getTypeLoader().parse(sr, STHexColor.type, options);
        }
        
        public static STHexColor parse(final Node node) throws XmlException {
            return (STHexColor)getTypeLoader().parse(node, STHexColor.type, null);
        }
        
        public static STHexColor parse(final Node node, final XmlOptions options) throws XmlException {
            return (STHexColor)getTypeLoader().parse(node, STHexColor.type, options);
        }
        
        private Factory() {
        }
    }
}
