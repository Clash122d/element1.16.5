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

public interface STFixedPercentageDecimal extends STPercentageDecimal
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stfixedpercentagedecimal1deetype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STFixedPercentageDecimal newValue(final Object obj) {
            return (STFixedPercentageDecimal)STFixedPercentageDecimal.type.newValue(obj);
        }
        
        public static STFixedPercentageDecimal newInstance() {
            return (STFixedPercentageDecimal)getTypeLoader().newInstance(STFixedPercentageDecimal.type, null);
        }
        
        public static STFixedPercentageDecimal newInstance(final XmlOptions options) {
            return (STFixedPercentageDecimal)getTypeLoader().newInstance(STFixedPercentageDecimal.type, options);
        }
        
        public static STFixedPercentageDecimal parse(final String xmlAsString) throws XmlException {
            return (STFixedPercentageDecimal)getTypeLoader().parse(xmlAsString, STFixedPercentageDecimal.type, null);
        }
        
        public static STFixedPercentageDecimal parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STFixedPercentageDecimal)getTypeLoader().parse(xmlAsString, STFixedPercentageDecimal.type, options);
        }
        
        public static STFixedPercentageDecimal parse(final File file) throws XmlException, IOException {
            return (STFixedPercentageDecimal)getTypeLoader().parse(file, STFixedPercentageDecimal.type, null);
        }
        
        public static STFixedPercentageDecimal parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STFixedPercentageDecimal)getTypeLoader().parse(file, STFixedPercentageDecimal.type, options);
        }
        
        public static STFixedPercentageDecimal parse(final URL u) throws XmlException, IOException {
            return (STFixedPercentageDecimal)getTypeLoader().parse(u, STFixedPercentageDecimal.type, null);
        }
        
        public static STFixedPercentageDecimal parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STFixedPercentageDecimal)getTypeLoader().parse(u, STFixedPercentageDecimal.type, options);
        }
        
        public static STFixedPercentageDecimal parse(final InputStream is) throws XmlException, IOException {
            return (STFixedPercentageDecimal)getTypeLoader().parse(is, STFixedPercentageDecimal.type, null);
        }
        
        public static STFixedPercentageDecimal parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STFixedPercentageDecimal)getTypeLoader().parse(is, STFixedPercentageDecimal.type, options);
        }
        
        public static STFixedPercentageDecimal parse(final Reader r) throws XmlException, IOException {
            return (STFixedPercentageDecimal)getTypeLoader().parse(r, STFixedPercentageDecimal.type, null);
        }
        
        public static STFixedPercentageDecimal parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STFixedPercentageDecimal)getTypeLoader().parse(r, STFixedPercentageDecimal.type, options);
        }
        
        public static STFixedPercentageDecimal parse(final XMLStreamReader sr) throws XmlException {
            return (STFixedPercentageDecimal)getTypeLoader().parse(sr, STFixedPercentageDecimal.type, null);
        }
        
        public static STFixedPercentageDecimal parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STFixedPercentageDecimal)getTypeLoader().parse(sr, STFixedPercentageDecimal.type, options);
        }
        
        public static STFixedPercentageDecimal parse(final Node node) throws XmlException {
            return (STFixedPercentageDecimal)getTypeLoader().parse(node, STFixedPercentageDecimal.type, null);
        }
        
        public static STFixedPercentageDecimal parse(final Node node, final XmlOptions options) throws XmlException {
            return (STFixedPercentageDecimal)getTypeLoader().parse(node, STFixedPercentageDecimal.type, options);
        }
        
        private Factory() {
        }
    }
}
