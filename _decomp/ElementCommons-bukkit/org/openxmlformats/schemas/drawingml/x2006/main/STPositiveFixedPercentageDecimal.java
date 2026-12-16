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

public interface STPositiveFixedPercentageDecimal extends STPercentageDecimal
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpositivefixedpercentagedecimal1187type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPositiveFixedPercentageDecimal newValue(final Object obj) {
            return (STPositiveFixedPercentageDecimal)STPositiveFixedPercentageDecimal.type.newValue(obj);
        }
        
        public static STPositiveFixedPercentageDecimal newInstance() {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().newInstance(STPositiveFixedPercentageDecimal.type, null);
        }
        
        public static STPositiveFixedPercentageDecimal newInstance(final XmlOptions options) {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().newInstance(STPositiveFixedPercentageDecimal.type, options);
        }
        
        public static STPositiveFixedPercentageDecimal parse(final String xmlAsString) throws XmlException {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().parse(xmlAsString, STPositiveFixedPercentageDecimal.type, null);
        }
        
        public static STPositiveFixedPercentageDecimal parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().parse(xmlAsString, STPositiveFixedPercentageDecimal.type, options);
        }
        
        public static STPositiveFixedPercentageDecimal parse(final File file) throws XmlException, IOException {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().parse(file, STPositiveFixedPercentageDecimal.type, null);
        }
        
        public static STPositiveFixedPercentageDecimal parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().parse(file, STPositiveFixedPercentageDecimal.type, options);
        }
        
        public static STPositiveFixedPercentageDecimal parse(final URL u) throws XmlException, IOException {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().parse(u, STPositiveFixedPercentageDecimal.type, null);
        }
        
        public static STPositiveFixedPercentageDecimal parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().parse(u, STPositiveFixedPercentageDecimal.type, options);
        }
        
        public static STPositiveFixedPercentageDecimal parse(final InputStream is) throws XmlException, IOException {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().parse(is, STPositiveFixedPercentageDecimal.type, null);
        }
        
        public static STPositiveFixedPercentageDecimal parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().parse(is, STPositiveFixedPercentageDecimal.type, options);
        }
        
        public static STPositiveFixedPercentageDecimal parse(final Reader r) throws XmlException, IOException {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().parse(r, STPositiveFixedPercentageDecimal.type, null);
        }
        
        public static STPositiveFixedPercentageDecimal parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().parse(r, STPositiveFixedPercentageDecimal.type, options);
        }
        
        public static STPositiveFixedPercentageDecimal parse(final XMLStreamReader sr) throws XmlException {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().parse(sr, STPositiveFixedPercentageDecimal.type, null);
        }
        
        public static STPositiveFixedPercentageDecimal parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().parse(sr, STPositiveFixedPercentageDecimal.type, options);
        }
        
        public static STPositiveFixedPercentageDecimal parse(final Node node) throws XmlException {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().parse(node, STPositiveFixedPercentageDecimal.type, null);
        }
        
        public static STPositiveFixedPercentageDecimal parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPositiveFixedPercentageDecimal)getTypeLoader().parse(node, STPositiveFixedPercentageDecimal.type, options);
        }
        
        private Factory() {
        }
    }
}
