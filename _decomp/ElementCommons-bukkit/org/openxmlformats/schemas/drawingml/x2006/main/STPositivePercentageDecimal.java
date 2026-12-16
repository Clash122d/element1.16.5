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

public interface STPositivePercentageDecimal extends STPercentageDecimal
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpositivepercentagedecimal3c3ftype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPositivePercentageDecimal newValue(final Object obj) {
            return (STPositivePercentageDecimal)STPositivePercentageDecimal.type.newValue(obj);
        }
        
        public static STPositivePercentageDecimal newInstance() {
            return (STPositivePercentageDecimal)getTypeLoader().newInstance(STPositivePercentageDecimal.type, null);
        }
        
        public static STPositivePercentageDecimal newInstance(final XmlOptions options) {
            return (STPositivePercentageDecimal)getTypeLoader().newInstance(STPositivePercentageDecimal.type, options);
        }
        
        public static STPositivePercentageDecimal parse(final String xmlAsString) throws XmlException {
            return (STPositivePercentageDecimal)getTypeLoader().parse(xmlAsString, STPositivePercentageDecimal.type, null);
        }
        
        public static STPositivePercentageDecimal parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPositivePercentageDecimal)getTypeLoader().parse(xmlAsString, STPositivePercentageDecimal.type, options);
        }
        
        public static STPositivePercentageDecimal parse(final File file) throws XmlException, IOException {
            return (STPositivePercentageDecimal)getTypeLoader().parse(file, STPositivePercentageDecimal.type, null);
        }
        
        public static STPositivePercentageDecimal parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPositivePercentageDecimal)getTypeLoader().parse(file, STPositivePercentageDecimal.type, options);
        }
        
        public static STPositivePercentageDecimal parse(final URL u) throws XmlException, IOException {
            return (STPositivePercentageDecimal)getTypeLoader().parse(u, STPositivePercentageDecimal.type, null);
        }
        
        public static STPositivePercentageDecimal parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPositivePercentageDecimal)getTypeLoader().parse(u, STPositivePercentageDecimal.type, options);
        }
        
        public static STPositivePercentageDecimal parse(final InputStream is) throws XmlException, IOException {
            return (STPositivePercentageDecimal)getTypeLoader().parse(is, STPositivePercentageDecimal.type, null);
        }
        
        public static STPositivePercentageDecimal parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPositivePercentageDecimal)getTypeLoader().parse(is, STPositivePercentageDecimal.type, options);
        }
        
        public static STPositivePercentageDecimal parse(final Reader r) throws XmlException, IOException {
            return (STPositivePercentageDecimal)getTypeLoader().parse(r, STPositivePercentageDecimal.type, null);
        }
        
        public static STPositivePercentageDecimal parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPositivePercentageDecimal)getTypeLoader().parse(r, STPositivePercentageDecimal.type, options);
        }
        
        public static STPositivePercentageDecimal parse(final XMLStreamReader sr) throws XmlException {
            return (STPositivePercentageDecimal)getTypeLoader().parse(sr, STPositivePercentageDecimal.type, null);
        }
        
        public static STPositivePercentageDecimal parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPositivePercentageDecimal)getTypeLoader().parse(sr, STPositivePercentageDecimal.type, options);
        }
        
        public static STPositivePercentageDecimal parse(final Node node) throws XmlException {
            return (STPositivePercentageDecimal)getTypeLoader().parse(node, STPositivePercentageDecimal.type, null);
        }
        
        public static STPositivePercentageDecimal parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPositivePercentageDecimal)getTypeLoader().parse(node, STPositivePercentageDecimal.type, options);
        }
        
        private Factory() {
        }
    }
}
