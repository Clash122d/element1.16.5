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

public interface STPercentageDecimal extends XmlInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpercentagedecimalcb78type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPercentageDecimal newValue(final Object obj) {
            return (STPercentageDecimal)STPercentageDecimal.type.newValue(obj);
        }
        
        public static STPercentageDecimal newInstance() {
            return (STPercentageDecimal)getTypeLoader().newInstance(STPercentageDecimal.type, null);
        }
        
        public static STPercentageDecimal newInstance(final XmlOptions options) {
            return (STPercentageDecimal)getTypeLoader().newInstance(STPercentageDecimal.type, options);
        }
        
        public static STPercentageDecimal parse(final String xmlAsString) throws XmlException {
            return (STPercentageDecimal)getTypeLoader().parse(xmlAsString, STPercentageDecimal.type, null);
        }
        
        public static STPercentageDecimal parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPercentageDecimal)getTypeLoader().parse(xmlAsString, STPercentageDecimal.type, options);
        }
        
        public static STPercentageDecimal parse(final File file) throws XmlException, IOException {
            return (STPercentageDecimal)getTypeLoader().parse(file, STPercentageDecimal.type, null);
        }
        
        public static STPercentageDecimal parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPercentageDecimal)getTypeLoader().parse(file, STPercentageDecimal.type, options);
        }
        
        public static STPercentageDecimal parse(final URL u) throws XmlException, IOException {
            return (STPercentageDecimal)getTypeLoader().parse(u, STPercentageDecimal.type, null);
        }
        
        public static STPercentageDecimal parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPercentageDecimal)getTypeLoader().parse(u, STPercentageDecimal.type, options);
        }
        
        public static STPercentageDecimal parse(final InputStream is) throws XmlException, IOException {
            return (STPercentageDecimal)getTypeLoader().parse(is, STPercentageDecimal.type, null);
        }
        
        public static STPercentageDecimal parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPercentageDecimal)getTypeLoader().parse(is, STPercentageDecimal.type, options);
        }
        
        public static STPercentageDecimal parse(final Reader r) throws XmlException, IOException {
            return (STPercentageDecimal)getTypeLoader().parse(r, STPercentageDecimal.type, null);
        }
        
        public static STPercentageDecimal parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPercentageDecimal)getTypeLoader().parse(r, STPercentageDecimal.type, options);
        }
        
        public static STPercentageDecimal parse(final XMLStreamReader sr) throws XmlException {
            return (STPercentageDecimal)getTypeLoader().parse(sr, STPercentageDecimal.type, null);
        }
        
        public static STPercentageDecimal parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPercentageDecimal)getTypeLoader().parse(sr, STPercentageDecimal.type, options);
        }
        
        public static STPercentageDecimal parse(final Node node) throws XmlException {
            return (STPercentageDecimal)getTypeLoader().parse(node, STPercentageDecimal.type, null);
        }
        
        public static STPercentageDecimal parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPercentageDecimal)getTypeLoader().parse(node, STPercentageDecimal.type, options);
        }
        
        private Factory() {
        }
    }
}
