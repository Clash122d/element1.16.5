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

public interface STTextFontScalePercent extends STPercentageDecimal
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextfontscalepercente6c2type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextFontScalePercent newValue(final Object obj) {
            return (STTextFontScalePercent)STTextFontScalePercent.type.newValue(obj);
        }
        
        public static STTextFontScalePercent newInstance() {
            return (STTextFontScalePercent)getTypeLoader().newInstance(STTextFontScalePercent.type, null);
        }
        
        public static STTextFontScalePercent newInstance(final XmlOptions options) {
            return (STTextFontScalePercent)getTypeLoader().newInstance(STTextFontScalePercent.type, options);
        }
        
        public static STTextFontScalePercent parse(final String xmlAsString) throws XmlException {
            return (STTextFontScalePercent)getTypeLoader().parse(xmlAsString, STTextFontScalePercent.type, null);
        }
        
        public static STTextFontScalePercent parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextFontScalePercent)getTypeLoader().parse(xmlAsString, STTextFontScalePercent.type, options);
        }
        
        public static STTextFontScalePercent parse(final File file) throws XmlException, IOException {
            return (STTextFontScalePercent)getTypeLoader().parse(file, STTextFontScalePercent.type, null);
        }
        
        public static STTextFontScalePercent parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontScalePercent)getTypeLoader().parse(file, STTextFontScalePercent.type, options);
        }
        
        public static STTextFontScalePercent parse(final URL u) throws XmlException, IOException {
            return (STTextFontScalePercent)getTypeLoader().parse(u, STTextFontScalePercent.type, null);
        }
        
        public static STTextFontScalePercent parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontScalePercent)getTypeLoader().parse(u, STTextFontScalePercent.type, options);
        }
        
        public static STTextFontScalePercent parse(final InputStream is) throws XmlException, IOException {
            return (STTextFontScalePercent)getTypeLoader().parse(is, STTextFontScalePercent.type, null);
        }
        
        public static STTextFontScalePercent parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontScalePercent)getTypeLoader().parse(is, STTextFontScalePercent.type, options);
        }
        
        public static STTextFontScalePercent parse(final Reader r) throws XmlException, IOException {
            return (STTextFontScalePercent)getTypeLoader().parse(r, STTextFontScalePercent.type, null);
        }
        
        public static STTextFontScalePercent parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontScalePercent)getTypeLoader().parse(r, STTextFontScalePercent.type, options);
        }
        
        public static STTextFontScalePercent parse(final XMLStreamReader sr) throws XmlException {
            return (STTextFontScalePercent)getTypeLoader().parse(sr, STTextFontScalePercent.type, null);
        }
        
        public static STTextFontScalePercent parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextFontScalePercent)getTypeLoader().parse(sr, STTextFontScalePercent.type, options);
        }
        
        public static STTextFontScalePercent parse(final Node node) throws XmlException {
            return (STTextFontScalePercent)getTypeLoader().parse(node, STTextFontScalePercent.type, null);
        }
        
        public static STTextFontScalePercent parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextFontScalePercent)getTypeLoader().parse(node, STTextFontScalePercent.type, options);
        }
        
        private Factory() {
        }
    }
}
