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
import org.apache.xmlbeans.XmlInt;

public interface STTextIndentLevelType extends XmlInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextindentleveltypeaf86type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextIndentLevelType newValue(final Object obj) {
            return (STTextIndentLevelType)STTextIndentLevelType.type.newValue(obj);
        }
        
        public static STTextIndentLevelType newInstance() {
            return (STTextIndentLevelType)getTypeLoader().newInstance(STTextIndentLevelType.type, null);
        }
        
        public static STTextIndentLevelType newInstance(final XmlOptions options) {
            return (STTextIndentLevelType)getTypeLoader().newInstance(STTextIndentLevelType.type, options);
        }
        
        public static STTextIndentLevelType parse(final String xmlAsString) throws XmlException {
            return (STTextIndentLevelType)getTypeLoader().parse(xmlAsString, STTextIndentLevelType.type, null);
        }
        
        public static STTextIndentLevelType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextIndentLevelType)getTypeLoader().parse(xmlAsString, STTextIndentLevelType.type, options);
        }
        
        public static STTextIndentLevelType parse(final File file) throws XmlException, IOException {
            return (STTextIndentLevelType)getTypeLoader().parse(file, STTextIndentLevelType.type, null);
        }
        
        public static STTextIndentLevelType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextIndentLevelType)getTypeLoader().parse(file, STTextIndentLevelType.type, options);
        }
        
        public static STTextIndentLevelType parse(final URL u) throws XmlException, IOException {
            return (STTextIndentLevelType)getTypeLoader().parse(u, STTextIndentLevelType.type, null);
        }
        
        public static STTextIndentLevelType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextIndentLevelType)getTypeLoader().parse(u, STTextIndentLevelType.type, options);
        }
        
        public static STTextIndentLevelType parse(final InputStream is) throws XmlException, IOException {
            return (STTextIndentLevelType)getTypeLoader().parse(is, STTextIndentLevelType.type, null);
        }
        
        public static STTextIndentLevelType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextIndentLevelType)getTypeLoader().parse(is, STTextIndentLevelType.type, options);
        }
        
        public static STTextIndentLevelType parse(final Reader r) throws XmlException, IOException {
            return (STTextIndentLevelType)getTypeLoader().parse(r, STTextIndentLevelType.type, null);
        }
        
        public static STTextIndentLevelType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextIndentLevelType)getTypeLoader().parse(r, STTextIndentLevelType.type, options);
        }
        
        public static STTextIndentLevelType parse(final XMLStreamReader sr) throws XmlException {
            return (STTextIndentLevelType)getTypeLoader().parse(sr, STTextIndentLevelType.type, null);
        }
        
        public static STTextIndentLevelType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextIndentLevelType)getTypeLoader().parse(sr, STTextIndentLevelType.type, options);
        }
        
        public static STTextIndentLevelType parse(final Node node) throws XmlException {
            return (STTextIndentLevelType)getTypeLoader().parse(node, STTextIndentLevelType.type, null);
        }
        
        public static STTextIndentLevelType parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextIndentLevelType)getTypeLoader().parse(node, STTextIndentLevelType.type, options);
        }
        
        private Factory() {
        }
    }
}
