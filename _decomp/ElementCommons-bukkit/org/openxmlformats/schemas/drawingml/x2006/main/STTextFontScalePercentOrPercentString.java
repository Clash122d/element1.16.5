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
import org.apache.xmlbeans.XmlAnySimpleType;

public interface STTextFontScalePercentOrPercentString extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextfontscalepercentorpercentstringa75dtype");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextFontScalePercentOrPercentString newValue(final Object obj) {
            return (STTextFontScalePercentOrPercentString)STTextFontScalePercentOrPercentString.type.newValue(obj);
        }
        
        public static STTextFontScalePercentOrPercentString newInstance() {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().newInstance(STTextFontScalePercentOrPercentString.type, null);
        }
        
        public static STTextFontScalePercentOrPercentString newInstance(final XmlOptions options) {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().newInstance(STTextFontScalePercentOrPercentString.type, options);
        }
        
        public static STTextFontScalePercentOrPercentString parse(final String xmlAsString) throws XmlException {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().parse(xmlAsString, STTextFontScalePercentOrPercentString.type, null);
        }
        
        public static STTextFontScalePercentOrPercentString parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().parse(xmlAsString, STTextFontScalePercentOrPercentString.type, options);
        }
        
        public static STTextFontScalePercentOrPercentString parse(final File file) throws XmlException, IOException {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().parse(file, STTextFontScalePercentOrPercentString.type, null);
        }
        
        public static STTextFontScalePercentOrPercentString parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().parse(file, STTextFontScalePercentOrPercentString.type, options);
        }
        
        public static STTextFontScalePercentOrPercentString parse(final URL u) throws XmlException, IOException {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().parse(u, STTextFontScalePercentOrPercentString.type, null);
        }
        
        public static STTextFontScalePercentOrPercentString parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().parse(u, STTextFontScalePercentOrPercentString.type, options);
        }
        
        public static STTextFontScalePercentOrPercentString parse(final InputStream is) throws XmlException, IOException {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().parse(is, STTextFontScalePercentOrPercentString.type, null);
        }
        
        public static STTextFontScalePercentOrPercentString parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().parse(is, STTextFontScalePercentOrPercentString.type, options);
        }
        
        public static STTextFontScalePercentOrPercentString parse(final Reader r) throws XmlException, IOException {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().parse(r, STTextFontScalePercentOrPercentString.type, null);
        }
        
        public static STTextFontScalePercentOrPercentString parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().parse(r, STTextFontScalePercentOrPercentString.type, options);
        }
        
        public static STTextFontScalePercentOrPercentString parse(final XMLStreamReader sr) throws XmlException {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().parse(sr, STTextFontScalePercentOrPercentString.type, null);
        }
        
        public static STTextFontScalePercentOrPercentString parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().parse(sr, STTextFontScalePercentOrPercentString.type, options);
        }
        
        public static STTextFontScalePercentOrPercentString parse(final Node node) throws XmlException {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().parse(node, STTextFontScalePercentOrPercentString.type, null);
        }
        
        public static STTextFontScalePercentOrPercentString parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextFontScalePercentOrPercentString)getTypeLoader().parse(node, STTextFontScalePercentOrPercentString.type, options);
        }
        
        private Factory() {
        }
    }
}
